package com.fasterxml.jackson.databind;

/** PropertyNamingStrategy.java */
public class PropertyNamingStrategy$UpperCamelCaseStrategy extends com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase {
    public PropertyNamingStrategy$UpperCamelCaseStrategy() {
        super();
    }

    public String translate(String text) {
        if (text == null) {
            return text;
        }
        boolean flag = text.isEmpty();
        if (!flag) {
            char value = text.charAt(0);
            char value2 = Character.toUpperCase(value);
            if ((int) value != (int) value2) {
                StringBuilder stringBuilder = new StringBuilder(text);
                stringBuilder.setCharAt(0, value2);
                return stringBuilder.toString();
            }
            return text;
        }
        return text;
    }
}
