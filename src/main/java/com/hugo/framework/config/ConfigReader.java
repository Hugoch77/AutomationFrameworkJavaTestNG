package com.hugo.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties FILE_PROPERTIES = loadFile();

    private ConfigReader() {
        // Clase utilitaria: no debe instanciarse
    }

    public static String get(String key) {
        // Prioridad: -D de la terminal > config.properties
        String value = System.getProperty(key);
        if (value == null) {
            value = FILE_PROPERTIES.getProperty(key);
        }
        if (value == null) {
            throw new IllegalStateException("Falta la clave de configuración: " + key);
        }
        return value.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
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
}
