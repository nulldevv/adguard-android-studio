package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$r$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public j$r$a(String text) {
        super(1);
        this.e = text;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        it.add((Object) text);
    }
}
