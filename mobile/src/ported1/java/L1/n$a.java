package L1;

/** FilterMeta_N93_3707ec4543.kt */
public final class n$a implements X3.a {
    public n$a() {}

    public n$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L1.n item2 = this.b(item);
        return item2;
    }

    public L1.n b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        Boolean item = view.g("enabled");
        Boolean item2 = view.g("trusted");
        return new L1.n(integer, item, item2);
    }
}
