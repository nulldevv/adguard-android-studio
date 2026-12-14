package H1;

/** FilterMeta_N86_4509e61d.kt */
public final class i$a implements X3.a {
    public i$a() {}

    public i$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H1.i item2 = this.b(item);
        return item2;
    }

    public H1.i b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        Boolean item = view.g("enabled");
        Boolean item2 = view.g("trusted");
        return new H1.i(integer, item, item2);
    }
}
