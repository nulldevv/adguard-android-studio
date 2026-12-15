package v5;

import java.util.Collection;
import java.util.Collections;
import o5.a;

/** Code39Writer.java */
public final class f extends o {
    public static void i(int number, int[] indices) {
        for (int index = 0; index < 9; index++) {
            byte octet = 1;
            if ((1 << 8 - index & number) != 0) {
                octet = 2;
            }

            indices[index] = octet;
        }
    }

    public static String j(String text) {
        int number = text.length();
        StringBuilder builder = new StringBuilder();

        for (int index = 0; index < number; index++) {
            char character = text.charAt(index);
            if (character != 0) {
                if (character != ' ') {
                    if (character == '@') {
                        builder.append("%V");
                        continue;
                    }

                    if (character == '`') {
                        builder.append("%W");
                        continue;
                    }

                    if (character != '-' && character != '.') {
                        if (character <= 26) {
                            builder.append('$');
                            builder.append((char)(character + '@'));
                        } else if (character < ' ') {
                            builder.append('%');
                            builder.append((char)(character + '&'));
                        } else if (character <= ',' || character == '/' || character == ':') {
                            builder.append('/');
                            builder.append((char)(character + ' '));
                        } else if (character <= '9') {
                            builder.append(character);
                        } else if (character <= '?') {
                            builder.append('%');
                            builder.append((char)(character + 11));
                        } else if (character <= 'Z') {
                            builder.append(character);
                        } else if (character <= '_') {
                            builder.append('%');
                            builder.append((char)(character - 16));
                        } else if (character <= 'z') {
                            builder.append('+');
                            builder.append((char)(character - ' '));
                        } else {
                            if (character > 127) {
                                builder = new StringBuilder();
                                builder.append("Requested content contains a non-encodable character: '");
                                builder.append(text.charAt(index));
                                builder.append("'");
                                throw new IllegalArgumentException(builder.toString());
                            }

                            builder.append('%');
                            builder.append((char)(character - '+'));
                        }
                        continue;
                    }
                }

                builder.append(character);
            } else {
                builder.append("%U");
            }
        }

        return builder.toString();
    }

    public boolean[] d(String text) {
        int number = text.length();
        if (number > 80) {
            StringBuilder builder = new StringBuilder();
            builder.append("Requested contents should be less than 80 digits long, but got ");
            builder.append(number);
            throw new IllegalArgumentException(builder.toString());
        } else {
            int number2 = 0;

            int number3;
            String text2;
            while (true) {
                number3 = number;
                text2 = text;
                if (number2 >= number) {
                    break;
                }

                if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(text.charAt(number2)) < 0) {
                    text2 = j(text);
                    number3 = text2.length();
                    if (number3 > 80) {
                        StringBuilder builder2 = new StringBuilder();
                        builder2.append("Requested contents should be less than 80 digits long, but got ");
                        builder2.append(number3);
                        builder2.append(" (extended full ASCII mode)");
                        throw new IllegalArgumentException(builder2.toString());
                    }
                    break;
                }

                number2++;
            }

            int[] indices = new int[9];
            boolean[] values = new boolean[number3 * 13 + 25];
            i(148, indices);
            number2 = o.b(values, 0, indices, true);
            int[] indices2 = new int[]{1};
            number = number2 + o.b(values, number2, indices2, false);

            for (int index = 0; index < number3; index++) {
                int number4 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(text2.charAt(index));
                i(e.e[number4], indices);
                number += o.b(values, number, indices, true);
                number += o.b(values, number, indices2, false);
            }

            i(148, indices);
            o.b(values, number, indices, true);
            return values;
        }
    }

    public Collection g() {
        return Collections.singleton(o5.a.CODE_39);
    }
}
