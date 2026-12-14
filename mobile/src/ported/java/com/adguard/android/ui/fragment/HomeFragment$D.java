package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$D extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final android.view.View i;
    public final com.adguard.android.ui.fragment.HomeFragment j;

    public HomeFragment$D(androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view, com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(1);
        this.e = fragmentActivity;
        this.i = view;
        this.j = homeFragment;
    }

    public final void a(t7.a queueElementDoneHandler) {
        kotlin.jvm.internal.p.g((Object) queueElementDoneHandler, "queueElementDoneHandler");
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.j;
        com.adguard.android.ui.fragment.HomeFragment$D$a item = new com.adguard.android.ui.fragment.HomeFragment$D$a(homeFragment, queueElementDoneHandler);
        C4.i.b((android.app.Activity) fragmentActivity, "HTTPS filtering is disabled", (y4.f) null, view, (kotlin.jvm.functions.Function1) item, 4, (Object) null);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
