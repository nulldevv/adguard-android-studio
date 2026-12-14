package c1;

/** RoutingManager.kt */
public final class h$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final java.util.List i;

    public h$m(String text, java.util.List list) {
        super(1);
        this.e = text;
        this.i = list;
    }

    public final void a(X2.a item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$listPrinter");
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The \'");
        stringBuilder.append(text);
        stringBuilder.append("\' command output");
        String text2 = stringBuilder.toString();
        ((X2.d) item).h(text2);
        java.util.List list = this.i;
        c1.h$m$a item2 = new c1.h$m$a(list);
        item.j((B6.a) item2);
    }

    public Object invoke(Object object) {
        X2.a item = (X2.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
