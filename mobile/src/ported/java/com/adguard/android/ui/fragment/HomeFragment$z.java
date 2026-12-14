package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$z extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.HomeFragment i;
    public final I2.G$i j;

    public HomeFragment$z(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment, I2.G$i item) {
        super(1);
        this.e = fragmentActivity;
        this.i = homeFragment;
        this.j = item;
    }

    public final void a(t7.a queueElementDoneHandler) {
        kotlin.jvm.internal.p.g((Object) queueElementDoneHandler, "queueElementDoneHandler");
        b2.a item = b2.a.a;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        b2.a$a$a item2 = b2.a$a$a.e;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.i;
        com.adguard.android.ui.fragment.HomeFragment$z$a item3 = new com.adguard.android.ui.fragment.HomeFragment$z$a(homeFragment, fragmentActivity);
        com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.i;
        I2.G$i item4 = this.j;
        com.adguard.android.ui.fragment.HomeFragment$z$b item5 = new com.adguard.android.ui.fragment.HomeFragment$z$b(homeFragment2, item4, queueElementDoneHandler);
        item.d((android.app.Activity) fragmentActivity, (b2.a$a) item2, (android.view.View) null, (t7.a) item3, (t7.a) item5);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
