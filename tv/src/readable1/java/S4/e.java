package S4;

import P4.a;
import T4.c;
import T4.c$a;
import com.airbnb.lottie.h;

/** BlurEffectParser.java */
public class e {
    private e() {}

    public static final c$a a = c$a.a("ef");
    public static final c$a b = c$a.a("ty", "v");

    public static a a(c value, h value2) {
        value.l();
        a value3 = null;

        label26:
        while (true) {
            boolean flag = false;
            a value4 = value3;

            while (value.o()) {
                int number = value.S(b);
                if (number != 0) {
                    if (number != 1) {
                        value.T();
                        value.w();
                    } else if (flag) {
                        value4 = new a(d.e(value, value2));
                    } else {
                        value.w();
                    }
                } else {
                    value3 = value4;
                    if (value.e0() != 0) {
                        continue label26;
                    }

                    flag = true;
                }
            }

            value.j();
            return value4;
        }
    }

    public static a b(c value, h value2) {
        a value3 = null;

        while (value.o()) {
            if (value.S(a) != 0) {
                value.T();
                value.w();
            } else {
                value.i();

                while (value.o()) {
                    a value4 = a(value, value2);
                    if (value4 != null) {
                        value3 = value4;
                    }
                }

                value.m();
            }
        }

        return value3;
    }
}
