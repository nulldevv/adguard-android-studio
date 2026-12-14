package i1;

/** RoutingManager.kt */
public final class h$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final java.util.List i;

    public h$m(String text, java.util.List list) {
        super(1);
        this.e = text;
        this.i = list;
    }

    public final void a(U3.a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$listPrinter");
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The \'");
        stringBuilder.append(text);
        stringBuilder.append("\' command output");
        String text2 = stringBuilder.toString();
        ((U3.d) item).h(text2);
        java.util.List list = this.i;
        i1.h$m$a item2 = new i1.h$m$a(list);
        item.j((t7.a) item2);
    }

    public Object invoke(Object object) {
        U3.a item = (U3.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
