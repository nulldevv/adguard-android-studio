package W5;

import S5.m;
import T5.k;
import X5.c;
import X5.c$a;
import com.airbnb.lottie.h;

/** RectangleShapeParser.java */
public class D {
    private D() {}

    public static final c$a a = c$a.a("nm", "p", "s", "r", "hd");

    public static k a(c value, h value2) {
        String text = null;
        m value3 = null;
        Object value4 = value3;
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
                            value5 = d.e(value, value2);
                        }
                    } else {
                        value4 = d.i(value, value2);
                    }
                } else {
                    value3 = W5.a.b(value, value2);
                }
            } else {
                text = value.s();
            }
        }

        return new k(text, value3, (m)value4, (S5.b)value5, flag);
    }
}
