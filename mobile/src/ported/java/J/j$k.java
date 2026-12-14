package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J.j e;
    public final String i;

    public j$k(J.j item, String text) {
        super(1);
        this.e = item;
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
        J.j item = this.e;
        java.util.List list = item.eb();
        String text = this.i;
        boolean flag = list.contains((Object) text);
        if (!flag) {
            return;
        }
        String text2 = this.i;
        boolean flag2 = it.contains((Object) text2);
        if (!flag2) {
            String text3 = this.i;
            it.add((Object) text3);
            return;
        }
    }
}
