package com.epam.bsp;

import com.epam.bsp.controller.ControllerTest;
import com.epam.bsp.dao.CsvDaoTest;
import com.epam.bsp.entity.EntityTest;
import com.epam.bsp.service.FurnitureServiceTest;
import com.epam.bsp.startup.PropertiesConfigTest;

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

        FurnitureServiceTest.runAll();
        System.out.println("[PASS] FurnitureServiceTest");

        ControllerTest.runAll();
        System.out.println("[PASS] ControllerTest");

        PropertiesConfigTest.runAll();
        System.out.println("[PASS] PropertiesConfigTest");

        System.out.println("All unit tests passed!");
    }
}
