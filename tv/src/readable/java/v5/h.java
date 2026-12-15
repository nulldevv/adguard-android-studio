package v5;

import java.util.Collection;
import java.util.Collections;
import o5.a;

/** Code93Writer.java */
public class h extends o {
    public static int i(boolean[] values, int number, int number2) {
        for (int index = 0; index < 9; index++) {
            boolean flag = true;
            if ((1 << 8 - index & number2) == 0) {
                flag = false;
            }

            values[number + index] = flag;
        }

        return 9;
    }

    public static int j(String text, int number) {
        int number2 = text.length() - 1;
        int number3 = 0;

        for (int index = 1; number2 >= 0; number2--) {
            number3 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(text.charAt(number2)) * index;
            int number4 = index + 1;
            index = number4;
            if (number4 > number) {
                index = 1;
            }
        }

        return number3 % 47;
    }

    public static String k(String text) {
        int number = text.length();
        StringBuilder builder = new StringBuilder(number * 2);

        for (int index = 0; index < number; index++) {
            char character = text.charAt(index);
            if (character == 0) {
                builder.append("bU");
            } else if (character <= 26) {
                builder.append('a');
                builder.append((char)(character + '@'));
            } else if (character <= 31) {
                builder.append('b');
                builder.append((char)(character + '&'));
            } else if (character == ' ' || character == '$' || character == '%' || character == '+') {
                builder.append(character);
            } else if (character <= ',') {
                builder.append('c');
                builder.append((char)(character + ' '));
            } else if (character <= '9') {
                builder.append(character);
            } else if (character == ':') {
                builder.append("cZ");
            } else if (character <= '?') {
                builder.append('b');
                builder.append((char)(character + 11));
            } else if (character == '@') {
                builder.append("bV");
            } else if (character <= 'Z') {
                builder.append(character);
            } else if (character <= '_') {
                builder.append('b');
                builder.append((char)(character - 16));
            } else if (character == '`') {
                builder.append("bW");
            } else if (character <= 'z') {
                builder.append('d');
                builder.append((char)(character - ' '));
            } else {
                if (character > 127) {
                    StringBuilder builder2 = new StringBuilder();
                    builder2.append("Requested content contains a non-encodable character: '");
                    builder2.append(character);
                    builder2.append("'");
                    throw new IllegalArgumentException(builder2.toString());
                }

                builder.append('b');
                builder.append((char)(character - '+'));
            }
        }

        return builder.toString();
    }

    public boolean[] d(String text) {
        String text2 = k(text);
        int number = text2.length();
        if (number > 80) {
            StringBuilder builder = new StringBuilder();
            builder.append("Requested contents should be less than 80 digits long after converting to extended encoding, but got ");
            builder.append(number);
            throw new IllegalArgumentException(builder.toString());
        } else {
            boolean[] values = new boolean[(text2.length() + 4) * 9 + 1];
            int number2 = g.e;
            int number3 = 0;

            for (number2 = i(values, 0, number2); number3 < number; number3++) {
                int number4 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(text2.charAt(number3));
                number2 += i(values, number2, g.d[number4]);
            }

            number3 = j(text2, 20);
            int[] indices = g.d;
            number2 += i(values, number2, indices[number3]);
            StringBuilder builder2 = new StringBuilder();
            builder2.append(text2);
            builder2.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(number3));
            number2 += i(values, number2, indices[j(builder2.toString(), 15)]);
            values[number2 + i(values, number2, g.e)] = true;
            return values;
        }
    }

    public Collection g() {
        return Collections.singleton(o5.a.CODE_93);
    }
}
