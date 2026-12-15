package ch.qos.logback.core.pattern;

public class SpacePadder {
    static final String[] SPACES = new String[]{" ", "  ", "    ", "        ", "                ", "                                "};

    public static final void leftPad(StringBuilder builder, String text, int number) {
        int number2;
        if (text != null) {
            number2 = text.length();
        } else {
            number2 = 0;
        }

        if (number2 < number) {
            spacePad(builder, number - number2);
        }

        if (text != null) {
            builder.append(text);
        }
    }

    public static final void rightPad(StringBuilder builder, String text, int number) {
        int number2;
        if (text != null) {
            number2 = text.length();
        } else {
            number2 = 0;
        }

        if (text != null) {
            builder.append(text);
        }

        if (number2 < number) {
            spacePad(builder, number - number2);
        }
    }

    public static final void spacePad(StringBuilder builder, int number) {
        while (number >= 32) {
            builder.append(SPACES[5]);
            number -= 32;
        }

        for (int index = 4; index >= 0; index--) {
            if ((1 << index & number) != 0) {
                builder.append(SPACES[index]);
            }
        }
    }
}
