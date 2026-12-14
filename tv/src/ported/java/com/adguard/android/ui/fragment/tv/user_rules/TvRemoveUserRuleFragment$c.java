package com.adguard.android.ui.fragment.tv.user_rules;

/** TvRemoveUserRuleFragment.kt */
public final class TvRemoveUserRuleFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment e;
    public final android.view.View i;
    public final c2.a j;

    public TvRemoveUserRuleFragment$c(com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment, android.view.View view, c2.a item) {
        super(1);
        this.e = tvRemoveUserRuleFragment;
        this.i = view;
        this.j = item;
    }

    public final void a(y4.b configurationHolder) {
        kotlin.jvm.internal.p.f((Object) configurationHolder, "configurationHolder");
        Object object = configurationHolder.a();
        b2.C$a item = (b2.C$a) object;
        if (item == null) {
            com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment = this.e;
            L3.o item2 = com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.t(tvRemoveUserRuleFragment);
            if (item2 == null) {
                com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment2 = this.e;
                android.view.View view = this.i;
                c2.a item3 = this.j;
                L3.o item4 = com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.w(tvRemoveUserRuleFragment2, view, configurationHolder, item3);
                com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.v(tvRemoveUserRuleFragment2, item4);
                return;
            }
            item2.a();
            return;
        }
        java.util.List list = item.a();
        if (list == null) {
            com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment3 = this.e;
            L3.o item5 = com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.t(tvRemoveUserRuleFragment3);
            if (item5 == null) {
                com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment4 = this.e;
                android.view.View view2 = this.i;
                c2.a item6 = this.j;
                L3.o item7 = com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.w(tvRemoveUserRuleFragment4, view2, configurationHolder, item6);
                com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.v(tvRemoveUserRuleFragment4, item7);
                return;
            }
            item5.a();
            return;
        }
        boolean flag = list.isEmpty();
        if (flag != true) {
            com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment5 = this.e;
            L3.o item8 = com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.t(tvRemoveUserRuleFragment5);
            if (item8 == null) {
                com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment6 = this.e;
                android.view.View view3 = this.i;
                c2.a item9 = this.j;
                L3.o item10 = com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.w(tvRemoveUserRuleFragment6, view3, configurationHolder, item9);
                com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.v(tvRemoveUserRuleFragment6, item10);
                return;
            }
            item8.a();
            return;
        }
        com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment tvRemoveUserRuleFragment7 = this.e;
        com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.s(tvRemoveUserRuleFragment7);
    }

    public Object invoke(Object object) {
        y4.b item = (y4.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
