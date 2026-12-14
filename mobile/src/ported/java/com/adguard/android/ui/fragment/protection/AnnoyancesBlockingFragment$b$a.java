package com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt */
public final class AnnoyancesBlockingFragment$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a e;
    public final X4.a i;
    public final C5.a j;
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment k;

    public AnnoyancesBlockingFragment$b$a(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item, X4.a item2, C5.a item3, com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment) {
        super(3);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = annoyancesBlockingFragment;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item3 = this.e;
        int value = item3.e();
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item4 = this.e;
        int value2 = item4.c();
        view.v(value, value2);
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item5 = this.e;
        int value3 = item5.e();
        view.setSwitchTalkback(value3);
        X4.a item6 = this.i;
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item7 = this.e;
        int value4 = item7.a();
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item8 = this.e;
        int value5 = item8.d();
        X4.b.i((p5.a) view, item6, value4, value5);
        X4.a item9 = this.i;
        X4.b.h((p5.m) view, item9);
        C5.a item10 = this.j;
        Object object = item10.a();
        Boolean item11 = (Boolean) object;
        boolean flag = item11.booleanValue();
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment = this.k;
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a item12 = this.e;
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$a$a item13 = new com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$a$a(annoyancesBlockingFragment, item12);
        view.w(flag, (kotlin.jvm.functions.Function1) item13);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructITS, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
