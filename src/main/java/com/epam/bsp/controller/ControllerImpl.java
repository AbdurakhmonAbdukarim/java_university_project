package com.epam.bsp.controller;

import com.epam.bsp.controller.command.Command;
import com.epam.bsp.controller.command.CommandProvider;
import com.epam.bsp.controller.command.QueryParser;
import com.epam.bsp.service.FurnitureService;
import com.epam.bsp.service.ServiceFactory;
import java.util.List;

/**
 * Front {@link Controller} routing raw requests through {@link CommandProvider}.
 */
public class ControllerImpl implements Controller {
    private final CommandProvider commandProvider;

    public ControllerImpl() {
        this(ServiceFactory.getInstance().getFurnitureService());
    }

    public ControllerImpl(FurnitureService service) {
        this.commandProvider = new CommandProvider(service);
    }

    @Override
    public Request createRequest(String rawInput) {
        return new RequestImpl(rawInput);
    }

    @Override
    public Response execute(Request request) {
        if (request == null) {
            return ResponseImpl.error("Request must not be null");
        }
        try {
            List<String> tokens = QueryParser.tokenize(request.requestString());
            if (tokens.isEmpty()) {
                return commandProvider.getCommand("").execute(tokens);
            }
            Command command = commandProvider.getCommand(tokens.get(0));
            return command.execute(tokens);
        } catch (IllegalArgumentException e) {
            return ResponseImpl.error(e.getMessage());
        }
    }
}
