package com.epam.bsp.controller.command;

import com.epam.bsp.controller.Response;
import com.epam.bsp.controller.ResponseImpl;
import com.epam.bsp.service.FurnitureService;
import com.epam.bsp.service.ServiceException;
import java.util.List;
import java.util.Locale;

/**
 * Command calculating the total inventory value across the warehouse.
 */
public class CostCommand implements Command {
    private final FurnitureService service;

    public CostCommand(FurnitureService service) {
        this.service = service;
    }

    @Override
    public Response execute(List<String> tokens) {
        try {
            double total = service.calculateTotalInventoryCost();
            return ResponseImpl.ok(String.format(Locale.ROOT, "Total Warehouse Inventory Value: $%.2f", total));
        } catch (ServiceException e) {
            return ResponseImpl.fatalError("Service unavailable: " + e.getMessage());
        }
    }
}
