package y;

/** DnsFilteringManagerImpl.kt */
public final class d$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final y.d e;

    public d$p(y.d item) {
        super(1);
        this.e = item;
    }

    public final Boolean invoke(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        y.d item = this.e;
        H3.g item2 = y.d.S2(item);
        boolean flag = item2.a(it);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
