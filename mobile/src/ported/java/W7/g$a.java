package W7;

/** LazyJavaClassMemberScope.kt */
public final class g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final W7.g$a e;

    static {
        W7.g$a item = new W7.g$a();
        e = item;
    }

    public g$a() {
        super(1);
    }

    public final Boolean a(Z7.q it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = ((Z7.s) it).l();
        boolean flag2 = (flag ^ true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        Z7.q item = (Z7.q) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
