package e7;

/** LazyJavaClassMemberScope.kt */
public final class g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final e7.g$a e;

    static {
        e7.g$a item = new e7.g$a();
        e = item;
    }

    public g$a() {
        super(1);
    }

    public final Boolean a(h7.q it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = ((h7.s) it).l();
        boolean flag2 = (flag ^ true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        h7.q item = (h7.q) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
