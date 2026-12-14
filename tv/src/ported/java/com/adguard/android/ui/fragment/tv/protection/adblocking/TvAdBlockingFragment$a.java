package com.adguard.android.ui.fragment.tv.protection.adblocking;
import m6.E;
import e.g;
import b2.b$a;
import L1.b;
import G3.d;
import B6.a;

/** TvAdBlockingFragment.kt */
public final class TvAdBlockingFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView e;
    public final android.widget.ScrollView i;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS j;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS k;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS l;
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS m;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI n;
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment o;

    public TvAdBlockingFragment$a(com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, android.widget.ScrollView scrollView, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS2, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS3, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS4, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI, com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment) {
        super(1);
        this.e = animationView;
        this.i = scrollView;
        this.j = tvConstructITS;
        this.k = tvConstructITS2;
        this.l = tvConstructITS3;
        this.m = tvConstructITS4;
        this.n = constructITI;
        this.o = tvAdBlockingFragment;
    }

    public static void a(com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment, android.view.View view) {
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a.c(tvAdBlockingFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment, android.view.View view) {
        kotlin.jvm.internal.p.f((Object) tvAdBlockingFragment, "this$0");
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) tvAdBlockingFragment).getActivity();
        if (fragmentActivity != null) {
            androidx.lifecycle.Lifecycle lifecycle = ((androidx.fragment.app.Fragment) tvAdBlockingFragment).getLifecycle();
            kotlin.jvm.internal.p.e((Object) lifecycle, "<get-lifecycle>(...)");
            int value = g.g;
            d.d("Edit allowlist", (android.app.Activity) fragmentActivity, lifecycle, value, 0, (android.os.Bundle) null, view, 48, (Object) null);
            return;
        }
    }

    public final void b(b$a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        d4.a item = d4.a.a;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.e;
        kotlin.jvm.internal.p.e((Object) animationView, "$progress");
        android.widget.ScrollView scrollView = this.i;
        kotlin.jvm.internal.p.e((Object) scrollView, "$scrollView");
        d4.a.o(item, (android.view.View) animationView, (android.view.View) scrollView, (a) null, 4, (Object) null);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS = this.j;
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment = this.o;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS2 = this.k;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS3 = this.l;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS4 = this.m;
        boolean flag = it.a();
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$a item2 = new com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$a(tvAdBlockingFragment, tvConstructITS2, tvConstructITS3, tvConstructITS4);
        tvConstructITS.k(flag, (kotlin.jvm.functions.Function1) item2);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS5 = this.k;
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment2 = this.o;
        kotlin.jvm.internal.p.c((Object) tvConstructITS5);
        boolean flag2 = it.c();
        boolean flag3 = it.a();
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$b item3 = new com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$b(tvAdBlockingFragment2);
        U3.b.c(tvConstructITS5, flag2, flag3, (kotlin.jvm.functions.Function1) item3);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS6 = this.l;
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment3 = this.o;
        kotlin.jvm.internal.p.c((Object) tvConstructITS6);
        boolean flag4 = it.b();
        boolean flag5 = it.a();
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$c item4 = new com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$c(tvAdBlockingFragment3);
        U3.b.c(tvConstructITS6, flag4, flag5, (kotlin.jvm.functions.Function1) item4);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS7 = this.m;
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment4 = this.o;
        kotlin.jvm.internal.p.c((Object) tvConstructITS7);
        boolean flag6 = it.d();
        boolean flag7 = it.a();
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$d item5 = new com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$d(tvAdBlockingFragment4);
        U3.b.c(tvConstructITS7, flag6, flag7, (kotlin.jvm.functions.Function1) item5);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = this.n;
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment tvAdBlockingFragment5 = this.o;
        b item6 = new b(tvAdBlockingFragment5);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) constructITI).setOnClickListener((android.view.View.OnClickListener) item6);
    }

    public Object invoke(Object object) {
        b$a item = (b$a) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
