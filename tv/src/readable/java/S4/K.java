package S4;

import P4.q;
import T4.c;
import T4.c$a;
import com.airbnb.lottie.h;

/** ShapePathParser.java */
public class K {
    private K() {}

    public static c$a a = c$a.a("nm", "ind", "ks", "hd");

    public static q a(c value, h value2) {
        String text = null;
        int number = 0;
        boolean flag = false;
        O4.h value3 = null;

        while (value.o()) {
            int number2 = value.S(a);
            if (number2 != 0) {
                if (number2 != 1) {
                    if (number2 != 2) {
                        if (number2 != 3) {
                            value.w();
                        } else {
                            flag = value.u();
                        }
                    } else {
                        value3 = d.k(value, value2);
                    }
                } else {
                    number = value.e0();
                }
            } else {
                text = value.q();
            }
        }

        return new q(text, number, value3, flag);
    }
}
