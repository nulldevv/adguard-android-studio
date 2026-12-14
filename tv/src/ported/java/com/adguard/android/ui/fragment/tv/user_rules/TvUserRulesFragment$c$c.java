package com.adguard.android.ui.fragment.tv.user_rules;

/** TvUserRulesFragment.kt */
public final class TvUserRulesFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final boolean i;

    public TvUserRulesFragment$c$c(String text, boolean flag) {
        super(1);
        this.e = text;
        this.i = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        String text = it.h();
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = it.g();
        boolean flag3 = this.i;
        if (flag2 != flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c item = (com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
