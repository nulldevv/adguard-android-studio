package com.fasterxml.jackson.databind;

/** PropertyNamingStrategies.java */
public class PropertyNamingStrategies$UpperCamelCaseStrategy extends com.fasterxml.jackson.databind.PropertyNamingStrategies$NamingBase {
    private static final long serialVersionUID = 2L;

    public PropertyNamingStrategies$UpperCamelCaseStrategy() {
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
