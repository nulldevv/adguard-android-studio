package N4;

/** PlaceholderHandler.kt */
public final class L$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N4.L$a e;

    static {
        N4.L$a item = new N4.L$a();
        e = item;
    }

    public L$a() {
        super(1);
    }

    public final Boolean a(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it.isEmpty();
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        Boolean item = this.a(list);
        return item;
    }
}
