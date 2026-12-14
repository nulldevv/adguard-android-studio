package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final java.util.List i;
    public final android.view.View j;
    public final boolean k;
    public final com.adguard.android.ui.fragment.HomeFragment$h l;

    public HomeFragment$h$b(com.adguard.android.ui.fragment.HomeFragment homeFragment, java.util.List list, android.view.View view, boolean flag, com.adguard.android.ui.fragment.HomeFragment$h item) {
        super(1);
        this.e = homeFragment;
        this.i = list;
        this.j = view;
        this.k = flag;
        this.l = item;
    }

    public final void a(t7.a queueElementDoneHandler) {
        kotlin.jvm.internal.p.g((Object) queueElementDoneHandler, "queueElementDoneHandler");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) homeFragment).getActivity();
        C5.c item = new C5.c((Object) fragmentActivity);
        com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.e;
        D1.h item2 = com.adguard.android.ui.fragment.HomeFragment.D(homeFragment2);
        String text = item2.i();
        com.adguard.android.ui.fragment.HomeFragment homeFragment3 = this.e;
        p0.a item3 = com.adguard.android.ui.fragment.HomeFragment.F(homeFragment3);
        com.adguard.android.ui.fragment.HomeFragment homeFragment4 = this.e;
        java.util.List list = this.i;
        android.view.View view = this.j;
        boolean flag = this.k;
        com.adguard.android.ui.fragment.HomeFragment$h item4 = this.l;
        com.adguard.android.ui.fragment.HomeFragment$h$b$a item5 = new com.adguard.android.ui.fragment.HomeFragment$h$b$a(homeFragment4, list, flag, item4);
        u2.g.f((u2.f) homeFragment4, item, list, text, item3, view, (t7.a) null, queueElementDoneHandler, (t7.a) item5, 32, (Object) null);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
