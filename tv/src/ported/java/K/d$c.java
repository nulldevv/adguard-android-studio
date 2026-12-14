package K;

/** ExportAssistantImpl.kt */
public final class d$c implements a3.b {
    public final java.util.List e;

    public d$c(java.util.List list) {
        this.e = list;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        java.util.List list = this.e;
        if (list == null) {
            return;
        }
        J.b item = J.b.DnsFilters;
        String text = item.getIdentifier();
        K.d$c$a item2 = K.d$c$a.e;
        view.e(text, (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }
}
