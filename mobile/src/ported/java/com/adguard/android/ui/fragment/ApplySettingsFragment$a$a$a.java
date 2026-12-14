package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.ApplySettingsFragment e;
    public final I2.j$c i;

    public ApplySettingsFragment$a$a$a(com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment, I2.j$c item) {
        super(1);
        this.e = applySettingsFragment;
        this.i = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.ApplySettingsFragment applySettingsFragment = this.e;
        I2.j item = com.adguard.android.ui.fragment.ApplySettingsFragment.F(applySettingsFragment);
        I2.j$c item2 = this.i;
        item.q(item2, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
