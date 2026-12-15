package S4;

import T4.c;
import T4.c$b;
import android.graphics.Color;

/** ColorParser.java */
public class g implements N {
    public static final g a = new g();

    public Object a(c value, float amount) {
        return this.b(value, amount);
    }

    public Integer b(c value, float amount) {
        boolean flag = value.J() == c$b.BEGIN_ARRAY;

        if (flag) {
            value.i();
        }

        double amount2 = value.O();
        double amount3 = value.O();
        double amount4 = value.O();
        double amount5;
        if (value.J() == c$b.NUMBER) {
            amount5 = value.O();
        } else {
            amount5 = 1.0;
        }

        if (flag) {
            value.m();
        }

        double amount6 = amount2;
        double amount7 = amount3;
        double amount8 = amount4;
        double amount9 = amount5;
        if (amount2 <= 1.0) {
            amount6 = amount2;
            amount7 = amount3;
            amount8 = amount4;
            amount9 = amount5;
            if (amount3 <= 1.0) {
                amount6 = amount2;
                amount7 = amount3;
                amount8 = amount4;
                amount9 = amount5;
                if (amount4 <= 1.0) {
                    amount2 *= 255.0;
                    amount3 *= 255.0;
                    amount4 *= 255.0;
                    amount6 = amount2;
                    amount7 = amount3;
                    amount8 = amount4;
                    amount9 = amount5;
                    if (amount5 <= 1.0) {
                        amount9 = amount5 * 255.0;
                        amount8 = amount4;
                        amount7 = amount3;
                        amount6 = amount2;
                    }
                }
            }
        }

        return Color.argb((int)amount9, (int)amount6, (int)amount7, (int)amount8);
    }
}
