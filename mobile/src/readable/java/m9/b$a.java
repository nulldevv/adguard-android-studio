package m9;

import java.util.Arrays;
import java.util.Collection;
import k9.c;
import l9.h;

/** CombiningEvaluator.java */
public final class b$a extends b {
    public b$a(Collection collection) {
        super(collection);
    }

    public b$a(d... value) {
        this(Arrays.asList(value));
    }

    public boolean a(h value, h value2) {
        for (int index = 0; index < super.b; index++) {
            if (!((d)super.a.get(index)).a(value, value2)) {
                return false;
            }
        }

        return true;
    }

    public String toString() {
        return c.j(super.a, " ");
    }
}
