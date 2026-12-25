package com.epam.bsp.service;

import static com.epam.bsp.TestAssertions.assertEquals;
import static com.epam.bsp.TestAssertions.assertThrows;
import static com.epam.bsp.TestAssertions.assertTrue;

import com.epam.bsp.dao.DaoFactory;
import com.epam.bsp.dao.FurnitureDao;
import com.epam.bsp.dao.FurnitureDaoImpl;
import com.epam.bsp.dao.criteria.ChairCriteria;
import com.epam.bsp.dao.criteria.Range;
import com.epam.bsp.dao.csv.ChairCsvSourceImpl;
import com.epam.bsp.dao.csv.SofaCsvSourceImpl;
import com.epam.bsp.dao.csv.TableCsvSourceImpl;
import com.epam.bsp.entity.Chair;
import com.epam.bsp.entity.Furniture;
import com.epam.bsp.entity.Sofa;
import com.epam.bsp.entity.Table;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Unit tests for {@link FurnitureServiceImpl} and {@link ServiceFactory}.
 */
public class FurnitureServiceTest {
    private static boolean daoInitialized = false;

    public static void runAll() throws Exception {
        ensureTestDaoFactory();
        testFindWithCriteria();
        testListAllSortedAndInvalidSortField();
        testCalculateTotalInventoryCost();
    }

    public static void ensureTestDaoFactory() {
        if (daoInitialized) {
            return;
        }
        Map<Class<? extends Furniture>, FurnitureDao<? extends Furniture>> map = new LinkedHashMap<>();
        map.put(Chair.class, new FurnitureDaoImpl<>(new ChairCsvSourceImpl("test_chairs.csv")));
        map.put(Table.class, new FurnitureDaoImpl<>(new TableCsvSourceImpl("test_tables.csv")));
        map.put(Sofa.class, new FurnitureDaoImpl<>(new SofaCsvSourceImpl("test_sofas.csv")));
        DaoFactory.getInstance().init(map);
        daoInitialized = true;
    }

    private static void testFindWithCriteria() throws ServiceException {
        FurnitureService service = new FurnitureServiceImpl();
        ChairCriteria criteria = new ChairCriteria();
        criteria.addPriceRange(new Range<>(100.0, 200.0));
        List<Chair> chairs = service.find(criteria);
        assertEquals(1, chairs.size(), "Should find 1 chair in [100, 200]");
        assertEquals("Test Mesh Chair", chairs.get(0).getName(), "Chair name mismatch");
    }

    private static void testListAllSortedAndInvalidSortField() throws ServiceException {
        FurnitureService service = new FurnitureServiceImpl();
        List<Furniture> byPriceDesc = service.listAllSorted("price", false);
        assertEquals(4, byPriceDesc.size(), "Should list all 4 test furniture items");
        assertTrue(
                byPriceDesc.get(0).getPrice() >= byPriceDesc.get(1).getPrice(),
                "Items should be sorted descending by price");

        assertThrows(
                ServiceException.class,
                () -> service.listAllSorted("unknown_field", true),
                "Unsupported sort field must throw ServiceException");
    }

    private static void testCalculateTotalInventoryCost() throws ServiceException {
        FurnitureService service = new FurnitureServiceImpl();
        // 80*5 + 160*3 + 210*4 + 750*2 = 400 + 480 + 840 + 1500 = 3220.0
        assertEquals(3220.0, service.calculateTotalInventoryCost(), "Total inventory cost mismatch");
    }
}
