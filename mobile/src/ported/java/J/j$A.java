package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$A extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final String i;

    public j$A(boolean flag, String text) {
        super(1);
        this.e = flag;
        this.i = text;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        if (!flag) {
            String text = this.i;
            it.add((Object) text);
            return;
        }
        String text2 = this.i;
        it.remove((Object) text2);
    }
}
