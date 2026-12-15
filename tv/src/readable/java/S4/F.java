package S4;

import T4.c;
import T4.c$a;
import com.airbnb.lottie.h;

/** RoundedCornersParser.java */
public class F {
    private F() {}

    public static final c$a a = c$a.a("nm", "r", "hd");

    public static P4.m a(c value, h value2) {
        Object value3 = null;
        boolean flag = false;
        String text = null;
        O4.b value4 = null;

        while (value.o()) {
            int number = value.S(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        value.w();
                    } else {
                        flag = value.u();
                    }
                } else {
                    value4 = d.f(value, value2, true);
                }
            } else {
                text = value.q();
            }
        }

        P4.m value5;
        if (flag) {
            value5 = (P4.m)value3;
        } else {
            value5 = new P4.m(text, value4);
        }

        return value5;
    }
}
