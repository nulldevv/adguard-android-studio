package W5;

import T5.i;
import T5.i$a;
import X5.c;
import X5.c$a;

/** MergePathsParser.java */
public class y {
    private y() {}

    public static final c$a a = c$a.a("nm", "mm", "hd");

    public static i a(c value) {
        String text = null;
        boolean flag = false;
        i$a value2 = null;

        while (value.p()) {
            int number = value.R(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        value.X();
                        value.x();
                    } else {
                        flag = value.v();
                    }
                } else {
                    value2 = i$a.forId(value.e0());
                }
            } else {
                text = value.s();
            }
        }

        return new i(text, value2, flag);
    }
}
