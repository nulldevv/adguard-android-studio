package com.adguard.android.ui.fragment.tv.user_rules;

/** TvUserRulesFragment.kt */
public final class TvUserRulesFragment$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment e;
    public final String i;
    public final c2.a j;

    public TvUserRulesFragment$c$a$a(com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment, String text, c2.a item) {
        super(1);
        this.e = tvUserRulesFragment;
        this.i = text;
        this.j = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment = this.e;
        b2.G item = com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.y(tvUserRulesFragment);
        String text = this.i;
        c2.a item2 = this.j;
        item.i(text, flag, item2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
