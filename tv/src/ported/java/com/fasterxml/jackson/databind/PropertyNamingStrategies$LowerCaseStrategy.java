package com.fasterxml.jackson.databind;

/** PropertyNamingStrategies.java */
public class PropertyNamingStrategies$LowerCaseStrategy extends com.fasterxml.jackson.databind.PropertyNamingStrategies$NamingBase {
    private static final long serialVersionUID = 2L;

    public PropertyNamingStrategies$LowerCaseStrategy() {
        super();
    }

    public String translate(String text) {
        return text.toLowerCase();
    }
}
