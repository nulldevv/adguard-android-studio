package W5;

import S5.b;
import T5.j;
import X5.c;
import com.airbnb.lottie.h;

/** PolystarShapeParser.java */
public class C {
    private C() {}

    public static final X5.c$a a = X5.c$a.a(new String[]{"nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d"});

    public static j a(c value, h value2, int number) {
        boolean flag = number == 3;

        boolean flag2 = false;
        String text = null;
        T5.j$a value3 = null;
        Object value4 = value3;
        Object value5 = value3;
        Object value6 = value3;
        Object value7 = value3;
        Object value8 = value3;
        Object value9 = value3;
        Object value10 = value3;

        while (value.p()) {
            switch (value.R(a)) {
                case 0:
                    text = value.s();
                    break;
                case 1:
                    value3 = T5.j$a.forValue(value.e0());
                    break;
                case 2:
                    value4 = d.f(value, value2, false);
                    break;
                case 3:
                    value5 = W5.a.b(value, value2);
                    break;
                case 4:
                    value6 = d.f(value, value2, false);
                    break;
                case 5:
                    value8 = d.e(value, value2);
                    break;
                case 6:
                    value10 = d.f(value, value2, false);
                    break;
                case 7:
                    value7 = d.e(value, value2);
                    break;
                case 8:
                    value9 = d.f(value, value2, false);
                    break;
                case 9:
                    flag2 = value.v();
                    break;
                case 10:
                    flag = value.e0() == 3;
                    break;
                default:
                    value.X();
                    value.x();
            }
        }

        return new j(text, value3, (b)value4, (S5.m)value5, (b)value6, (b)value7, (b)value8, (b)value9, (b)value10, flag2, flag);
    }
}
