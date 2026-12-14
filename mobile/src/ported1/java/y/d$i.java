package y;

/** DnsFilteringManagerImpl.kt */
public final class d$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final y.d$i e;

    static {
        y.d$i item = new y.d$i();
        e = item;
    }

    public d$i() {
        super(1);
    }

    public final Boolean invoke(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        G5.e item = G5.e.n;
        boolean flag = G5.f.d((G5.f) item, it, false, 2, (Object) null);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
