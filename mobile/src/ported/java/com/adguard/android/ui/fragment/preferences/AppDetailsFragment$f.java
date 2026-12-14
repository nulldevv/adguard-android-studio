package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment i;

    public AppDetailsFragment$f(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment) {
        super(0);
        this.e = constructITS;
        this.i = appDetailsFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        g5.k item = g5.k.a;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        android.content.Context context = ((android.view.View) constructITS).getContext();
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.i;
        z.e item2 = appDetailsFragment.c0();
        android.os.Bundle bundle2 = x3.c.i(bundle, (J3.k) item2);
        Class type = com.adguard.android.ui.activity.PromoActivity.class;
        g5.k.x(item, context, type, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
    }
}
