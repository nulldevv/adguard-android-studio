package K;

/** ExportAssistantImpl.kt */
public final class d$d implements a3.b {
    public final java.util.List e;

    public d$d(java.util.List list) {
        this.e = list;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        java.util.List list = this.e;
        if (list == null) {
            return;
        }
        J.b item = J.b.Filters;
        String text = item.getIdentifier();
        K.d$d$a item2 = K.d$d$a.e;
        view.e(text, (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }
}
