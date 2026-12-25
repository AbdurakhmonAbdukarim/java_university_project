package com.epam.bsp.view;

import com.epam.bsp.controller.Controller;
import com.epam.bsp.controller.ControllerFactory;
import com.epam.bsp.controller.Response;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * Console-based {@link View} implementation for Furniture Warehouse.
 */
public class ConsoleViewImpl implements View {
    private static final String APP_NAME = "Furniture Warehouse";
    private static final String VERSION = "1.0.0";
    private static final String CREATED_DATE = "2026-12-26";
    private static final String DEVELOPER =
            "Abdurakhmon Abdukarimov (Abdurakhmon_Abdukarimov@student.itpu.uz)";

    private final Scanner scanner;
    private final PrintStream out;
    private final PrintStream err;

    public ConsoleViewImpl() {
        this(System.in, System.out, System.err);
    }

    public ConsoleViewImpl(InputStream in, PrintStream out, PrintStream err) {
        this.scanner = new Scanner(in);
        this.out = out;
        this.err = err;
    }

    @Override
    public void start() {
        Controller controller = ControllerFactory.getInstance().getController();
        printBanner(controller);

        while (true) {
            out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine();
            Response response = controller.execute(controller.createRequest(input));
            if (response.isOk()) {
                out.println(response.responseString());
            } else {
                out.println("Error: " + response.responseString());
            }
            if (response.isOut()) {
                break;
            }
        }
    }

    @Override
    public void crash(String message) {
        err.println("====================================================");
        err.println(APP_NAME + " failed to start: " + message);
        err.println("Please verify app.properties and CSV resources.");
        err.println("====================================================");
    }

    private void printBanner(Controller controller) {
        out.println("====================================================");
        out.println("  " + APP_NAME + " | Version: " + VERSION + " | Date: " + CREATED_DATE);
        out.println("  Developer: " + DEVELOPER);
        out.println("====================================================");
        Response help = controller.execute(controller.createRequest("help"));
        out.println(help.responseString());
        out.println("----------------------------------------------------");
    }
}
