package com.adguard.android.ui.fragment.protection.adblocking;
import t7.o;
import e7.E;
import e2.a;
import e.l;
import e.f;
import N4.e0$a;
import N4.P$b;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$b$a extends kotlin.jvm.internal.r implements o {
    public final boolean e;
    public final com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment i;

    public AdBlockingFragment$b$a(boolean flag, com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment) {
        super(3);
        this.e = flag;
        this.i = adBlockingFragment;
    }

    public static void a(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment, android.view.View view) {
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b$a.c(adBlockingFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) adBlockingFragment, "this$0");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) adBlockingFragment);
    }

    public final void b(e0$a item, android.view.View view, P$b assistant) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) assistant, "assistant");
        int value = f.A6;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) view2;
        int value2 = f.H0;
        android.view.View view3 = view.findViewById(value2);
        android.widget.ImageView imageView = (android.widget.ImageView) view3;
        int value3 = f.m9;
        android.view.View view4 = view.findViewById(value3);
        android.widget.TextView textView = (android.widget.TextView) view4;
        int value4 = l.o0;
        textView.setText(value4);
        int value5 = f.n1;
        android.view.View view5 = view.findViewById(value5);
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment = this.i;
        a item2 = new a(adBlockingFragment);
        view5.setOnClickListener((android.view.View.OnClickListener) item2);
        boolean flag = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment2 = this.i;
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b$a$a item3 = new com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b$a$a(adBlockingFragment2, imageView);
        constructITS.w(flag, (kotlin.jvm.functions.Function1) item3);
        int value6 = l.t0;
        constructITS.setSwitchTalkback(value6);
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment3 = this.i;
        kotlin.jvm.internal.p.d((Object) imageView);
        boolean flag2 = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.G(adBlockingFragment3, imageView, flag2);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.b(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
