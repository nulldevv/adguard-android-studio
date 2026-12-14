package L6;

/** KDeclarationContainerImpl.kt */
public final class n$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final L6.n$f e;

    static {
        L6.n$f item = new L6.n$f();
        e = item;
    }

    public n$f() {
        super(2);
    }

    public final Integer a(R6.u item, R6.u item2) {
        Integer integer = R6.t.d(item, item2);
        if (integer != null) {
            int value = integer.intValue();
            return Integer.valueOf(value);
        }
        return Integer.valueOf(0);
    }

    public Object invoke(Object object, Object object2) {
        R6.u item = (R6.u) object;
        R6.u item2 = (R6.u) object2;
        Integer integer = this.a(item, item2);
        return integer;
    }
}
