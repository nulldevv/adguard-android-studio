package v5;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import o5.a;
import o5.c;
import o5.g;
import r5.b;

/** OneDimensionalCodeWriter.java */
public abstract class o implements g {
    public static final Pattern a = Pattern.compile("[0-9]+");

    public static int b(boolean[] values, int number, int[] indices, boolean flag) {
        int number2 = indices.length;
        int number3 = 0;
        byte octet = 0;
        int number4 = number;

        for (number = octet; number3 < number2; number3++) {
            int number5 = indices[number3];

            for (int index = 0; index < number5; number4++) {
                values[number4] = flag;
                index++;
            }

            number += number5;
            flag ^= true;
        }

        return number;
    }

    public static void c(String text) {
        if (!a.matcher(text).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    public static b h(boolean[] values, int number, int number2, int number3) {
        int number4 = values.length;
        int number5 = number3 + number4;
        number = Math.max(number, number5);
        number3 = Math.max(1, number2);
        number5 = number / number5;
        number2 = (number - number4 * number5) / 2;
        b value = new b(number, number3);

        for (int index = 0; index < number4; number2 += number5) {
            if (values[index]) {
                value.h(number2, 0, number5, number3);
            }

            index++;
        }

        return value;
    }

    public b a(String text, a value, int number, int number2, Map map) {
        if (!text.isEmpty()) {
            if (number >= 0 && number2 >= 0) {
                Collection collection = this.g();
                if (collection != null && !collection.contains(value)) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("Can only encode ");
                    builder.append(collection);
                    builder.append(", but got ");
                    builder.append(value);
                    throw new IllegalArgumentException(builder.toString());
                } else {
                    int number3 = this.f();
                    int number4 = number3;
                    if (map != null) {
                        c value2 = c.MARGIN;
                        number4 = number3;
                        if (map.containsKey(value2)) {
                            number4 = Integer.parseInt(map.get(value2).toString());
                        }
                    }

                    return h(this.e(text, map), number, number2, number4);
                }
            } else {
                StringBuilder builder2 = new StringBuilder();
                builder2.append("Negative size is not allowed. Input: ");
                builder2.append(number);
                builder2.append('x');
                builder2.append(number2);
                throw new IllegalArgumentException(builder2.toString());
            }
        } else {
            throw new IllegalArgumentException("Found empty contents");
        }
    }

    public abstract boolean[] d(String text);

    public boolean[] e(String text, Map map) {
        return this.d(text);
    }

    public int f() {
        return 10;
    }

    public Collection g() {
        return null;
    }
}
