package M;

/** ExportAssistantImpl.kt */
public final class d$d implements X3.b {
    public final java.util.List e;

    public d$d(java.util.List list) {
        this.e = list;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        java.util.List list = this.e;
        if (list == null) {
            return;
        }
        L.c item = L.c.Filters;
        String text = item.getIdentifier();
        M.d$d$a item2 = M.d$d$a.e;
        view.h(text, (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }
}
