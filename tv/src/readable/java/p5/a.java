package p5;

import java.nio.charset.Charset;
import java.util.Map;
import o5.g;
import q5.c;
import r5.b;

/** AztecWriter.java */
public final class a implements g {
    public static b b(String text, o5.a value, int number, int number2, Charset charset, int number3, int number4) {
        if (value == o5.a.AZTEC) {
            return c(c.d(text, number3, number4, charset), number, number2);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Can only encode AZTEC, but got ");
            builder.append(value);
            throw new IllegalArgumentException(builder.toString());
        }
    }

    public static b c(q5.a value, int number, int number2) {
        b value2 = value.a();
        if (value2 == null) {
            throw new IllegalStateException();
        } else {
            int number3 = value2.f();
            int number4 = value2.e();
            number = Math.max(number, number3);
            int number5 = Math.max(number2, number4);
            int number6 = Math.min(number / number3, number5 / number4);
            int number7 = (number - number3 * number6) / 2;
            number2 = (number5 - number4 * number6) / 2;
            b value3 = new b(number, number5);

            for (int index = 0; index < number4; number2 += number6) {
                int number8 = 0;

                for (int index2 = number7; number8 < number3; index2 += number6) {
                    if (value2.d(number8, index)) {
                        value3.h(index2, number2, number6, number6);
                    }

                    number8++;
                }

                index++;
            }

            return value3;
        }
    }

    public b a(String text, o5.a value, int number, int number2, Map map) {
        Charset charset = null;
        Charset charset2 = null;
        int number3 = 33;
        byte octet = 0;
        int number4 = number3;
        int number5 = octet;
        if (map != null) {
            o5.c value2 = o5.c.CHARACTER_SET;
            if (map.containsKey(value2)) {
                charset2 = Charset.forName(map.get(value2).toString());
            }

            o5.c value3 = o5.c.ERROR_CORRECTION;
            if (map.containsKey(value3)) {
                number3 = Integer.parseInt(map.get(value3).toString());
            }

            o5.c value4 = o5.c.AZTEC_LAYERS;
            charset = charset2;
            number4 = number3;
            number5 = octet;
            if (map.containsKey(value4)) {
                number5 = Integer.parseInt(map.get(value4).toString());
                number4 = number3;
                charset = charset2;
            }
        }

        return b(text, value, number, number2, charset, number4, number5);
    }
}
