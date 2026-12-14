package com.fasterxml.jackson.databind;

/** PropertyNamingStrategy.java */
public class PropertyNamingStrategy$KebabCaseStrategy extends com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase {
    public PropertyNamingStrategy$KebabCaseStrategy() {
        super();
    }

    public String translate(String text) {
        return com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase.translateLowerCaseWithSeparator(text, (char) 45);
    }
}
