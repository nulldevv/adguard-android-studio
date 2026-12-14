package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$H extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.HomeFragment i;
    public final I2.G$i$c j;

    public HomeFragment$H(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment, I2.G$i$c item) {
        super(1);
        this.e = fragmentActivity;
        this.i = homeFragment;
        this.j = item;
    }

    public final void a(t7.a queueElementDoneHandler) {
        kotlin.jvm.internal.p.g((Object) queueElementDoneHandler, "queueElementDoneHandler");
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.i;
        I2.G$i$c item = this.j;
        com.adguard.android.ui.fragment.HomeFragment$H$a item2 = new com.adguard.android.ui.fragment.HomeFragment$H$a(homeFragment, fragmentActivity, item, queueElementDoneHandler);
        C4.c.b((android.app.Activity) fragmentActivity, "AdGuard is up and running after enabling protection for the first time", (y4.f) null, (android.view.View) null, (kotlin.jvm.functions.Function1) item2, 4, (Object) null);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
