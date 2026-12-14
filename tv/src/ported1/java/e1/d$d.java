package e1;

/** UpdateManager.kt */
public final class d$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public d$d(String text) {
        super(1);
        this.e = text;
    }

    public final void a(P2.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof P2.d$a;
        if (!flag) {
            return;
        }
        F2.n item = e1.d.d();
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Module ");
        stringBuilder.append(text);
        stringBuilder.append(" updated on app initialization");
        String text2 = stringBuilder.toString();
        item.debug(text2);
    }

    public Object invoke(Object object) {
        P2.d item = (P2.d) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
