package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$c$a extends kotlin.jvm.internal.r implements B6.o {
    public final L2.a e;
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment i;
    public final y4.a j;
    public final boolean k;

    public TvDialogDnsServersListFragment$c$a(L2.a item, com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, y4.a item2, boolean flag) {
        super(3);
        this.e = item;
        this.i = tvDialogDnsServersListFragment;
        this.j = item2;
        this.k = flag;
    }

    public static boolean a(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, L3.v$a item, android.view.View view, int value, android.view.KeyEvent keyEvent) {
        return com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$a.c(tvDialogDnsServersListFragment, item, view, value, keyEvent);
    }

    public static final boolean c(com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment, L3.v$a item, android.view.View view, int value, android.view.KeyEvent keyEvent) {
        kotlin.jvm.internal.p.f((Object) tvDialogDnsServersListFragment, "this$0");
        kotlin.jvm.internal.p.f((Object) item, "$this_null");
        if (value != 20) {
            return false;
        }
        int value2 = keyEvent.getAction();
        if (value2 != 0) {
            return false;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.w(tvDialogDnsServersListFragment);
        if (recyclerView == null) {
            return false;
        }
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return false;
        }
        int value3 = item.a();
        int value4 = (value3 + 1);
        layoutManager.scrollToPosition(value4);
        return false;
    }

    public final void b(L3.v$a item, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR view, L3.n$b item2) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) view, "view");
        kotlin.jvm.internal.p.f((Object) item2, "<anonymous parameter 1>");
        L2.a item3 = this.e;
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.i;
        B4.f item4 = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.u(tvDialogDnsServersListFragment);
        String text = item3.e(item4);
        view.setMiddleTitle(text);
        L2.a item5 = this.e;
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment2 = this.i;
        B4.f item6 = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.u(tvDialogDnsServersListFragment2);
        String text2 = item5.d(item6);
        view.setMiddleSummary(text2);
        y4.a item7 = this.j;
        Object object = item7.a();
        Boolean item8 = (Boolean) object;
        boolean flag = item8.booleanValue();
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment3 = this.i;
        L2.a item9 = this.e;
        y4.a item10 = this.j;
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$a$a item11 = new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$a$a(tvDialogDnsServersListFragment3, item9, item10);
        view.m(flag, (kotlin.jvm.functions.Function1) item11);
        L2.a item12 = this.e;
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment4 = this.i;
        B4.f item13 = com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.u(tvDialogDnsServersListFragment4);
        String text3 = item12.e(item13);
        view.setCompoundButtonTalkback(text3);
        boolean flag2 = this.k;
        if (!flag2) {
            ((android.view.View) view).setOnKeyListener((android.view.View.OnKeyListener) null);
            return;
        }
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment5 = this.i;
        G1.u item14 = new G1.u(tvDialogDnsServersListFragment5, item);
        ((android.view.View) view).setOnKeyListener((android.view.View.OnKeyListener) item14);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        L3.v$a item = (L3.v$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR tvConstructITR = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR) object2;
        L3.n$b item2 = (L3.n$b) object3;
        this.b(item, tvConstructITR, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
