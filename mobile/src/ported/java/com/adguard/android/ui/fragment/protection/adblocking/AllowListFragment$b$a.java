package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final C5.a e;
    public final C5.a i;
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment j;
    public final X4.a k;
    public final kotlin.jvm.functions.Function2 l;

    public AllowListFragment$b$a(C5.a item, C5.a item2, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment, X4.a item3, kotlin.jvm.functions.Function2 function2) {
        super(3);
        this.e = item;
        this.i = item2;
        this.j = allowListFragment;
        this.k = item3;
        this.l = function2;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        C5.a item3 = this.e;
        Object object = item3.a();
        String text = (String) object;
        view.setMiddleTitle(text);
        view.setMiddleTitleSingleLine(true);
        C5.a item4 = this.i;
        Object object2 = item4.a();
        Boolean item5 = (Boolean) object2;
        boolean flag = item5.booleanValue();
        C5.a item6 = this.i;
        kotlin.jvm.functions.Function2 function2 = this.l;
        C5.a item7 = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$a$a item8 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$a$a(item6, function2, item7);
        view.t(flag, (kotlin.jvm.functions.Function1) item8);
        C5.a item9 = this.e;
        Object object3 = item9.a();
        String text2 = (String) object3;
        view.setCompoundButtonTalkback(text2);
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.j;
        I2.g item10 = com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.H(allowListFragment);
        C5.a item11 = this.e;
        Object object4 = item11.a();
        String text3 = (String) object4;
        X4.a item12 = this.k;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$a$b item13 = new com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$a$b(view, item12);
        item10.q(text3, (kotlin.jvm.functions.Function1) item13);
        X4.a item14 = this.k;
        X4.b.e((p5.b) view, item14);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI constructCITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCITI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructCITI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
