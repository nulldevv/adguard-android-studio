package S4;

import T4.c;
import T4.c$b;
import android.graphics.PointF;

/** PointFParser.java */
public class B implements N {
    public static final B a = new B();

    public Object a(c value, float amount) {
        return this.b(value, amount);
    }

    public PointF b(c value, float amount) {
        c$b value2 = value.J();
        if (value2 == c$b.BEGIN_ARRAY) {
            return s.e(value, amount);
        } else if (value2 == c$b.BEGIN_OBJECT) {
            return s.e(value, amount);
        } else if (value2 != c$b.NUMBER) {
            StringBuilder builder = new StringBuilder();
            builder.append("Cannot convert json to point. Next token is ");
            builder.append(value2);
            throw new IllegalArgumentException(builder.toString());
        } else {
            PointF pointF = new PointF((float)value.O() * amount, (float)value.O() * amount);

            while (value.o()) {
                value.w();
            }

            return pointF;
        }
    }
}
