package com.epam.bsp.startup;

import com.epam.bsp.controller.Controller;
import com.epam.bsp.controller.ControllerFactory;
import com.epam.bsp.dao.DaoFactory;
import com.epam.bsp.dao.FurnitureDao;
import com.epam.bsp.dao.FurnitureDaoImpl;
import com.epam.bsp.dao.Source;
import com.epam.bsp.entity.Furniture;
import com.epam.bsp.service.FurnitureService;
import com.epam.bsp.service.ServiceFactory;
import com.epam.bsp.view.View;
import com.epam.bsp.view.ViewFactory;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

/**
 * Reflection-based {@link Config} implementation wiring DAL, Service, Controller, and View.
 */
public class PropertiesConfigImpl implements Config {
    private static final String[] DAO_CATEGORIES = {"chair", "table", "sofa"};
    private final String propertiesName;

    public PropertiesConfigImpl() {
        this("app");
    }

    public PropertiesConfigImpl(String propertiesName) {
        if (propertiesName == null || propertiesName.trim().isEmpty()) {
            throw new IllegalArgumentException("Properties name must not be blank");
        }
        this.propertiesName = propertiesName.trim();
    }

    @Override
    public void init() {
        Properties props = loadProperties(propertiesName + ".properties");
        String base = requireProperty(props, "base");

        initDao(props, base);
        initService(props, base);
        initController(props, base);
        initView(props, base);
    }

    private Properties loadProperties(String fileName) {
        Properties props = new Properties();
        try (InputStream stream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (stream == null) {
                throw new IllegalStateException("Configuration file not found on classpath: " + fileName);
            }
            props.load(stream);
            return props;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read configuration file: " + fileName, e);
        }
    }

    @SuppressWarnings("unchecked")
    private void initDao(Properties props, String base) {
        String daoMode = requireProperty(props, "dao");
        if (!"csv".equalsIgnoreCase(daoMode)) {
            throw new IllegalStateException("Unsupported dao mode: " + daoMode);
        }
        Map<Class<? extends Furniture>, FurnitureDao<? extends Furniture>> daos = new LinkedHashMap<>();
        for (String category : DAO_CATEGORIES) {
            String fqcn = base + "." + requireProperty(props, "dao." + category);
            String csvPath = requireProperty(props, "dao." + category + ".csv");
            Source<? extends Furniture> source =
                    instantiate(fqcn, Source.class, new Class<?>[] {String.class}, csvPath);
            daos.put(source.getEntityType(), new FurnitureDaoImpl<>(source));
        }
        DaoFactory.getInstance().init(daos);
    }

    private void initService(Properties props, String base) {
        String fqcn = base + "." + requireProperty(props, "service");
        FurnitureService service = instantiate(fqcn, FurnitureService.class, new Class<?>[0]);
        ServiceFactory.getInstance().init(service);
    }

    private void initController(Properties props, String base) {
        String fqcn = base + "." + requireProperty(props, "controller");
        Controller controller = instantiate(fqcn, Controller.class, new Class<?>[0]);
        ControllerFactory.getInstance().init(controller);
    }

    private void initView(Properties props, String base) {
        String fqcn = base + "." + requireProperty(props, "view");
        View view = instantiate(fqcn, View.class, new Class<?>[0]);
        ViewFactory.getInstance().init(view);
    }

    private static String requireProperty(Properties props, String key) {
        String value = props.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Missing required property: " + key);
        }
        return value.trim();
    }

    private static <T> T instantiate(
            String className, Class<T> expectedType, Class<?>[] paramTypes, Object... args) {
        try {
            Class<?> clazz = Class.forName(className);
            Object instance = clazz.getDeclaredConstructor(paramTypes).newInstance(args);
            return expectedType.cast(instance);
        } catch (ReflectiveOperationException | ClassCastException e) {
            throw new IllegalStateException("Failed to instantiate " + className, e);
        }
    }
}
