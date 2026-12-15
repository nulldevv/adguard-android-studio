package S4;

import P4.l;
import T4.c;
import T4.c$a;
import com.airbnb.lottie.h;

/** RepeaterParser.java */
public class E {
    private E() {}

    public static final c$a a = c$a.a("nm", "c", "o", "tr", "hd");

    public static l a(c value, h value2) {
        String text = null;
        O4.b value3 = null;
        O4.b value4 = value3;
        Object value5 = value3;
        boolean flag = false;

        while (value.o()) {
            int number = value.S(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            if (number != 4) {
                                value.w();
                            } else {
                                flag = value.u();
                            }
                        } else {
                            value5 = S4.c.g(value, value2);
                        }
                    } else {
                        value4 = d.f(value, value2, false);
                    }
                } else {
                    value3 = d.f(value, value2, false);
                }
            } else {
                text = value.q();
            }
        }

        return new l(text, value3, value4, (O4.l)value5, flag);
    }
}
