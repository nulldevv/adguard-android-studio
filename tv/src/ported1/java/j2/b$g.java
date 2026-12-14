package j2;

/** IntegrationEmbryo.kt */
public final class b$g extends kotlin.jvm.internal.r implements B6.a {
    public final String e;
    public final j2.b i;
    public final boolean j;
    public final String k;

    public b$g(String text, j2.b item, boolean flag, String text2) {
        super(0);
        this.e = text;
        this.i = item;
        this.j = flag;
        this.k = text2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = j2.b.Z1();
        item.info("Request \'react to package event\' is starting to process...");
        String text = this.e;
        j2.b item2 = this.i;
        String text2 = j2.b.z0(item2);
        boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
        if (flag) {
            boolean flag2 = this.j;
            if (!flag2) {
                String text3 = this.k;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) "android.intent.action.PACKAGE_ADDED");
                if (!flag3) {
                    return;
                }
                j2.b item3 = this.i;
                item3.g2();
                return;
            }
            F2.n item4 = j2.b.Z1();
            item4.info("App is being reinstalled, do nothing");
            return;
        }
        F2.n item5 = j2.b.Z1();
        item5.info("We\'re not interested in this package, do nothing");
    }
}
