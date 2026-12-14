package com.fasterxml.jackson.databind;

/** PropertyNamingStrategy.java */
public class PropertyNamingStrategy$LowerDotCaseStrategy extends com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase {
    public PropertyNamingStrategy$LowerDotCaseStrategy() {
        super();
    }

    public String translate(String text) {
        return com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase.translateLowerCaseWithSeparator(text, (char) 46);
    }
}
