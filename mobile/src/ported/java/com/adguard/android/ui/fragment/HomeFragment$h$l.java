package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$h$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final androidx.fragment.app.FragmentActivity i;
    public final android.view.View j;
    public final String k;
    public final com.adguard.android.ui.fragment.HomeFragment$h l;

    public HomeFragment$h$l(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.fragment.app.FragmentActivity fragmentActivity, android.view.View view, String text, com.adguard.android.ui.fragment.HomeFragment$h item) {
        super(1);
        this.e = homeFragment;
        this.i = fragmentActivity;
        this.j = view;
        this.k = text;
        this.l = item;
    }

    public final void a(t7.a queueElementDoneHandler) {
        kotlin.jvm.internal.p.g((Object) queueElementDoneHandler, "queueElementDoneHandler");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        android.view.View view = this.j;
        String text = this.k;
        com.adguard.android.ui.fragment.HomeFragment$h item = this.l;
        com.adguard.android.ui.fragment.HomeFragment$h$l$a item2 = new com.adguard.android.ui.fragment.HomeFragment$h$l$a(item, view);
        com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.e;
        com.adguard.android.ui.fragment.HomeFragment$h$l$b item3 = new com.adguard.android.ui.fragment.HomeFragment$h$l$b(homeFragment2);
        com.adguard.android.ui.fragment.HomeFragment$h$l$c item4 = new com.adguard.android.ui.fragment.HomeFragment$h$l$c(queueElementDoneHandler);
        B2.b.c((B2.a) homeFragment, (android.app.Activity) fragmentActivity, view, text, (t7.a) item2, (t7.a) item3, (t7.a) item4);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
