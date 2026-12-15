package S4;

import O4.a;
import O4.k;
import T4.c;
import T4.c$a;
import com.airbnb.lottie.h;

/** AnimatableTextPropertiesParser.java */
public class b {
    private b() {}

    public static final c$a a = c$a.a("a");
    public static final c$a b = c$a.a("fc", "sc", "sw", "t");

    public static k a(c value, h value2) {
        value.l();
        k value3 = null;

        while (value.o()) {
            if (value.S(a) != 0) {
                value.T();
                value.w();
            } else {
                value3 = b(value, value2);
            }
        }

        value.j();
        return value3 == null ? new k(null, null, null, null) : value3;
    }

    public static k b(c value, h value2) {
        value.l();
        a value3 = null;
        a value4 = null;
        O4.b value5 = null;
        O4.b value6 = value5;

        while (value.o()) {
            int number = value.S(b);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            value.T();
                            value.w();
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

        value.j();
        return new k(value3, value4, value5, value6);
    }
}
