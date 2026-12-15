package W5;

import T5.a;
import X5.c;
import X5.c$a;
import com.airbnb.lottie.h;

/** BlurEffectParser.java */
public class e {
    private e() {}

    public static final c$a a = c$a.a("ef");
    public static final c$a b = c$a.a("ty", "v");

    public static a a(c value, h value2) {
        value.m();
        a value3 = null;

        label26:
        while (true) {
            boolean flag = false;
            a value4 = value3;

            while (value.p()) {
                int number = value.R(b);
                if (number != 0) {
                    if (number != 1) {
                        value.X();
                        value.x();
                    } else if (flag) {
                        value4 = new a(d.e(value, value2));
                    } else {
                        value.x();
                    }
                } else {
                    value3 = value4;
                    if (value.e0() != 0) {
                        continue label26;
                    }

                    flag = true;
                }
            }

            value.k();
            return value4;
        }
    }

    public static a b(c value, h value2) {
        a value3 = null;

        while (value.p()) {
            if (value.R(a) != 0) {
                value.X();
                value.x();
            } else {
                value.i();

                while (value.p()) {
                    a value4 = a(value, value2);
                    if (value4 != null) {
                        value3 = value4;
                    }
                }

                value.n();
            }
        }

        return value3;
    }
}
