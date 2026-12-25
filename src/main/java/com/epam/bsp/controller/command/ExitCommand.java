package com.epam.bsp.controller.command;

import com.epam.bsp.controller.Response;
import com.epam.bsp.controller.ResponseImpl;
import java.util.List;

/**
 * Command terminating the console session cleanly.
 */
public class ExitCommand implements Command {
    @Override
    public Response execute(List<String> tokens) {
        return ResponseImpl.exit("Exiting Furniture Warehouse. Goodbye!");
    }
}
