package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$B extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final String i;

    public j$B(boolean flag, String text) {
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
            boolean flag2 = this.e;
            if (!flag2) {
                String text = this.i;
                it.remove((Object) text);
                return;
            }
            String text2 = this.i;
            it.add((Object) text2);
            return;
        }
        String text3 = this.i;
        boolean flag3 = it.contains((Object) text3);
        if (!flag3) {
            boolean flag4 = this.e;
            if (!flag4) {
                String text4 = this.i;
                it.remove((Object) text4);
                return;
            }
            String text5 = this.i;
            it.add((Object) text5);
            return;
        }
    }
}
