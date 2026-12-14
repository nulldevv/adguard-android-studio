package w2;

/** RelatedToLicenseExtensions.kt */
public final class i$b$a$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;
    public final y4.p i;
    public final int j;
    public final android.app.Activity k;
    public final z.e l;

    public i$b$a$a$a(t7.a item, y4.p item2, int value, android.app.Activity activity, z.e item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = value;
        this.k = activity;
        this.l = item3;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        t7.a item = this.e;
        Object object = item.invoke();
        N0.c item2 = (N0.c) object;
        N0.c$a item3 = N0.c$a.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
        if (!flag) {
            boolean flag2 = item2 instanceof N0.c$b;
            if (!flag2) {
                return;
            }
            g5.k item4 = g5.k.a;
            android.app.Activity activity = this.k;
            android.os.Bundle bundle = new android.os.Bundle();
            z.e item5 = this.l;
            N0.c$b item6 = (N0.c$b) item2;
            w2.b item7 = item6.a();
            bundle.putSerializable("LICENSE_OR_TRIAL_SUCCESS_ACTIVATION_STRATEGY_KEY", (java.io.Serializable) item7);
            x3.c.i(bundle, (J3.k) item5);
            e7.E item8 = e7.E.a;
            Class type = com.adguard.android.ui.activity.LicenseOrTrialSuccessActivationActivity.class;
            g5.k.x(item4, (android.content.Context) activity, type, bundle, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
            y4.p item9 = this.i;
            ((y4.d) item9).dismiss();
            return;
        }
        y4.p item10 = this.i;
        int value = this.j;
        item10.e(value);
    }
}
