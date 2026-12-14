package com.adguard.android.ui.fragment.preferences.network.https;
import t7.a;
import e7.E;
import e.b;
import L4.c;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment i;
    public final com.adguard.android.management.https.HttpsFilteringMode j;

    public HttpsExclusionsFragment$j$a(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(1);
        this.e = imageView;
        this.i = httpsExclusionsFragment;
        this.j = httpsFilteringMode;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$item");
        android.widget.ImageView imageView = this.e;
        android.content.Context context = ((android.view.View) imageView).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.G;
        int value2 = y3.c.a(context, value);
        Integer integer = Integer.valueOf(value2);
        item.g(integer);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.i;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.j;
        android.widget.ImageView imageView2 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j$a$a item2 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j$a$a(httpsExclusionsFragment, httpsFilteringMode, imageView2);
        item.f((a) item2);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
