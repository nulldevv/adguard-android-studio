package com.fasterxml.jackson.databind;

/** PropertyNamingStrategies.java */
public class PropertyNamingStrategies$LowerDotCaseStrategy extends com.fasterxml.jackson.databind.PropertyNamingStrategies$NamingBase {
    private static final long serialVersionUID = 2L;

    public PropertyNamingStrategies$LowerDotCaseStrategy() {
        super();
    }

    public String translate(String text) {
        return this.translateLowerCaseWithSeparator(text, (char) 46);
    }
}
