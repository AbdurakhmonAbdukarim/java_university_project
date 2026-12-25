package com.epam.bsp.startup;

import static com.epam.bsp.TestAssertions.assertThrows;
import static com.epam.bsp.TestAssertions.assertTrue;

import com.epam.bsp.controller.Controller;
import com.epam.bsp.controller.ControllerFactory;
import com.epam.bsp.controller.Response;
import com.epam.bsp.dao.DaoFactory;
import com.epam.bsp.service.ServiceFactory;
import com.epam.bsp.view.ViewFactory;

/**
 * Unit tests for reflection-based {@link PropertiesConfigImpl} and single-init factories.
 */
public class PropertiesConfigTest {
    public static void runAll() {
        testValidAppPropertiesInit();
        testMissingPropertiesThrowsIllegalState();
    }

    private static void testValidAppPropertiesInit() {
        Config config = new PropertiesConfigImpl("app");
        config.init();

        assertTrue(DaoFactory.getInstance().getAllDaos().size() == 3, "DaoFactory must register 3 DAOs");
        assertTrue(ServiceFactory.getInstance().getFurnitureService() != null, "ServiceFactory must be initialized");
        Controller controller = ControllerFactory.getInstance().getController();
        assertTrue(controller != null, "ControllerFactory must be initialized");
        assertTrue(ViewFactory.getInstance().getView() != null, "ViewFactory must be initialized");

        Response list = controller.execute(controller.createRequest("list"));
        assertTrue(list.isOk(), "List command on initialized app must succeed");
        assertTrue(list.responseString().contains("Total found: 12"), "Default CSVs should load 12 items");
    }

    private static void testMissingPropertiesThrowsIllegalState() {
        Config missing = new PropertiesConfigImpl("missing_config");
        assertThrows(
                IllegalStateException.class,
                missing::init,
                "Missing properties file must throw IllegalStateException");
    }
}
