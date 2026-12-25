package com.epam.bsp.dao.csv;

import com.epam.bsp.dao.DaoException;
import com.epam.bsp.dao.Source;
import com.epam.bsp.entity.Furniture;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Shared semicolon-delimited CSV {@link Source} base class.
 */
public abstract class AbstractCsvSource<A extends Furniture> implements Source<A> {
    private static final String DELIMITER = ";";

    private final String csvLocation;
    private BufferedReader reader;
    private String nextLine;

    protected AbstractCsvSource(String csvLocation) {
        if (csvLocation == null || csvLocation.trim().isEmpty()) {
            throw new IllegalArgumentException("CSV location must not be blank");
        }
        this.csvLocation = csvLocation.trim();
    }

    protected abstract A parseRow(String[] columns) throws DaoException;

    @Override
    public void init() throws DaoException {
        closeQuietly();
        try {
            reader = openReader();
            // Skip header row
            String header = reader.readLine();
            if (header == null) {
                throw new DaoException("CSV source is empty: " + csvLocation);
            }
            advance();
        } catch (IOException e) {
            closeQuietly();
            throw new DaoException("Failed to initialize CSV source: " + csvLocation, e);
        }
    }

    @Override
    public boolean hasNext() {
        return nextLine != null;
    }

    @Override
    public A next() throws DaoException {
        if (nextLine == null) {
            throw new DaoException("No more rows in CSV source: " + csvLocation);
        }
        String current = nextLine;
        try {
            advance();
        } catch (IOException e) {
            throw new DaoException("Failed to read next row from CSV source: " + csvLocation, e);
        }
        String[] columns = current.split(DELIMITER, -1);
        return parseRow(columns);
    }

    @Override
    public void close() throws IOException {
        if (reader != null) {
            reader.close();
            reader = null;
        }
        nextLine = null;
    }

    private void advance() throws IOException {
        String line;
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                nextLine = trimmed;
                return;
            }
        }
        nextLine = null;
    }

    private BufferedReader openReader() throws IOException, DaoException {
        Path direct = Paths.get(csvLocation);
        if (Files.exists(direct)) {
            return Files.newBufferedReader(direct, StandardCharsets.UTF_8);
        }
        InputStream stream = getClass().getClassLoader().getResourceAsStream(csvLocation);
        if (stream == null) {
            throw new DaoException("CSV resource not found on disk or classpath: " + csvLocation);
        }
        return new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
    }

    private void closeQuietly() {
        try {
            close();
        } catch (IOException ignored) {
            // Best-effort cleanup during re-init
        }
    }

    protected static int parseInt(String value, String field) throws DaoException {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new DaoException("Invalid integer for " + field + ": " + value, e);
        }
    }

    protected static double parseDouble(String value, String field) throws DaoException {
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            throw new DaoException("Invalid number for " + field + ": " + value, e);
        }
    }

    protected static boolean parseBoolean(String value, String field) throws DaoException {
        String normalized = value.trim().toLowerCase();
        if ("true".equals(normalized) || "yes".equals(normalized)) {
            return true;
        }
        if ("false".equals(normalized) || "no".equals(normalized)) {
            return false;
        }
        throw new DaoException("Invalid boolean for " + field + ": " + value);
    }
}
