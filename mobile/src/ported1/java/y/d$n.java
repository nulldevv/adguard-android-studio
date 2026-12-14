package y;

/** DnsFilteringManagerImpl.kt */
public final class d$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final y.d e;

    public d$n(y.d item) {
        super(1);
        this.e = item;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        y.d item = this.e;
        item.Ib(it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
