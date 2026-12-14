package com.adguard.android.ui.fragment.preferences;
import y4.b;
import t7.a;
import m3.P;
import m3.N;
import e7.E;
import e.f;
import W1.W;
import W1.V;
import D4.s;
import D4.i;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final kotlin.jvm.internal.D i;
    public final kotlin.jvm.internal.D j;
    public final kotlin.jvm.internal.D k;
    public final kotlin.jvm.internal.D l;
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment m;

    public AppsManagementFragment$t$a(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
        this.m = appsManagementFragment;
    }

    public static void a(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, android.view.View view, b item6) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a.d(item, item2, item3, item4, item5, appsManagementFragment, view, item6);
    }

    public static void b(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, b item6, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a.e(appsManagementFragment, item, item2, item3, item4, item5, item6, view);
    }

    public static final void d(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, android.view.View view, b item6) {
        kotlin.jvm.internal.p.g((Object) item, "$routing");
        kotlin.jvm.internal.p.g((Object) item2, "$filtering");
        kotlin.jvm.internal.p.g((Object) item3, "$httpsFiltering");
        kotlin.jvm.internal.p.g((Object) item4, "$proxyRouting");
        kotlin.jvm.internal.p.g((Object) item5, "$firewall");
        kotlin.jvm.internal.p.g((Object) appsManagementFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item6, "dialog");
        int value = f.C1;
        android.view.View view2 = view.findViewById(value);
        android.widget.Button button = (android.widget.Button) view2;
        int value2 = f.l8;
        android.view.View view3 = view.findViewById(value2);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view3;
        boolean flag = item.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$a item7 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$a(item, button, item2, item3, item4, item5);
        constructITS.w(flag, (kotlin.jvm.functions.Function1) item7);
        int value3 = f.g8;
        android.view.View view4 = view.findViewById(value3);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view4;
        boolean flag2 = item2.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$b item8 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$b(item2, button, item, item3, item4, item5);
        constructITS2.w(flag2, (kotlin.jvm.functions.Function1) item8);
        int value4 = f.i8;
        android.view.View view5 = view.findViewById(value4);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS3 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view5;
        boolean flag3 = item3.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$c item9 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$c(item3, button, item, item2, item4, item5);
        constructITS3.w(flag3, (kotlin.jvm.functions.Function1) item9);
        int value5 = f.k8;
        android.view.View view6 = view.findViewById(value5);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS4 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view6;
        boolean flag4 = item4.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$d item10 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$d(item4, button, item, item2, item3, item5);
        constructITS4.w(flag4, (kotlin.jvm.functions.Function1) item10);
        int value6 = f.h8;
        android.view.View view7 = view.findViewById(value6);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS5 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view7;
        boolean flag5 = item5.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$e item11 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$e(item5, button, item, item2, item3, item4);
        constructITS5.w(flag5, (kotlin.jvm.functions.Function1) item11);
        W item12 = new W(appsManagementFragment, item, item2, item3, item4, item5, item6);
        ((android.view.View) button).setOnClickListener((android.view.View.OnClickListener) item12);
    }

    public static final void e(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, b item6, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) appsManagementFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$routing");
        kotlin.jvm.internal.p.g((Object) item2, "$filtering");
        kotlin.jvm.internal.p.g((Object) item3, "$httpsFiltering");
        kotlin.jvm.internal.p.g((Object) item4, "$proxyRouting");
        kotlin.jvm.internal.p.g((Object) item5, "$firewall");
        kotlin.jvm.internal.p.g((Object) item6, "$dialog");
        N item7 = com.adguard.android.ui.fragment.preferences.AppsManagementFragment.Q(appsManagementFragment);
        P item8 = item7.getBackground();
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$f item9 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$f(appsManagementFragment, item, item2, item3, item4, item5, item6);
        item8.d((a) item9);
    }

    public final void c(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        kotlin.jvm.internal.D item2 = this.e;
        kotlin.jvm.internal.D item3 = this.i;
        kotlin.jvm.internal.D item4 = this.j;
        kotlin.jvm.internal.D item5 = this.k;
        kotlin.jvm.internal.D item6 = this.l;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.m;
        V item7 = new V(item2, item3, item4, item5, item6, appsManagementFragment);
        item.a((i) item7);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}
