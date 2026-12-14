package com.adguard.android.ui.fragment.preferences;
import y4.d;
import y4.b;
import e7.E;
import e.f;
import W1.y;
import W1.x;
import D4.s;
import D4.i;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final kotlin.jvm.internal.D i;
    public final kotlin.jvm.internal.D j;
    public final kotlin.jvm.internal.D k;
    public final kotlin.jvm.internal.D l;
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment m;

    public AppDetailsFragment$l$b(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
        this.m = appDetailsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, b item6, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b.e(appDetailsFragment, item, item2, item3, item4, item5, item6, view);
    }

    public static void b(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, android.view.View view, b item6) {
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b.d(item, item2, item3, item4, item5, appDetailsFragment, view, item6);
    }

    public static final void d(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, android.view.View view, b item6) {
        kotlin.jvm.internal.p.g((Object) item, "$routing");
        kotlin.jvm.internal.p.g((Object) item2, "$filtering");
        kotlin.jvm.internal.p.g((Object) item3, "$httpsFiltering");
        kotlin.jvm.internal.p.g((Object) item4, "$proxyRouting");
        kotlin.jvm.internal.p.g((Object) item5, "$firewall");
        kotlin.jvm.internal.p.g((Object) appDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item6, "dialog");
        int value = f.C1;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        int value2 = f.q8;
        android.view.View view3 = view.findViewById(value2);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view3;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$a item7 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$a(item, textView, item2, item3, item4, item5);
        constructITS.w(true, (kotlin.jvm.functions.Function1) item7);
        int value3 = f.N3;
        android.view.View view4 = view.findViewById(value3);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view4;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$b item8 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$b(item2, textView, item, item3, item4, item5);
        constructITS2.w(true, (kotlin.jvm.functions.Function1) item8);
        int value4 = f.Q5;
        android.view.View view5 = view.findViewById(value4);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS3 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view5;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$c item9 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$c(item3, textView, item, item2, item4, item5);
        constructITS3.w(true, (kotlin.jvm.functions.Function1) item9);
        int value5 = f.N7;
        android.view.View view6 = view.findViewById(value5);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS4 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view6;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$d item10 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$d(item4, textView, item, item2, item3, item5);
        constructITS4.w(true, (kotlin.jvm.functions.Function1) item10);
        int value6 = f.Q3;
        android.view.View view7 = view.findViewById(value6);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS5 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view7;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$e item11 = new com.adguard.android.ui.fragment.preferences.AppDetailsFragment$l$b$e(item5, textView, item, item2, item3, item4);
        constructITS5.w(true, (kotlin.jvm.functions.Function1) item11);
        y item12 = new y(appDetailsFragment, item, item2, item3, item4, item5, item6);
        ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item12);
    }

    public static final void e(com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment, kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, kotlin.jvm.internal.D item4, kotlin.jvm.internal.D item5, b item6, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) appDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$routing");
        kotlin.jvm.internal.p.g((Object) item2, "$filtering");
        kotlin.jvm.internal.p.g((Object) item3, "$httpsFiltering");
        kotlin.jvm.internal.p.g((Object) item4, "$proxyRouting");
        kotlin.jvm.internal.p.g((Object) item5, "$firewall");
        kotlin.jvm.internal.p.g((Object) item6, "$dialog");
        I2.i item7 = com.adguard.android.ui.fragment.preferences.AppDetailsFragment.I(appDetailsFragment);
        boolean flag = item.e;
        boolean flag2 = item2.e;
        boolean flag3 = item3.e;
        boolean flag4 = item4.e;
        boolean flag5 = item5.e;
        item7.w(flag, flag2, flag3, flag4, flag5);
        ((d) item6).dismiss();
    }

    public final void c(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        kotlin.jvm.internal.D item2 = this.e;
        kotlin.jvm.internal.D item3 = this.i;
        kotlin.jvm.internal.D item4 = this.j;
        kotlin.jvm.internal.D item5 = this.k;
        kotlin.jvm.internal.D item6 = this.l;
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.m;
        x item7 = new x(item2, item3, item4, item5, item6, appDetailsFragment);
        item.a((i) item7);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.c(item);
        E item2 = E.a;
        return item2;
    }
}
