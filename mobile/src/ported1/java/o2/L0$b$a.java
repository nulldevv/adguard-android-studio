package o2;

/** SupportSettingsCatalog.kt */
public final class L0$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.z0 e;
    public final android.view.View i;

    public L0$b$a(o2.z0 item, android.view.View view) {
        super(1);
        this.e = item;
        this.i = view;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        o2.z0 item = this.e;
        android.app.Activity activity = item.k();
        if (activity != null) {
            g5.k item2 = g5.k.a;
            android.view.View view = this.i;
            g5.k.F(item2, (android.content.Context) activity, it, view, false, 8, (Object) null);
            return;
        }
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
