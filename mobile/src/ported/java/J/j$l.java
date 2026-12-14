package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J.j e;
    public final String i;
    public final String j;

    public j$l(J.j item, String text, String text2) {
        super(1);
        this.e = item;
        this.i = text;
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
        J.j item = this.e;
        java.util.List list = item.eb();
        String text = this.i;
        boolean flag = list.contains((Object) text);
        if (flag) {
            String text2 = this.j;
            it.add((Object) text2);
            return;
        }
    }
}
