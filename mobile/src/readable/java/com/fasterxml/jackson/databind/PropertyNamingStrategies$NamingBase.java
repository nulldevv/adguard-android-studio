package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;

/** PropertyNamingStrategies.java */
public abstract class PropertyNamingStrategies$NamingBase extends PropertyNamingStrategy {
    private static final long serialVersionUID = 2L;

    public String nameForConstructorParameter(MapperConfig mapperConfig, AnnotatedParameter annotatedParameter, String text) {
        return this.translate(text);
    }

    public String nameForField(MapperConfig mapperConfig, AnnotatedField annotatedField, String text) {
        return this.translate(text);
    }

    public String nameForGetterMethod(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, String text) {
        return this.translate(text);
    }

    public String nameForSetterMethod(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, String text) {
        return this.translate(text);
    }

    public abstract String translate(String text);

    public String translateLowerCaseWithSeparator(String text, char character) {
        if (text == null) {
            return text;
        } else {
            int number = text.length();
            if (number == 0) {
                return text;
            } else {
                StringBuilder builder = new StringBuilder((number >> 1) + number);
                int number2 = 0;

                for (int index = 0; number2 < number; number2++) {
                    char character2 = text.charAt(number2);
                    char character3 = Character.toLowerCase(character2);
                    if (character3 == character2) {
                        if (index > 1) {
                            builder.insert(builder.length() - 1, character);
                        }

                        index = 0;
                    } else {
                        if (index == 0 && number2 > 0) {
                            builder.append(character);
                        }

                        index++;
                    }

                    builder.append(character3);
                }

                return builder.toString();
            }
        }
    }
}
