package R6;

/** Modality.kt */
public final class E$a {
    public E$a() {}

    public E$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final R6.E a(boolean flag, boolean flag2, boolean flag3) {
        if (!flag) {
            if (!flag2) {
                if (!flag3) {
                    return R6.E.FINAL;
                }
                R6.E item = R6.E.OPEN;
                return item;
            }
            R6.E item2 = R6.E.ABSTRACT;
            return item2;
        }
        R6.E item3 = R6.E.SEALED;
        return item3;
    }
}
