package N4;

/** AbstractRecyclerPackager.kt */
public final class a$g extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;
    public final kotlin.jvm.functions.Function1 i;

    public a$g(C5.b item, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = function1;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        java.util.List list = (java.util.List) object;
        if (list == null) {
            return null;
        }
        kotlin.jvm.functions.Function1 function1 = this.i;
        Object object2 = function1.invoke((Object) list);
        java.util.List list2 = (java.util.List) object2;
        return list2;
    }
}
