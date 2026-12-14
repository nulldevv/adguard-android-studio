package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public j$j$a(String text) {
        super(1);
        this.e = text;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List deletedRules) {
        kotlin.jvm.internal.p.g((Object) deletedRules, "deletedRules");
        String text = this.e;
        deletedRules.remove((Object) text);
    }
}
