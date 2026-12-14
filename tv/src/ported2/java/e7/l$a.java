package e7;

/** LazyJavaStaticClassScope.kt */
public final class l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final e7.l$a e;

    static {
        e7.l$a item = new e7.l$a();
        e = item;
    }

    public l$a() {
        super(1);
    }

    public final Boolean a(h7.q it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = ((h7.s) it).l();
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        h7.q item = (h7.q) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
