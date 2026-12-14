package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$b extends N4.o {
    public final I2.f$c g;
    public final C5.a h;
    public final com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment i;

    public AddFilterRuleFragment$b(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment, I2.f$c item, C5.a enabled) {
        super((t7.o) new com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$a(addFilterRuleFragment, item, enabled), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$b(item), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b$c(enabled), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) item, "item");
        kotlin.jvm.internal.p.g((Object) enabled, "enabled");
        this.i = addFilterRuleFragment;
        this.g = item;
        this.h = enabled;
    }

    public static final C5.a i(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b item) {
        return item.h;
    }

    public static final I2.f$c j(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$b item) {
        return item.g;
    }
}
