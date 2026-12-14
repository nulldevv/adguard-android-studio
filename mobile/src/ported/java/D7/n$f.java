package D7;

/** KDeclarationContainerImpl.kt */
public final class n$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final D7.n$f e;

    static {
        D7.n$f item = new D7.n$f();
        e = item;
    }

    public n$f() {
        super(2);
    }

    public final Integer a(J7.u item, J7.u item2) {
        Integer integer = J7.t.d(item, item2);
        if (integer != null) {
            int value = integer.intValue();
            return Integer.valueOf(value);
        }
        return Integer.valueOf(0);
    }

    public Object invoke(Object object, Object object2) {
        J7.u item = (J7.u) object;
        J7.u item2 = (J7.u) object2;
        Integer integer = this.a(item, item2);
        return integer;
    }
}
