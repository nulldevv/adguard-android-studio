package W5;

import S5.a;
import S5.k;
import X5.c;
import X5.c$a;
import com.airbnb.lottie.h;

/** AnimatableTextPropertiesParser.java */
public class b {
    private b() {}

    public static final c$a a = c$a.a("a");
    public static final c$a b = c$a.a("fc", "sc", "sw", "t");

    public static k a(c value, h value2) {
        value.m();
        k value3 = null;

        while (value.p()) {
            if (value.R(a) != 0) {
                value.X();
                value.x();
            } else {
                value3 = b(value, value2);
            }
        }

        value.k();
        return value3 == null ? new k(null, null, null, null) : value3;
    }

    public static k b(c value, h value2) {
        value.m();
        a value3 = null;
        a value4 = null;
        S5.b value5 = null;
        S5.b value6 = value5;

        while (value.p()) {
            int number = value.R(b);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            value.X();
                            value.x();
                        } else {
                            value6 = d.e(value, value2);
                        }
                    } else {
                        value5 = d.e(value, value2);
                    }
                } else {
                    value4 = d.c(value, value2);
                }
            } else {
                value3 = d.c(value, value2);
            }
        }

        value.k();
        return new k(value3, value4, value5, value6);
    }
}
