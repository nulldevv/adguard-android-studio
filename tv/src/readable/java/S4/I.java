package S4;

import O4.d;
import P4.o;
import T4.c;
import android.graphics.Path.FillType;
import com.airbnb.lottie.h;
import java.util.Collections;

/** ShapeFillParser.java */
public class I {
    private I() {}

    public static final T4.c$a a = T4.c$a.a(new String[]{"nm", "c", "o", "fillEnabled", "r", "hd"});

    public static o a(c value, h value2) {
        d value3 = null;
        String text = null;
        O4.a value4 = null;
        boolean flag = false;
        boolean flag2 = false;
        int number = 1;

        while (value.o()) {
            int number2 = value.S(a);
            if (number2 != 0) {
                if (number2 != 1) {
                    if (number2 != 2) {
                        if (number2 != 3) {
                            if (number2 != 4) {
                                if (number2 != 5) {
                                    value.T();
                                    value.w();
                                } else {
                                    flag2 = value.u();
                                }
                            } else {
                                number = value.e0();
                            }
                        } else {
                            flag = value.u();
                        }
                    } else {
                        value3 = S4.d.h(value, value2);
                    }
                } else {
                    value4 = S4.d.c(value, value2);
                }
            } else {
                text = value.q();
            }
        }

        d value5 = value3;
        if (value3 == null) {
            value5 = new d(Collections.singletonList(new V4.a(100)));
        }

        FillType fillType;
        if (number == 1) {
            fillType = FillType.WINDING;
        } else {
            fillType = FillType.EVEN_ODD;
        }

        return new o(text, flag, fillType, value4, value5, flag2);
    }
}
