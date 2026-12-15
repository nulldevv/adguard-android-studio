package S4;

import T4.c;
import T4.c$b;
import V4.d;

/** ScaleXYParser.java */
public class G implements N {
    public static final G a = new G();

    public Object a(c value, float amount) {
        return this.b(value, amount);
    }

    public d b(c value, float amount) {
        boolean flag = value.J() == c$b.BEGIN_ARRAY;

        if (flag) {
            value.i();
        }

        float amount2 = (float)value.O();
        float amount3 = (float)value.O();

        while (value.o()) {
            value.w();
        }

        if (flag) {
            value.m();
        }

        return new d(amount2 / 100.0F * amount, amount3 / 100.0F * amount);
    }
}
