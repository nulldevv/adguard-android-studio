package K;

/** ExportAssistantImpl.kt */
public final class d$e implements a3.b {
    public final java.util.List e;

    public d$e(java.util.List list) {
        this.e = list;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        java.util.List list = this.e;
        if (list == null) {
            return;
        }
        J.b item = J.b.AnnoyancesAndSocialFilters;
        String text = item.getIdentifier();
        K.d$e$a item2 = K.d$e$a.e;
        view.e(text, (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }
}
