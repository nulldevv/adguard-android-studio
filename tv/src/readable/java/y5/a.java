package y5;

import java.util.Map;
import o5.c;
import o5.g;
import r5.b;

/** QRCodeWriter.java */
public final class a implements g {
    public static b b(A5.g value, int number, int number2, int number3) {
        A5.b value2 = value.a();
        if (value2 == null) {
            throw new IllegalStateException();
        } else {
            int number4 = value2.e();
            int number5 = value2.d();
            number3 *= 2;
            int number6 = number4 + number3;
            int number7 = number3 + number5;
            number3 = Math.max(number, number6);
            number2 = Math.max(number2, number7);
            int number8 = Math.min(number3 / number6, number2 / number7);
            number7 = (number3 - number4 * number8) / 2;
            number = (number2 - number5 * number8) / 2;
            b value3 = new b(number3, number2);

            for (int index = 0; index < number5; number += number8) {
                number6 = 0;

                for (int index2 = number7; number6 < number4; index2 += number8) {
                    if (value2.b(number6, index) == 1) {
                        value3.h(index2, number, number8, number8);
                    }

                    number6++;
                }

                index++;
            }

            return value3;
        }
    }

    public b a(String text, o5.a value, int number, int number2, Map map) {
        if (!text.isEmpty()) {
            if (value == o5.a.QR_CODE) {
                if (number >= 0 && number2 >= 0) {
                    z5.a value2 = z5.a.L;
                    byte octet = 4;
                    int number3 = octet;
                    z5.a value3 = value2;
                    if (map != null) {
                        c value4 = c.ERROR_CORRECTION;
                        if (map.containsKey(value4)) {
                            value2 = z5.a.valueOf(map.get(value4).toString());
                        }

                        c value5 = c.MARGIN;
                        number3 = octet;
                        value3 = value2;
                        if (map.containsKey(value5)) {
                            number3 = Integer.parseInt(map.get(value5).toString());
                            value3 = value2;
                        }
                    }

                    return b(A5.c.n(text, value3, map), number, number2, number3);
                } else {
                    StringBuilder builder = new StringBuilder();
                    builder.append("Requested dimensions are too small: ");
                    builder.append(number);
                    builder.append('x');
                    builder.append(number2);
                    throw new IllegalArgumentException(builder.toString());
                }
            } else {
                StringBuilder builder2 = new StringBuilder();
                builder2.append("Can only encode QR_CODE, but got ");
                builder2.append(value);
                throw new IllegalArgumentException(builder2.toString());
            }
        } else {
            throw new IllegalArgumentException("Found empty contents");
        }
    }
}
