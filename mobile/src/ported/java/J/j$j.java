package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final String i;
    public final J.j j;
    public final String k;

    public j$j(kotlin.jvm.internal.E item, String text, J.j item2, String text2) {
        super(1);
        this.e = item;
        this.i = text;
        this.j = item2;
        this.k = text2;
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
            return;
        }
        it.remove(value2);
        J.j item3 = this.j;
        java.util.List list = item3.w2();
        String text2 = this.k;
        boolean flag = list.contains((Object) text2);
        if (!flag) {
            kotlin.jvm.internal.E item4 = this.e;
            int value3 = item4.e;
            String text3 = this.k;
            it.add(value3, (Object) text3);
            return;
        }
        J.j item5 = this.j;
        String text4 = this.k;
        J.j$j$a item6 = new J.j$j$a(text4);
        J.j.S2(item5, (kotlin.jvm.functions.Function1) item6);
    }
}
