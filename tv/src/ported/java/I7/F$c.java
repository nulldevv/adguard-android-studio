package I7;

/** IntersectionTypeConstructor.kt */
public final class F$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final I7.F$c e;

    static {
        I7.F$c item = new I7.F$c();
        e = item;
    }

    public F$c() {
        super(1);
    }

    public final String a(I7.G it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        return it.toString();
    }

    public Object invoke(Object object) {
        I7.G item = (I7.G) object;
        String text = this.a(item);
        return text;
    }
}
