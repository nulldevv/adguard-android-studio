package W7;

/** LazyJavaStaticClassScope.kt */
public final class l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final W7.l$a e;

    static {
        W7.l$a item = new W7.l$a();
        e = item;
    }

    public l$a() {
        super(1);
    }

    public final Boolean a(Z7.q it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = ((Z7.s) it).l();
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Z7.q item = (Z7.q) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
