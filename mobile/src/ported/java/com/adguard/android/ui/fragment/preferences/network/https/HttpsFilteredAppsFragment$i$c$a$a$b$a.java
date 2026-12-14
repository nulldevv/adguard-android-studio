package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i$c$a$a$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final String e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment i;
    public final String j;

    public HttpsFilteredAppsFragment$i$c$a$a$b$a(String text, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, String text2) {
        super(3);
        this.e = text;
        this.i = httpsFilteredAppsFragment;
        this.j = text2;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        view.setMiddleTitleSingleLine(true);
        String text = this.e;
        view.setMiddleTitle(text);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.i;
        x5.n item3 = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.F(httpsFilteredAppsFragment);
        String text2 = this.j;
        Object object = item3.i((Object) text2);
        E5.b item4 = (E5.b) object;
        if (item4 == null) {
            p5.l$a.b((p5.l) view, (android.graphics.drawable.Drawable) null, false, 2, (Object) null);
            ((android.view.View) view).setClickable(false);
            return;
        }
        android.graphics.drawable.Drawable drawable = item4.a();
        p5.l$a.b((p5.l) view, drawable, false, 2, (Object) null);
        ((android.view.View) view).setClickable(false);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructITI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
