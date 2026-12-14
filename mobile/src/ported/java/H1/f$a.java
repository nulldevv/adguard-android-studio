package H1;

/** DnsFilterMeta_N86_4509e61d.kt */
public final class f$a implements X3.a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H1.f item2 = this.b(item);
        return item2;
    }

    public H1.f b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        Boolean item = view.g("enabled");
        Integer integer2 = view.b("rulesCount");
        return new H1.f(integer, item, integer2);
    }
}
