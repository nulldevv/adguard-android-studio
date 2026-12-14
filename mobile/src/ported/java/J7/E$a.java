package J7;

/** Modality.kt */
public final class E$a {
    public E$a() {}

    public E$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final J7.E a(boolean flag, boolean flag2, boolean flag3) {
        if (!flag) {
            if (!flag2) {
                if (!flag3) {
                    return J7.E.FINAL;
                }
                J7.E item = J7.E.OPEN;
                return item;
            }
            J7.E item2 = J7.E.ABSTRACT;
            return item2;
        }
        J7.E item3 = J7.E.SEALED;
        return item3;
    }
}
