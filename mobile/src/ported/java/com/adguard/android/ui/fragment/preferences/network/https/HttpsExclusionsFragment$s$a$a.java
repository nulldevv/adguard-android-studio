package com.adguard.android.ui.fragment.preferences.network.https;
import y4.d$b;
import y4.b;
import v3.s;
import i5.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;
import C3.n;
import C3.a;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$s$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;

    public HttpsExclusionsFragment$s$a$a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(1);
        this.e = httpsExclusionsFragment;
        this.i = httpsFilteringMode;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, b item, j item2) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a$a.c(httpsExclusionsFragment, httpsFilteringMode, item, item2);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) httpsExclusionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) httpsFilteringMode, "$mode");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        S2.a item2 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
        item2.o(httpsFilteringMode);
        ((y4.d) dialog).dismiss();
        a item3 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.G();
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a$a$a item4 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a$a$a.e;
        s.a((androidx.fragment.app.Fragment) httpsExclusionsFragment, (n) item3, (kotlin.jvm.functions.Function1) item4);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.be;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        Z1.j item3 = new Z1.j(httpsExclusionsFragment, httpsFilteringMode);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
