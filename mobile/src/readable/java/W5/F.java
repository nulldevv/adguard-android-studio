package W5;

import T5.m;
import X5.c;
import X5.c$a;
import com.airbnb.lottie.h;

/** RoundedCornersParser.java */
public class F {
    private F() {}

    public static final c$a a = c$a.a("nm", "r", "hd");

    public static m a(c value, h value2) {
        Object value3 = null;
        boolean flag = false;
        String text = null;
        S5.b value4 = null;

        while (value.p()) {
            int number = value.R(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        value.x();
                    } else {
                        flag = value.v();
                    }
                } else {
                    value4 = d.f(value, value2, true);
                }
            } else {
                text = value.s();
            }
        }

        m value5;
        if (flag) {
            value5 = (m)value3;
        } else {
            value5 = new m(text, value4);
        }

        return value5;
    }
}
