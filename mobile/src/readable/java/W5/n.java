package W5;

import R5.c;
import X5.c$a;

/** FontParser.java */
public class n {
    private n() {}

    public static final c$a a = c$a.a("fFamily", "fName", "fStyle", "ascent");

    public static c a(X5.c value) {
        value.m();
        String text = null;
        String text2 = null;
        float amount = 0.0F;
        String text3 = null;

        while (value.p()) {
            int number = value.R(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        if (number != 3) {
                            value.X();
                            value.x();
                        } else {
                            amount = (float)value.O();
                        }
                    } else {
                        text2 = value.s();
                    }
                } else {
                    text3 = value.s();
                }
            } else {
                text = value.s();
            }
        }

        value.k();
        return new c(text, text3, text2, amount);
    }
}
