package W5;

import T5.q;
import X5.c;
import X5.c$a;
import com.airbnb.lottie.h;

/** ShapePathParser.java */
public class K {
    private K() {}

    public static c$a a = c$a.a("nm", "ind", "ks", "hd");

    public static q a(c value, h value2) {
        String text = null;
        int number = 0;
        boolean flag = false;
        S5.h value3 = null;

        while (value.p()) {
            int number2 = value.R(a);
            if (number2 != 0) {
                if (number2 != 1) {
                    if (number2 != 2) {
                        if (number2 != 3) {
                            value.x();
                        } else {
                            flag = value.v();
                        }
                    } else {
                        value3 = d.k(value, value2);
                    }
                } else {
                    number = value.e0();
                }
            } else {
                text = value.s();
            }
        }

        return new q(text, number, value3, flag);
    }
}
