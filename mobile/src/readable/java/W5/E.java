package W5;

import T5.l;
import X5.c;
import X5.c$a;
import com.airbnb.lottie.h;

/** RepeaterParser.java */
public class E {
    private E() {}

    public static final c$a a = c$a.a("nm", "c", "o", "tr", "hd");

    public static l a(c value, h value2) {
        String text = null;
        S5.b value3 = null;
        S5.b value4 = value3;
        Object value5 = value3;
        boolean flag = false;

        while (value.p()) {
            int number = value.R(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            if (number != 4) {
                                value.x();
                            } else {
                                flag = value.v();
                            }
                        } else {
                            value5 = W5.c.g(value, value2);
                        }
                    } else {
                        value4 = d.f(value, value2, false);
                    }
                } else {
                    value3 = d.f(value, value2, false);
                }
            } else {
                text = value.s();
            }
        }

        return new l(text, value3, value4, (S5.l)value5, flag);
    }
}
