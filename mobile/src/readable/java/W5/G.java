package W5;

import X5.c;
import Z5.d;

/** ScaleXYParser.java */
public class G implements N {
    public static final G a = new G();

    public Object a(c value, float amount) {
        return this.b(value, amount);
    }

    public d b(c value, float amount) {
        boolean flag = value.K() == X5.c$b.BEGIN_ARRAY;

        if (flag) {
            value.i();
        }

        float amount2 = (float)value.O();
        float amount3 = (float)value.O();

        while (value.p()) {
            value.x();
        }

        if (flag) {
            value.n();
        }

        return new d(amount2 / 100.0F * amount, amount3 / 100.0F * amount);
    }
}
