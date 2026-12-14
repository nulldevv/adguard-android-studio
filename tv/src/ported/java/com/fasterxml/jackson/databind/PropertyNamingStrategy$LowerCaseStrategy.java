package com.fasterxml.jackson.databind;

/** PropertyNamingStrategy.java */
public class PropertyNamingStrategy$LowerCaseStrategy extends com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase {
    public PropertyNamingStrategy$LowerCaseStrategy() {
        super();
    }

    public String translate(String text) {
        return text.toLowerCase();
    }
}
