package W5;

import S5.m;
import X5.c;
import X5.c$a;
import com.airbnb.lottie.h;

/** CircleShapeParser.java */
public class f {
    private f() {}

    public static final c$a a = c$a.a("nm", "p", "s", "hd", "d");

    public static T5.b a(c value, h value2, int number) {
        boolean flag = number == 3;

        boolean flag2 = false;
        String text = null;
        m value3 = null;
        Object value4 = value3;

        while (value.p()) {
            number = value.R(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            if (number != 4) {
                                value.X();
                                value.x();
                            } else if (value.e0() == 3) {
                                flag = true;
                            } else {
                                flag = false;
                            }
                        } else {
                            flag2 = value.v();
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

        return new T5.b(text, value3, (S5.f)value4, flag, flag2);
    }
}
