package e3;

/** IntegrationEmbryo.kt */
public final class b$g extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final e3.b i;
    public final boolean j;
    public final String k;

    public b$g(String text, e3.b item, boolean flag, String text2) {
        super(0);
        this.e = text;
        this.i = item;
        this.j = flag;
        this.k = text2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = e3.b.s6();
        item.info("Request \'react to package event\' is starting to process...");
        String text = this.e;
        e3.b item2 = this.i;
        String text2 = e3.b.z(item2);
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (flag) {
            boolean flag2 = this.j;
            if (!flag2) {
                String text3 = this.k;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) "android.intent.action.PACKAGE_ADDED");
                if (!flag3) {
                    return;
                }
                e3.b item3 = this.i;
                item3.xb();
                return;
            }
            C3.n item4 = e3.b.s6();
            item4.info("App is being reinstalled, do nothing");
            return;
        }
        C3.n item5 = e3.b.s6();
        item5.info("We\'re not interested in this package, do nothing");
    }
}
