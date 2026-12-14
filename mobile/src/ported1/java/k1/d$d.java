package k1;

/** UpdateManager.kt */
public final class d$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public d$d(String text) {
        super(1);
        this.e = text;
    }

    public final void a(M3.d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof M3.d$a;
        if (!flag) {
            return;
        }
        C3.n item = k1.d.d();
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Module ");
        stringBuilder.append(text);
        stringBuilder.append(" updated on app initialization");
        String text2 = stringBuilder.toString();
        item.debug(text2);
    }

    public Object invoke(Object object) {
        M3.d item = (M3.d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
