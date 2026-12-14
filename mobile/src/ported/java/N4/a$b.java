package N4;

/** AbstractRecyclerPackager.kt */
public final class a$b extends kotlin.jvm.internal.r implements t7.a {
    public final N4.a e;

    public a$b(N4.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        N4.a item = this.e;
        kotlin.jvm.functions.Function1 function1 = N4.a.c(item);
        if (function1 == null) {
            return arrayList;
        }
        function1.invoke((Object) arrayList);
        return arrayList;
    }
}
