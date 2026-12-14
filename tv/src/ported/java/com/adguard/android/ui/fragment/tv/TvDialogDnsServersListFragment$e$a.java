package com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt */
public final class TvDialogDnsServersListFragment$e$a extends kotlin.jvm.internal.r implements B6.o {
    public final y4.a e;
    public final L2.b i;
    public final y4.a j;
    public final com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment k;

    public TvDialogDnsServersListFragment$e$a(y4.a item, L2.b item2, y4.a item3, com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment) {
        super(3);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = tvDialogDnsServersListFragment;
    }

    public final void a(L3.v$a item, com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR view, L3.n$b item2) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) view, "view");
        kotlin.jvm.internal.p.f((Object) item2, "<anonymous parameter 1>");
        y4.a item3 = this.e;
        Object object = item3.a();
        Boolean item4 = (Boolean) object;
        boolean flag = item4.booleanValue();
        if (!flag) {
            L2.b item5 = this.i;
            String text = item5.b();
            view.setMiddleTitle(text);
            L2.b item6 = this.i;
            java.util.List list = item6.d();
            if (list == null) {
                view.setMiddleSummary("");
                y4.a item7 = this.j;
                Object object2 = item7.a();
                Boolean item8 = (Boolean) object2;
                boolean flag2 = item8.booleanValue();
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.k;
                L2.b item9 = this.i;
                y4.a item10 = this.j;
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a item11 = new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a(tvDialogDnsServersListFragment, item9, item10);
                view.m(flag2, (kotlin.jvm.functions.Function1) item11);
                L2.b item12 = this.i;
                String text2 = item12.b();
                view.setCompoundButtonTalkback(text2);
                return;
            }
            String text3 = n6.q.v0((Iterable) list, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
            if (text3 != null) {
                view.setMiddleSummary(text3);
                y4.a item13 = this.j;
                Object object3 = item13.a();
                Boolean item14 = (Boolean) object3;
                boolean flag3 = item14.booleanValue();
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment2 = this.k;
                L2.b item15 = this.i;
                y4.a item16 = this.j;
                com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a item17 = new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a(tvDialogDnsServersListFragment2, item15, item16);
                view.m(flag3, (kotlin.jvm.functions.Function1) item17);
                L2.b item18 = this.i;
                String text4 = item18.b();
                view.setCompoundButtonTalkback(text4);
                return;
            }
            view.setMiddleSummary("");
            y4.a item19 = this.j;
            Object object4 = item19.a();
            Boolean item20 = (Boolean) object4;
            boolean flag4 = item20.booleanValue();
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment3 = this.k;
            L2.b item21 = this.i;
            y4.a item22 = this.j;
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a item23 = new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a(tvDialogDnsServersListFragment3, item21, item22);
            view.m(flag4, (kotlin.jvm.functions.Function1) item23);
            L2.b item24 = this.i;
            String text5 = item24.b();
            view.setCompoundButtonTalkback(text5);
            return;
        }
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment4 = this.k;
        y4.a item25 = this.e;
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$b item26 = new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$b((android.view.View) view, view, tvDialogDnsServersListFragment4, item25);
        androidx.core.view.OneShotPreDrawListener.add((android.view.View) view, (Runnable) item26);
        L2.b item27 = this.i;
        String text6 = item27.b();
        view.setMiddleTitle(text6);
        L2.b item28 = this.i;
        java.util.List list2 = item28.d();
        if (list2 == null) {
            view.setMiddleSummary("");
            y4.a item29 = this.j;
            Object object5 = item29.a();
            Boolean item30 = (Boolean) object5;
            boolean flag5 = item30.booleanValue();
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment5 = this.k;
            L2.b item31 = this.i;
            y4.a item32 = this.j;
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a item33 = new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a(tvDialogDnsServersListFragment5, item31, item32);
            view.m(flag5, (kotlin.jvm.functions.Function1) item33);
            L2.b item34 = this.i;
            String text7 = item34.b();
            view.setCompoundButtonTalkback(text7);
            return;
        }
        String text8 = n6.q.v0((Iterable) list2, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        if (text8 != null) {
            view.setMiddleSummary(text8);
            y4.a item35 = this.j;
            Object object6 = item35.a();
            Boolean item36 = (Boolean) object6;
            boolean flag6 = item36.booleanValue();
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment6 = this.k;
            L2.b item37 = this.i;
            y4.a item38 = this.j;
            com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a item39 = new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a(tvDialogDnsServersListFragment6, item37, item38);
            view.m(flag6, (kotlin.jvm.functions.Function1) item39);
            L2.b item40 = this.i;
            String text9 = item40.b();
            view.setCompoundButtonTalkback(text9);
            return;
        }
        view.setMiddleSummary("");
        y4.a item41 = this.j;
        Object object7 = item41.a();
        Boolean item42 = (Boolean) object7;
        boolean flag7 = item42.booleanValue();
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment tvDialogDnsServersListFragment7 = this.k;
        L2.b item43 = this.i;
        y4.a item44 = this.j;
        com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a item45 = new com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a(tvDialogDnsServersListFragment7, item43, item44);
        view.m(flag7, (kotlin.jvm.functions.Function1) item45);
        L2.b item46 = this.i;
        String text10 = item46.b();
        view.setCompoundButtonTalkback(text10);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        L3.v$a item = (L3.v$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR tvConstructITR = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR) object2;
        L3.n$b item2 = (L3.n$b) object3;
        this.a(item, tvConstructITR, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
