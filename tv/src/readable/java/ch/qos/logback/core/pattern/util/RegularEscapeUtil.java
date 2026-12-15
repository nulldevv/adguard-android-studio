package ch.qos.logback.core.pattern.util;

public class RegularEscapeUtil implements IEscapeUtil {
    public static String basicEscape(String text) {
        int number = text.length();
        StringBuilder builder = new StringBuilder(number);
        int number2 = 0;

        while (number2 < number) {
            int number3 = number2 + 1;
            char character = text.charAt(number2);
            if (character == '\\') {
                int number4 = number2 + 2;
                char character2 = text.charAt(number3);
                if (character2 == 'n') {
                    character = '\n';
                    number2 = number4;
                } else if (character2 == 'r') {
                    character = '\r';
                    number2 = number4;
                } else if (character2 == 't') {
                    character = '\t';
                    number2 = number4;
                } else {
                    number2 = number4;
                    character = character2;
                    if (character2 == 'f') {
                        character = '\f';
                        number2 = number4;
                    }
                }
            } else {
                number2 = number3;
            }

            builder.append(character);
        }

        return builder.toString();
    }

    public void escape(String text, StringBuffer buffer, char character, int number) {
        if (text.indexOf(character) >= 0 || character == '\\') {
            buffer.append(character);
        } else if (character != '_') {
            if (character != 'n') {
                if (character != 'r') {
                    if (character != 't') {
                        String text2 = this.formatEscapeCharsForListing(text);
                        StringBuilder builder = new StringBuilder();
                        builder.append("Illegal char '");
                        builder.append(character);
                        builder.append(" at column ");
                        builder.append(number);
                        builder.append(". Only \\\\, \\_");
                        builder.append(text2);
                        builder.append(", \\t, \\n, \\r combinations are allowed as escape characters.");
                        throw new IllegalArgumentException(builder.toString());
                    }

                    character = '\t';
                } else {
                    character = '\r';
                }
            } else {
                character = '\n';
            }

            buffer.append(character);
        }
    }

    public String formatEscapeCharsForListing(String text) {
        StringBuilder builder = new StringBuilder();

        for (int index = 0; index < text.length(); index++) {
            builder.append(", \\");
            builder.append(text.charAt(index));
        }

        return builder.toString();
    }
}
