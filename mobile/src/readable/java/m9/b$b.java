package m9;

import java.util.Arrays;
import java.util.Collection;
import k9.c;
import l9.h;

/** CombiningEvaluator.java */
public final class b$b extends b {
    public b$b() {
    }

    public b$b(Collection collection) {
        if (super.b > 1) {
            super.a.add(new b$a(collection));
        } else {
            super.a.addAll(collection);
        }

        this.d();
    }

    public b$b(d... value) {
        this(Arrays.asList(value));
    }

    public boolean a(h value, h value2) {
        for (int index = 0; index < super.b; index++) {
            if (((d)super.a.get(index)).a(value, value2)) {
                return true;
            }
        }

        return false;
    }

    public void e(d value) {
        super.a.add(value);
        this.d();
    }

    public String toString() {
        return c.j(super.a, ", ");
    }
}
