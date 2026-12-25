package com.epam.bsp.controller.command;

import com.epam.bsp.controller.Response;
import com.epam.bsp.controller.ResponseImpl;
import com.epam.bsp.entity.Furniture;
import com.epam.bsp.service.FurnitureService;
import com.epam.bsp.service.ServiceException;
import java.util.List;
import java.util.Map;

/**
 * Command handling {@code list [sort=id|name|category|price|weight|quantity|totalCost] [order=asc|desc]}.
 */
public class ListCommand implements Command {
    private final FurnitureService service;

    public ListCommand(FurnitureService service) {
        this.service = service;
    }

    @Override
    public Response execute(List<String> tokens) {
        try {
            Map<String, String> params = QueryParser.parseKeyValues(tokens, 1);
            String sortBy = params.getOrDefault("sort", "id");
            String order = params.getOrDefault("order", "asc").toLowerCase();
            if (!"asc".equals(order) && !"desc".equals(order)) {
                return ResponseImpl.error("Invalid sort order: " + order + " (use asc or desc)");
            }
            List<Furniture> items = service.listAllSorted(sortBy, "asc".equals(order));
            return ResponseFormatter.formatFurnitureList(items, "Furniture Warehouse is empty.");
        } catch (IllegalArgumentException e) {
            return ResponseImpl.error(e.getMessage());
        } catch (ServiceException e) {
            return ResponseImpl.error("Unable to list furniture: " + e.getMessage());
        }
    }
}
