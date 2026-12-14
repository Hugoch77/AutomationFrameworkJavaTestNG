package com.hugo.framework.driver;

import java.util.Arrays;

public enum BrowserType {
    CHROME, FIREFOX, EDGE;

    public static BrowserType fromString(String value){
        String formattedValue = value.trim().toUpperCase();
        for(BrowserType type : BrowserType.values()){
            if(type.name().equals(formattedValue)){
                return type;
            }
        }
        throw new IllegalArgumentException("Browser not supported: '" + value + "'. Valid values: " + Arrays.toString(BrowserType.values()));
    }
}
