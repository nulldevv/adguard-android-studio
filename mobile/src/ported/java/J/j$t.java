package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;
    public final String i;

    public j$t(kotlin.jvm.internal.E item, String text) {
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
    }
}
