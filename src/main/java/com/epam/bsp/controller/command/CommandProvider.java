package com.epam.bsp.controller.command;

import com.epam.bsp.service.FurnitureService;
import java.util.HashMap;
import java.util.Map;

/**
 * Registry mapping command names to {@link Command} implementations.
 */
public class CommandProvider {
    private final Map<String, Command> commands = new HashMap<>();
    private final Command wrongCommand = new WrongCommand();

    public CommandProvider(FurnitureService service) {
        if (service == null) {
            throw new IllegalArgumentException("FurnitureService must not be null");
        }
        commands.put("list", new ListCommand(service));
        commands.put("find", new FindCommand(service));
        commands.put("cost", new CostCommand(service));
        commands.put("help", new HelpCommand());
        commands.put("exit", new ExitCommand());
    }

    public Command getCommand(String name) {
        if (name == null || name.trim().isEmpty()) {
            return wrongCommand;
        }
        return commands.getOrDefault(name.trim().toLowerCase(), wrongCommand);
    }
}
