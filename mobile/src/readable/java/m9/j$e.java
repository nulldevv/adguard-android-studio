package m9;

import l9.h;

/** StructuralEvaluator.java */
public class j$e extends j {
    public j$e(d value) {
        super.a = value;
    }

    public boolean a(h value, h value2) {
        if (value == value2) {
            return false;
        } else {
            for (h value3 = value2.y0(); !super.a.a(value, value3); value3 = value3.y0()) {
                if (value3 == value) {
                    return false;
                }
            }

            return true;
        }
    }

    public String toString() {
        return String.format(":parent%s", super.a);
    }
}
