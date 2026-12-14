package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$j$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;
    public final android.widget.ImageView j;

    public HttpsExclusionsFragment$j$a$a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, android.widget.ImageView imageView) {
        super(0);
        this.e = httpsExclusionsFragment;
        this.i = httpsFilteringMode;
        this.j = imageView;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        android.widget.ImageView imageView = this.j;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.U(httpsExclusionsFragment, httpsFilteringMode, (android.view.View) imageView);
    }
}
