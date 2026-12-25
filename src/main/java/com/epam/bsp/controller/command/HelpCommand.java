package com.epam.bsp.controller.command;

import com.epam.bsp.controller.Response;
import com.epam.bsp.controller.ResponseImpl;
import java.util.List;

/**
 * Command displaying available console commands and syntax examples.
 */
public class HelpCommand implements Command {
    public static String getUsageText() {
        return String.join(
                System.lineSeparator(),
                "Available Commands:",
                "  list [sort=id|name|category|price|weight|quantity|totalCost] [order=asc|desc]",
                "  find <chair|table|sofa|all> [key=value ...]",
                "       Examples:",
                "         find chair material=Mesh price=100;200",
                "         find table shape=Round seats=2;6",
                "         find sofa foldable=true",
                "         find all name=\"Oak\" price=;500",
                "  cost   - Calculate total warehouse inventory value",
                "  help   - Show this command list",
                "  exit   - Exit the application");
    }

    @Override
    public Response execute(List<String> tokens) {
        return ResponseImpl.ok(getUsageText());
    }
}
