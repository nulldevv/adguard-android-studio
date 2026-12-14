package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$i$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment i;

    public HttpsFilteredAppsFragment$i$c$a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
        super(1);
        this.e = item;
        this.i = httpsFilteredAppsFragment;
    }

    public static void a(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, android.view.View view, y4.p item2) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a.c(item, httpsFilteredAppsFragment, view, item2);
    }

    public static final void c(kotlin.jvm.internal.G item, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment, android.view.View view, y4.p item2) {
        kotlin.jvm.internal.p.g((Object) item, "$bundle");
        kotlin.jvm.internal.p.g((Object) httpsFilteredAppsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        boolean flag = view instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            if (0 != 0) {
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a item3 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a(item, httpsFilteredAppsFragment);
                N4.K.d((androidx.recyclerview.widget.RecyclerView) null, (N4.T) null, (kotlin.jvm.functions.Function1) item3, 2, (Object) null);
                return;
            }
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        if (recyclerView != null) {
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a item4 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a(item, httpsFilteredAppsFragment);
            N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item4, 2, (Object) null);
            return;
        }
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        kotlin.jvm.internal.G item2 = this.e;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.i;
        Z1.q item3 = new Z1.q(item2, httpsFilteredAppsFragment);
        item.a((E4.f) item3);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
