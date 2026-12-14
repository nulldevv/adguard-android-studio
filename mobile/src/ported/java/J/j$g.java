package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final String i;

    public j$g(int value, String text) {
        super(1);
        this.e = value;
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
        int value = this.e;
        if (value != -1) {
            String text = this.i;
            it.add(value, (Object) text);
            return;
        }
        String text2 = this.i;
        it.add((Object) text2);
    }
}
