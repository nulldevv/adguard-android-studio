package o2;

/** AutomationSettingsCatalog.kt */
public final class g$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final String e;

    public g$e(String text) {
        super(2);
        this.e = text;
    }

    public final void a(o2.z0 host, android.view.View sourceView) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        android.app.Activity activity = host.k();
        if (activity != null) {
            g5.k item = g5.k.a;
            String text = this.e;
            g5.k.F(item, (android.content.Context) activity, text, sourceView, false, 8, (Object) null);
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        o2.z0 item = (o2.z0) object;
        android.view.View view = (android.view.View) object2;
        this.a(item, view);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
