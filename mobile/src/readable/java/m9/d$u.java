package m9;

import l9.g;
import l9.h;
import l9.m;
import l9.q;

/** Evaluator.java */
public final class d$u extends d {
    public boolean a(h value, h value2) {
        for (Object elementOfvar3 : value2.j()) {
            m value3 = (m) elementOfvar3;
            if (!(value3 instanceof l9.d) && !(value3 instanceof q) && !(value3 instanceof g)) {
                return false;
            }
        }

        return true;
    }

    public String toString() {
        return ":empty";
    }
}
