package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$h$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final androidx.fragment.app.FragmentActivity i;
    public final android.view.View j;

    public HomeFragment$h$m(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view) {
        super(1);
        this.e = homeFragment;
        this.i = fragmentActivity;
        this.j = view;
    }

    public final void a(t7.a queueElementDoneHandler) {
        kotlin.jvm.internal.p.g((Object) queueElementDoneHandler, "queueElementDoneHandler");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        android.view.View view = this.j;
        com.adguard.android.ui.fragment.HomeFragment$h$m$a item = new com.adguard.android.ui.fragment.HomeFragment$h$m$a(queueElementDoneHandler);
        B2.b.b((B2.a) homeFragment, (android.app.Activity) fragmentActivity, view, 0, 0, 0, (t7.a) item, 28, (Object) null);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
