package L3;

/** AbstractRecyclerPackager.kt */
public final class a$a extends kotlin.jvm.internal.r implements B6.a {
    public final L3.a e;

    public a$a(L3.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        L3.a item = this.e;
        kotlin.jvm.functions.Function1 function1 = L3.a.c(item);
        if (function1 == null) {
            return arrayList;
        }
        function1.invoke((Object) arrayList);
        return arrayList;
    }
}
