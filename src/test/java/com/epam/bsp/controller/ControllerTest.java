package com.epam.bsp.controller;

import static com.epam.bsp.TestAssertions.assertFalse;
import static com.epam.bsp.TestAssertions.assertTrue;

import com.epam.bsp.dao.criteria.SearchCriteria;
import com.epam.bsp.entity.Furniture;
import com.epam.bsp.service.FurnitureService;
import com.epam.bsp.service.FurnitureServiceImpl;
import com.epam.bsp.service.FurnitureServiceTest;
import com.epam.bsp.service.ServiceException;
import java.util.List;

/**
 * Unit tests for {@link ControllerImpl} and Command Pattern execution.
 */
public class ControllerTest {
    public static void runAll() {
        FurnitureServiceTest.ensureTestDaoFactory();
        Controller controller = new ControllerImpl(new FurnitureServiceImpl());

        testValidCommands(controller);
        testInvalidCommands(controller);
        testExitCommand(controller);
        testServiceUnavailableReturnsFatalResponse();
    }

    private static void testValidCommands(Controller controller) {
        Response findChair = controller.execute(
                controller.createRequest("find chair material=Mesh price=100;200"));
        assertTrue(findChair.isOk(), "Valid find should succeed");
        assertFalse(findChair.isOut(), "Valid find should not exit");
        assertTrue(findChair.responseString().contains("Test Mesh Chair"), "Should find Test Mesh Chair");

        Response findEmpty = controller.execute(controller.createRequest("find sofa upholstery=Silk"));
        assertTrue(findEmpty.isOk(), "Empty search should still be ok");
        assertTrue(
                findEmpty.responseString().contains("No matching products found"),
                "Empty search must report no matches");

        Response listSorted = controller.execute(controller.createRequest("list sort=price order=desc"));
        assertTrue(listSorted.isOk(), "Sorted list should succeed");
        assertTrue(listSorted.responseString().contains("Total found: 4"), "Should list all 4 items");

        Response cost = controller.execute(controller.createRequest("cost"));
        assertTrue(cost.isOk(), "Cost command should succeed");
        assertTrue(cost.responseString().contains("$3220.00"), "Total cost should match $3220.00");

        Response help = controller.execute(controller.createRequest("help"));
        assertTrue(help.isOk(), "Help command should succeed");
        assertTrue(help.responseString().contains("Available Commands:"), "Help should list commands");
    }

    private static void testInvalidCommands(Controller controller) {
        String[] badInputs = {
            "",
            "unknown_cmd",
            "find",
            "find unknown_category",
            "find chair badparam=123",
            "find chair name=\"unclosed",
            "list order=sideways"
        };
        for (String bad : badInputs) {
            Response resp = controller.execute(controller.createRequest(bad));
            assertFalse(resp.isOk(), "Invalid input should return isOk=false: " + bad);
            assertFalse(resp.isOut(), "Recoverable error should not terminate app: " + bad);
        }
    }

    private static void testExitCommand(Controller controller) {
        Response exit = controller.execute(controller.createRequest("exit"));
        assertTrue(exit.isOk(), "Exit should return isOk=true");
        assertTrue(exit.isOut(), "Exit should return isOut=true");
    }

    private static void testServiceUnavailableReturnsFatalResponse() {
        FurnitureService brokenService = new FurnitureService() {
            @Override
            public <A extends Furniture> List<A> find(SearchCriteria<A> criteria) throws ServiceException {
                throw new ServiceException("Database offline");
            }

            @Override
            public List<Furniture> listAllSorted(String sortBy, boolean ascending) throws ServiceException {
                throw new ServiceException("Database offline");
            }

            @Override
            public double calculateTotalInventoryCost() throws ServiceException {
                throw new ServiceException("Database offline");
            }
        };
        Controller controller = new ControllerImpl(brokenService);
        Response resp = controller.execute(controller.createRequest("find all"));
        assertFalse(resp.isOk(), "ServiceException should return isOk=false");
        assertTrue(resp.isOut(), "ServiceException should return isOut=true");
    }
}
