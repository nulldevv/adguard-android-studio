package com.adguard.android.ui.fragment.preferences.network.https;
import e7.E;
import e.f;
import L4.e;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment i;
    public final com.adguard.android.management.https.HttpsFilteringMode j;

    public HttpsExclusionsFragment$j(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(1);
        this.e = imageView;
        this.i = httpsExclusionsFragment;
        this.j = httpsFilteringMode;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.n8;
        android.widget.ImageView imageView = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.i;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.j;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j$a item2 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j$a(imageView, httpsExclusionsFragment, httpsFilteringMode);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
