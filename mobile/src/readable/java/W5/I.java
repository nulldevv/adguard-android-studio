package W5;

import S5.d;
import T5.o;
import X5.c;
import android.graphics.Path.FillType;
import com.airbnb.lottie.h;
import java.util.Collections;

/** ShapeFillParser.java */
public class I {
    private I() {}

    public static final X5.c$a a = X5.c$a.a(new String[]{"nm", "c", "o", "fillEnabled", "r", "hd"});

    public static o a(c value, h value2) {
        d value3 = null;
        String text = null;
        S5.a value4 = null;
        boolean flag = false;
        boolean flag2 = false;
        int number = 1;

        while (value.p()) {
            int number2 = value.R(a);
            if (number2 != 0) {
                if (number2 != 1) {
                    if (number2 != 2) {
                        if (number2 != 3) {
                            if (number2 != 4) {
                                if (number2 != 5) {
                                    value.X();
                                    value.x();
                                } else {
                                    flag2 = value.v();
                                }
                            } else {
                                number = value.e0();
                            }
                        } else {
                            flag = value.v();
                        }
                    } else {
                        value3 = W5.d.h(value, value2);
                    }
                } else {
                    value4 = W5.d.c(value, value2);
                }
            } else {
                text = value.s();
            }
        }

        d value5 = value3;
        if (value3 == null) {
            value5 = new d(Collections.singletonList(new Z5.a(100)));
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
