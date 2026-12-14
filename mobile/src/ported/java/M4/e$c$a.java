package M4;

/** PopupRecyclerPackager.kt */
public final class e$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M4.e e;

    public e$c$a(M4.e item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "$this$entities");
        M4.e item = this.e;
        java.util.ArrayList arrayList = M4.e.a(item);
        list.addAll((java.util.Collection) arrayList);
    }
}
