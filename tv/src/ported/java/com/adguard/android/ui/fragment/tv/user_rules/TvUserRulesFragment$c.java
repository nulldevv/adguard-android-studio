package com.adguard.android.ui.fragment.tv.user_rules;

/** TvUserRulesFragment.kt */
public final class TvUserRulesFragment$c extends N1.b {
    public final String g;
    public final boolean h;
    public final com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment i;

    public TvUserRulesFragment$c(com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment tvUserRulesFragment, c2.a type, String rule, boolean flag) {
        super((B6.o) new com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$a(rule, flag, tvUserRulesFragment, type), (B6.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$b(rule), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$c(rule, flag), 2, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) type, "type");
        kotlin.jvm.internal.p.f((Object) rule, "rule");
        this.i = tvUserRulesFragment;
        this.g = rule;
        this.h = flag;
    }

    public final boolean g() {
        return this.h;
    }

    public final String h() {
        return this.g;
    }
}
