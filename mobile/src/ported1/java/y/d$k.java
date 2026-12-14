package y;

/** DnsFilteringManagerImpl.kt */
public final class d$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final y.d$k e;

    static {
        y.d$k item = new y.d$k();
        e = item;
    }

    public d$k() {
        super(1);
    }

    public final Boolean invoke(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        G5.e item = G5.e.n;
        boolean flag = G5.f.f((G5.f) item, it, false, 2, (Object) null);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
