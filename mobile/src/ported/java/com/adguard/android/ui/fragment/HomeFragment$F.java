package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$F extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final com.adguard.android.ui.fragment.HomeFragment i;
    public final I2.G$i$a$c j;

    public HomeFragment$F(androidx.fragment.app.FragmentActivity fragmentActivity, com.adguard.android.ui.fragment.HomeFragment homeFragment, I2.G$i$a$c item) {
        super(1);
        this.e = fragmentActivity;
        this.i = homeFragment;
        this.j = item;
    }

    public final void a(t7.a queueElementDoneHandler) {
        kotlin.jvm.internal.p.g((Object) queueElementDoneHandler, "queueElementDoneHandler");
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.i;
        I2.G$i$a$c item = this.j;
        com.adguard.android.ui.fragment.HomeFragment$F$a item2 = new com.adguard.android.ui.fragment.HomeFragment$F$a(homeFragment, item, queueElementDoneHandler);
        C4.c.b((android.app.Activity) fragmentActivity, "Protection was doubled", (y4.f) null, (android.view.View) null, (kotlin.jvm.functions.Function1) item2, 4, (Object) null);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
