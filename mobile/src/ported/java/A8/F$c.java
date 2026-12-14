package A8;

/** IntersectionTypeConstructor.kt */
public final class F$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final A8.F$c e;

    static {
        A8.F$c item = new A8.F$c();
        e = item;
    }

    public F$c() {
        super(1);
    }

    public final String a(A8.G it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return it.toString();
    }

    public Object invoke(Object object) {
        A8.G item = (A8.G) object;
        String text = this.a(item);
        return text;
    }
}
