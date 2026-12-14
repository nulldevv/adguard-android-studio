package com.adguard.android.ui.fragment.preferences;
import y4.d$b;
import y4.b;
import t7.a;
import m3.P;
import m3.N;
import i5.d;
import e7.E;
import e.l;
import W1.H;
import D4.j;
import D4.e;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$l$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment e;

    public AppsManagementFragment$l$a$a(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(1);
        this.e = appsManagementFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, b item, j item2) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a$a.c(appsManagementFragment, item, item2);
    }

    private static final void c(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, b dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) appsManagementFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        progress.start();
        N item = com.adguard.android.ui.fragment.preferences.AppsManagementFragment.Q(appsManagementFragment);
        P item2 = item.getBackground();
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a$a$a item3 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a$a$a(appsManagementFragment, progress, dialog);
        item2.d((a) item3);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.Fi;
        item2.h(value);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.e;
        H item3 = new H(appsManagementFragment);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
