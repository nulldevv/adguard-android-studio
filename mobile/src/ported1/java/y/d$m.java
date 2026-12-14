package y;

/** DnsFilteringManagerImpl.kt */
public final class d$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final y.d$m e;

    static {
        y.d$m item = new y.d$m();
        e = item;
    }

    public d$m() {
        super(1);
    }

    public final Boolean invoke(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        G5.e item = G5.e.n;
        boolean flag = G5.f.l((G5.f) item, it, false, 2, (Object) null);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
