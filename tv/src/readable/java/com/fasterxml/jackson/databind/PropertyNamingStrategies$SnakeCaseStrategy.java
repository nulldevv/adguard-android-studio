package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.PropertyNamingStrategies$NamingBase;

/** PropertyNamingStrategies.java */
public class PropertyNamingStrategies$SnakeCaseStrategy extends PropertyNamingStrategies$NamingBase {
    private static final long serialVersionUID = 2L;

    public String translate(String text) {
        if (text == null) {
            return text;
        } else {
            int number = text.length();
            StringBuilder builder = new StringBuilder(number * 2);
            int number2 = 0;
            int number3 = 0;
            int number4 = number3;

            while (number2 < number) {
                int number5;
                int number6;
                label44: {
                    char character = text.charAt(number2);
                    if (number2 <= 0) {
                        number6 = number3;
                        number5 = number4;
                        if (character == '_') {
                            break label44;
                        }
                    }

                    if (Character.isUpperCase(character)) {
                        number5 = number3;
                        if (number4 == 0) {
                            number5 = number3;
                            if (number3 > 0) {
                                number5 = number3;
                                if (builder.charAt(number3 - 1) != '_') {
                                    builder.append('_');
                                    number5 = number3 + 1;
                                }
                            }
                        }

                        character = Character.toLowerCase(character);
                        byte octet = 1;
                        number3 = number5;
                        number5 = octet;
                    } else {
                        number5 = 0;
                    }

                    builder.append(character);
                    number6 = number3 + 1;
                }

                number2++;
                number3 = number6;
                number4 = number5;
            }

            if (number3 > 0) {
                text = builder.toString();
            }

            return text;
        }
    }
}
