package S4;

import N4.c;
import T4.c$a;

/** FontParser.java */
public class n {
    private n() {}

    public static final c$a a = c$a.a("fFamily", "fName", "fStyle", "ascent");

    public static c a(T4.c value) {
        value.l();
        String text = null;
        String text2 = null;
        float amount = 0.0F;
        String text3 = null;

        while (value.o()) {
            int number = value.S(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            value.T();
                            value.w();
                        } else {
                            amount = (float)value.O();
                        }
                    } else {
                        text2 = value.q();
                    }
                } else {
                    text3 = value.q();
                }
            } else {
                text = value.q();
            }
        }

        value.j();
        return new c(text, text3, text2, amount);
    }
}
