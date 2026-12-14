package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final String i;
    public final J.j j;

    public j$r(kotlin.jvm.internal.E item, String text, J.j item2) {
        super(1);
        this.e = item;
        this.i = text;
        this.j = item2;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        kotlin.jvm.internal.E item = this.e;
        String text = this.i;
        int value = it.indexOf((Object) text);
        item.e = value;
        kotlin.jvm.internal.E item2 = this.e;
        int value2 = item2.e;
        if (value2 == -1) {
            J.j item3 = this.j;
            java.util.List list = item3.eb();
            String text2 = this.i;
            boolean flag = list.contains((Object) text2);
            if (!flag) {
                return;
            }
            J.j item4 = this.j;
            String text3 = this.i;
            J.j$r$a item5 = new J.j$r$a(text3);
            J.j.S2(item4, (kotlin.jvm.functions.Function1) item5);
            return;
        }
        it.remove(value2);
    }
}
