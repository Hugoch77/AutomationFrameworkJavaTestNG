package com.hugo.framework.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class JsonReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonReader(){
        // Utility class: Must not be instantiated
    }

    public static <T> List<T> readList(String resourcePath, Class<T> type){
        // getResourceAsStream searches in the classpath, same as ConfigReader
        try (InputStream input = JsonReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IllegalStateException(resourcePath + " Not found in the classpath");
            }
            CollectionType listType = MAPPER.getTypeFactory().constructCollectionType(List.class, type);
            return MAPPER.readValue(input, listType);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + resourcePath, e);
        }
    }
}
