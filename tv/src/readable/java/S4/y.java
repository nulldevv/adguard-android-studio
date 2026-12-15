package S4;

import P4.i;
import P4.i$a;
import T4.c;
import T4.c$a;

/** MergePathsParser.java */
public class y {
    private y() {}

    public static final c$a a = c$a.a("nm", "mm", "hd");

    public static i a(c value) {
        String text = null;
        boolean flag = false;
        i$a value2 = null;

        while (value.o()) {
            int number = value.S(a);
            if (number != 0) {
                if (number != 1) {
                    if (number != 2) {
                        value.T();
                        value.w();
                    } else {
                        flag = value.u();
                    }
                } else {
                    value2 = i$a.forId(value.e0());
                }
            } else {
                text = value.q();
            }
        }

        return new i(text, value2, flag);
    }
}
