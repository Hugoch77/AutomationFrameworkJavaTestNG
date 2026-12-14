package com.hugo.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties FILE_PROPERTIES = loadFile();

    private ConfigReader() {
        // Utility class: Must not be instantiated
    }

    private static Properties loadFile() {
        Properties properties = new Properties();
        // getResourceAsStream busca en el classpath: funciona igual en IntelliJ, Maven y CI
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new IllegalStateException("No se encontró " + CONFIG_FILE + " en el classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer " + CONFIG_FILE, e);
        }
        return properties;
    }

    public static String get(String key) {
        // Prioridad: -D de la terminal > config.properties. Un valor vacío cuenta como ausente.
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) {
            value = FILE_PROPERTIES.getProperty(key);
        }
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Falta la clave de configuración: " + key);
        }
        return value.trim();
    }
}
