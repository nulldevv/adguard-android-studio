package m9;

import l9.h;

/** StructuralEvaluator.java */
public class j$f extends j {
    public j$f(d value) {
        super.a = value;
    }

    public boolean a(h value, h value2) {
        if (value == value2) {
            return false;
        } else {
            for (h value3 = value2.B0(); value3 != null; value3 = value3.B0()) {
                if (super.a.a(value, value3)) {
                    return true;
                }
            }

            return false;
        }
    }

    public String toString() {
        return String.format(":prev*%s", super.a);
    }
}
