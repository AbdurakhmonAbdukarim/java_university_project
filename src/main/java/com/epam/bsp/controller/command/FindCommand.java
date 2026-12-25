package com.epam.bsp.controller.command;

import com.epam.bsp.controller.Response;
import com.epam.bsp.controller.ResponseImpl;
import com.epam.bsp.dao.criteria.AbstractCriteria;
import com.epam.bsp.dao.criteria.ChairCriteria;
import com.epam.bsp.dao.criteria.FurnitureCriteria;
import com.epam.bsp.dao.criteria.SearchCriteria;
import com.epam.bsp.dao.criteria.SofaCriteria;
import com.epam.bsp.dao.criteria.TableCriteria;
import com.epam.bsp.entity.Furniture;
import com.epam.bsp.service.FurnitureService;
import com.epam.bsp.service.ServiceException;
import java.util.List;
import java.util.Map;

/**
 * Command handling {@code find <category> [key=value ...]} queries.
 */
public class FindCommand implements Command {
    private final FurnitureService service;

    public FindCommand(FurnitureService service) {
        this.service = service;
    }

    @Override
    public Response execute(List<String> tokens) {
        if (tokens.size() < 2) {
            return ResponseImpl.error(
                    "Usage: find <chair|table|sofa|all> [key=value ...]. Example: find chair material=Mesh price=100;200");
        }
        String category = tokens.get(1).toLowerCase();
        try {
            Map<String, String> params = QueryParser.parseKeyValues(tokens, 2);
            SearchCriteria<? extends Furniture> criteria = buildCriteria(category, params);
            List<? extends Furniture> results = service.find(criteria);
            return ResponseFormatter.formatFurnitureList(
                    results, "No matching products found in Furniture Warehouse.");
        } catch (IllegalArgumentException e) {
            return ResponseImpl.error("Invalid search parameters: " + e.getMessage());
        } catch (ServiceException e) {
            return ResponseImpl.fatalError("Service unavailable: " + e.getMessage());
        }
    }

    private SearchCriteria<? extends Furniture> buildCriteria(String category, Map<String, String> params) {
        switch (category) {
            case "chair":
                ChairCriteria chair = new ChairCriteria();
                applyCommon(chair, params);
                applyChairParams(chair, params);
                return chair;
            case "table":
                TableCriteria table = new TableCriteria();
                applyCommon(table, params);
                applyTableParams(table, params);
                return table;
            case "sofa":
                SofaCriteria sofa = new SofaCriteria();
                applyCommon(sofa, params);
                applySofaParams(sofa, params);
                return sofa;
            case "all":
            case "furniture":
                FurnitureCriteria all = new FurnitureCriteria();
                applyCommon(all, params);
                return all;
            default:
                throw new IllegalArgumentException("Unknown category: " + category + " (use chair, table, sofa, or all)");
        }
    }

    private void applyCommon(AbstractCriteria<?> criteria, Map<String, String> params) {
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String val = entry.getValue();
            switch (key) {
                case "id":
                    criteria.addId(QueryParser.parseInt(val, "id"));
                    break;
                case "name":
                    criteria.addNameContains(val);
                    break;
                case "price":
                    criteria.addPriceRange(QueryParser.parseDoubleRange(val, "price"));
                    break;
                case "weight":
                    criteria.addWeightRange(QueryParser.parseDoubleRange(val, "weight"));
                    break;
                case "quantity":
                    criteria.addQuantityRange(QueryParser.parseIntRange(val, "quantity"));
                    break;
                default:
                    // Category-specific parameters are validated below
                    break;
            }
        }
    }

    private void applyChairParams(ChairCriteria criteria, Map<String, String> params) {
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String val = entry.getValue();
            if (isCommonKey(key)) {
                continue;
            }
            switch (key) {
                case "material":
                    criteria.addMaterial(val);
                    break;
                case "armrests":
                    criteria.addHasArmrests(QueryParser.parseBoolean(val, "armrests"));
                    break;
                case "maxload":
                    criteria.addMaxLoadRange(QueryParser.parseIntRange(val, "maxload"));
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported chair parameter: " + key);
            }
        }
    }

    private void applyTableParams(TableCriteria criteria, Map<String, String> params) {
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String val = entry.getValue();
            if (isCommonKey(key)) {
                continue;
            }
            switch (key) {
                case "shape":
                    criteria.addShape(val);
                    break;
                case "seats":
                    criteria.addSeatingCapacityRange(QueryParser.parseIntRange(val, "seats"));
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported table parameter: " + key);
            }
        }
    }

    private void applySofaParams(SofaCriteria criteria, Map<String, String> params) {
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String val = entry.getValue();
            if (isCommonKey(key)) {
                continue;
            }
            switch (key) {
                case "upholstery":
                    criteria.addUpholstery(val);
                    break;
                case "seats":
                    criteria.addSeatsRange(QueryParser.parseIntRange(val, "seats"));
                    break;
                case "foldable":
                    criteria.addFoldable(QueryParser.parseBoolean(val, "foldable"));
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported sofa parameter: " + key);
            }
        }
    }

    private static boolean isCommonKey(String key) {
        return "id".equals(key)
                || "name".equals(key)
                || "price".equals(key)
                || "weight".equals(key)
                || "quantity".equals(key);
    }
}
