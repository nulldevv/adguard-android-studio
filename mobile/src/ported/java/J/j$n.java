package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final boolean i;
    public final String j;

    public j$n(String text, boolean flag, String text2) {
        super(1);
        this.e = text;
        this.i = flag;
        this.j = text2;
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
        it.remove((Object) text);
        boolean flag = this.i;
        if (!flag) {
            return;
        }
        String text2 = this.j;
        it.add((Object) text2);
    }
}
