package L1;

/** DnsFilterMeta_N93_3707ec4543.kt */
public final class h$a implements X3.a {
    public h$a() {}

    public h$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.h item2 = this.b(item);
        return item2;
    }

    public L1.h b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        Boolean item = view.g("enabled");
        Integer integer2 = view.b("rulesCount");
        return new L1.h(integer, item, integer2);
    }
}
