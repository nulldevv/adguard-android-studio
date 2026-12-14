package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final String i;
    public final String j;

    public j$m(kotlin.jvm.internal.E item, String text, String text2) {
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
        kotlin.jvm.internal.E item = this.e;
        String text = this.i;
        int value = it.indexOf((Object) text);
        item.e = value;
        kotlin.jvm.internal.E item2 = this.e;
        int value2 = item2.e;
        if (value2 == -1) {
            return;
        }
        String text2 = this.i;
        it.remove((Object) text2);
        kotlin.jvm.internal.E item3 = this.e;
        int value3 = item3.e;
        String text3 = this.j;
        it.add(value3, (Object) text3);
    }
}
