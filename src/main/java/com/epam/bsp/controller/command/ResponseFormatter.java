package com.epam.bsp.controller.command;

import com.epam.bsp.controller.Response;
import com.epam.bsp.controller.ResponseImpl;
import com.epam.bsp.entity.Furniture;
import java.util.List;

/**
 * Shared formatter for furniture list responses.
 */
final class ResponseFormatter {
    private ResponseFormatter() {
    }

    static Response formatFurnitureList(List<? extends Furniture> items, String emptyMessage) {
        if (items.isEmpty()) {
            return ResponseImpl.ok(emptyMessage);
        }
        StringBuilder sb = new StringBuilder();
        for (Furniture item : items) {
            sb.append(item).append(System.lineSeparator());
        }
        sb.append("Total found: ").append(items.size());
        return ResponseImpl.ok(sb.toString());
    }
}
