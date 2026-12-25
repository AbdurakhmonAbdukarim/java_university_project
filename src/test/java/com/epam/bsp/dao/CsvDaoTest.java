package com.epam.bsp.dao;

import static com.epam.bsp.TestAssertions.assertEquals;
import static com.epam.bsp.TestAssertions.assertThrows;
import static com.epam.bsp.TestAssertions.assertTrue;

import com.epam.bsp.dao.criteria.ChairCriteria;
import com.epam.bsp.dao.criteria.Range;
import com.epam.bsp.dao.criteria.SofaCriteria;
import com.epam.bsp.dao.criteria.TableCriteria;
import com.epam.bsp.dao.csv.ChairCsvSourceImpl;
import com.epam.bsp.dao.csv.SofaCsvSourceImpl;
import com.epam.bsp.dao.csv.TableCsvSourceImpl;
import com.epam.bsp.entity.Chair;
import com.epam.bsp.entity.Sofa;
import com.epam.bsp.entity.Table;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

/**
 * Unit tests for CSV sources, {@link FurnitureDaoImpl}, and {@link com.epam.bsp.dao.criteria.SearchCriteria}.
 */
public class CsvDaoTest {
    public static void runAll() throws Exception {
        testChairCriteriaAndRange();
        testTableAndSofaCsvSources();
        testMalformedCsvThrowsDaoException();
    }

    private static void testChairCriteriaAndRange() throws DaoException {
        FurnitureDao<Chair> chairDao = new FurnitureDaoImpl<>(new ChairCsvSourceImpl("test_chairs.csv"));

        ChairCriteria all = new ChairCriteria();
        assertEquals(2, chairDao.find(all).size(), "Should load 2 test chairs");

        ChairCriteria filtered = new ChairCriteria();
        filtered.addMaterial("Mesh");
        filtered.addHasArmrests(true);
        filtered.addPriceRange(new Range<>(100.0, 200.0));
        List<Chair> matches = chairDao.find(filtered);
        assertEquals(1, matches.size(), "Should match 1 chair");
        assertEquals("Test Mesh Chair", matches.get(0).getName(), "Matched chair name mismatch");
    }

    private static void testTableAndSofaCsvSources() throws DaoException {
        FurnitureDao<Table> tableDao = new FurnitureDaoImpl<>(new TableCsvSourceImpl("test_tables.csv"));
        TableCriteria tableCriteria = new TableCriteria();
        tableCriteria.addShape("Round");
        assertEquals(1, tableDao.find(tableCriteria).size(), "Should match 1 round table");

        FurnitureDao<Sofa> sofaDao = new FurnitureDaoImpl<>(new SofaCsvSourceImpl("test_sofas.csv"));
        SofaCriteria sofaCriteria = new SofaCriteria();
        sofaCriteria.addFoldable(true);
        List<Sofa> sofas = sofaDao.find(sofaCriteria);
        assertEquals(1, sofas.size(), "Should match 1 foldable sofa");
        assertTrue(sofas.get(0).getTotalCost() > 1000.0, "Sofa total cost should be > 1000");
    }

    private static void testMalformedCsvThrowsDaoException() throws IOException {
        Path tempDir = Files.createTempDirectory("bad_chair_csv");
        Path badCsv = tempDir.resolve("bad_chairs.csv");
        Files.write(badCsv, Arrays.asList("id;name;price", "1;Broken;50"), StandardCharsets.UTF_8);

        FurnitureDao<Chair> badDao = new FurnitureDaoImpl<>(new ChairCsvSourceImpl(badCsv.toString()));
        assertThrows(
                DaoException.class,
                () -> badDao.find(new ChairCriteria()),
                "Malformed semicolon CSV row must throw DaoException");
    }
}
