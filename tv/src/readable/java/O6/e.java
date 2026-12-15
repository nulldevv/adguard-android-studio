package O6;

import H7.f;
import O6.e$b;
import m6.g;

/** DefaultBuiltIns.kt */
public final class e extends h {
    public static final e$b h = new e$b(null);
    public static final g i = m6.h.a(O6.e$a.e);

    public e() {
        this(false, 1, null);
    }

    public e(boolean flag) {
        super(new f("DefaultBuiltIns"));
        if (flag) {
            this.f(false);
        }
    }

    public e(boolean flag, int number, kotlin.jvm.internal.h value) {
        this(((number & 1) != 0 ? true : flag));
    }

    public static final g F0() {
        return i;
    }
}
