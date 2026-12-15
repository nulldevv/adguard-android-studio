package S4;

import P4.s;
import T4.c;
import T4.c$a;
import com.airbnb.lottie.h;

/** ShapeTrimPathParser.java */
public class M {
    private M() {}

    public static final c$a a = c$a.a("s", "e", "o", "nm", "m", "hd");

    public static s a(c value, h value2) {
        String text = null;
        P4.s$a value3 = null;
        Object value4 = value3;
        Object value5 = value3;
        Object value6 = value3;
        boolean flag = false;

        while (value.o()) {
            int number = value.S(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            if (number != 4) {
                                if (number != 5) {
                                    value.w();
                                } else {
                                    flag = value.u();
                                }
                            } else {
                                value3 = P4.s$a.forId(value.e0());
                            }
                        } else {
                            text = value.q();
                        }
                    } else {
                        value6 = d.f(value, value2, false);
                    }
                } else {
                    value5 = d.f(value, value2, false);
                }
            } else {
                value4 = d.f(value, value2, false);
            }
        }

        return new s(text, value3, (O4.b)value4, (O4.b)value5, (O4.b)value6, flag);
    }
}
