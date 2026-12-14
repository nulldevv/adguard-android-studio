package com.adguard.android.ui.activity;

/** TileServicePreferenceActivity.kt */
public final class TileServicePreferenceActivity extends N1.t {
    public static final com.adguard.android.ui.activity.TileServicePreferenceActivity$a w;
    public static final C3.n x;
    public final e7.g v;

    static {
        com.adguard.android.ui.activity.TileServicePreferenceActivity$a item = new com.adguard.android.ui.activity.TileServicePreferenceActivity$a((kotlin.jvm.internal.h) null);
        w = item;
        C3.q item2 = C3.q.a;
        Class type = com.adguard.android.ui.activity.TileServicePreferenceActivity.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        x = item3;
    }

    public TileServicePreferenceActivity() {
        super("tile-routing-activity");
        v3.d item = v3.d.a;
        com.adguard.android.ui.activity.TileServicePreferenceActivity$b item2 = new com.adguard.android.ui.activity.TileServicePreferenceActivity$b((String) null);
        e7.g item3 = e7.h.b((t7.a) item2);
        this.v = item3;
    }

    private final a1.a O() {
        e7.g item = this.v;
        Object object = item.getValue();
        return (a1.a) object;
    }

    public void N() {
        a1.a item = this.O();
        boolean flag = item.r7();
        if (flag) {
            g5.k item2 = g5.k.a;
            Class type = com.adguard.android.ui.activity.MainActivity.class;
            g5.k.x(item2, (android.content.Context) this, type, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
            this.finish();
            return;
        }
        C3.n item3 = com.adguard.android.ui.activity.TileServicePreferenceActivity.x;
        item3.info("The application is not configured, navigate to splash activity");
        g5.k item4 = g5.k.a;
        Class type2 = com.adguard.android.ui.activity.SplashActivity.class;
        g5.k.x(item4, (android.content.Context) this, type2, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
        this.finish();
    }
}
