package com.epam.bsp.startup;

import com.epam.bsp.view.ConsoleViewImpl;
import com.epam.bsp.view.View;
import com.epam.bsp.view.ViewFactory;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Application entry point bootstrapping configuration, factories, and the console view.
 */
public final class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    private Main() {
    }

    public static void main(String[] args) {
        String propertiesName = (args != null && args.length > 0 && !args[0].trim().isEmpty())
                ? args[0].trim()
                : "app";
        View view = new ConsoleViewImpl();
        try {
            Config config = new PropertiesConfigImpl(propertiesName);
            config.init();
            view = ViewFactory.getInstance().getView();
            view.start();
        } catch (RuntimeException e) {
            LOGGER.log(Level.SEVERE, "Fatal error during application startup", e);
            view.crash(e.getMessage());
        }
    }
}
