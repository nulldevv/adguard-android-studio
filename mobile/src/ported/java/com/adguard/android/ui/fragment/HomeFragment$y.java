package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final androidx.fragment.app.FragmentActivity i;

    public HomeFragment$y(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = homeFragment;
        this.i = fragmentActivity;
    }

    public final void a(t7.a queueElementDoneHandler) {
        kotlin.jvm.internal.p.g((Object) queueElementDoneHandler, "queueElementDoneHandler");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        com.adguard.android.ui.fragment.HomeFragment$y$a item = new com.adguard.android.ui.fragment.HomeFragment$y$a(homeFragment);
        com.adguard.android.ui.fragment.HomeFragment$y$b item2 = new com.adguard.android.ui.fragment.HomeFragment$y$b(queueElementDoneHandler);
        b2.v.c((b2.s) homeFragment, (android.app.Activity) fragmentActivity, (android.view.View) null, (t7.a) item, (t7.a) item2, 2, (Object) null);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
