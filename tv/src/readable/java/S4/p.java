package S4;

import O4.d;
import O4.f;
import P4.e;
import P4.g;
import T4.c;
import android.graphics.Path.FillType;
import com.airbnb.lottie.h;
import java.util.Collections;

/** GradientFillParser.java */
public class p {
    private p() {}

    public static final T4.c$a a = T4.c$a.a(new String[]{"nm", "g", "o", "t", "s", "e", "r", "hd"});
    public static final T4.c$a b = T4.c$a.a(new String[]{"p", "k"});

    public static e a(c value, h value2) {
        FillType fillType = FillType.WINDING;
        Object value3 = null;
        String text = null;
        g value4 = null;
        Object value5 = value4;
        boolean flag = false;
        Object value6 = value4;
        Object value7 = value4;
        d value8 = (d)value3;

        while (value.o()) {
            switch (value.S(a)) {
                case 0:
                    text = value.q();
                    break;
                case 1:
                    value.l();
                    int number = -1;

                    while (value.o()) {
                        int number2 = value.S(b);
                        if (number2 != 0) {
                            if (number2 != 1) {
                                value.T();
                                value.w();
                            } else {
                                value7 = S4.d.g(value, value2, number);
                            }
                        } else {
                            number = value.e0();
                        }
                    }

                    value.j();
                    break;
                case 2:
                    value8 = S4.d.h(value, value2);
                    break;
                case 3:
                    g value9;
                    if (value.e0() == 1) {
                        value9 = g.LINEAR;
                    } else {
                        value9 = g.RADIAL;
                    }

                    value4 = value9;
                    break;
                case 4:
                    value6 = S4.d.i(value, value2);
                    break;
                case 5:
                    value5 = S4.d.i(value, value2);
                    break;
                case 6:
                    FillType fillType2;
                    if (value.e0() == 1) {
                        fillType2 = FillType.WINDING;
                    } else {
                        fillType2 = FillType.EVEN_ODD;
                    }

                    fillType = fillType2;
                    break;
                case 7:
                    flag = value.u();
                    break;
                default:
                    value.T();
                    value.w();
            }
        }

        if (value8 == null) {
            value8 = new d(Collections.singletonList(new V4.a(100)));
        }

        return new e(text, value4, fillType, (O4.c)value7, value8, (f)value6, (f)value5, null, null, flag);
    }
}
