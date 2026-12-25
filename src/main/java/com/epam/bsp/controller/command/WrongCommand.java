package com.epam.bsp.controller.command;

import com.epam.bsp.controller.Response;
import com.epam.bsp.controller.ResponseImpl;
import java.util.List;

/**
 * Fallback command for unrecognized or empty user input.
 */
public class WrongCommand implements Command {
    @Override
    public Response execute(List<String> tokens) {
        String name = tokens.isEmpty() ? "<empty>" : tokens.get(0);
        return ResponseImpl.error("Unknown command: '" + name + "'. Type 'help' to see available commands.");
    }
}
