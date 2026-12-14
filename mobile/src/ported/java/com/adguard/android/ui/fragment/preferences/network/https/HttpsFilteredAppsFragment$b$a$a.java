package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final C5.a i;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment j;
    public final int k;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS l;

    public HttpsFilteredAppsFragment$b$a$a(boolean flag, C5.a item, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, int value, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS) {
        super(1);
        this.e = flag;
        this.i = item;
        this.j = httpsFilteredAppsFragment;
        this.k = value;
        this.l = constructITIDS;
    }

    public final void a(boolean flag) {
        boolean flag2 = this.e;
        if (!flag2) {
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS = this.l;
            constructITIDS.setCheckedQuietly(false);
            g5.k item = g5.k.a;
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.j;
            android.content.Context context = ((androidx.fragment.app.Fragment) httpsFilteredAppsFragment).getContext();
            Class type = com.adguard.android.ui.activity.PromoActivity.class;
            g5.k.x(item, context, type, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
            return;
        }
        C5.a item2 = this.i;
        Boolean item3 = Boolean.valueOf(flag);
        item2.b((Object) item3);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment2 = this.j;
        S2.b item4 = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.M(httpsFilteredAppsFragment2);
        int value = this.k;
        item4.o(value, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
