package com.epam.bsp.controller.command;

import com.epam.bsp.controller.Response;
import java.util.List;

/**
 * Command contract for handling a parsed user query.
 */
public interface Command {
    Response execute(List<String> tokens);
}
