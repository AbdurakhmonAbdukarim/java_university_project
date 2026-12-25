package com.epam.bsp;

import com.epam.bsp.dao.CsvDaoTest;
import com.epam.bsp.entity.EntityTest;

/**
 * Pure-Java test runner executing all unit test suites.
 */
public final class TestRunner {
    private TestRunner() {
    }

    public static void main(String[] args) throws Exception {
        EntityTest.runAll();
        System.out.println("[PASS] EntityTest");

        CsvDaoTest.runAll();
        System.out.println("[PASS] CsvDaoTest");

        System.out.println("All unit tests passed!");
    }
}
