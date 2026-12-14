package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.j$c e;

    public ApplySettingsFragment$a$b(I2.j$c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.ApplySettingsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        I2.j$c item = it.i();
        Class type = item.getClass();
        I2.j$c item2 = this.e;
        Class type2 = item2.getClass();
        if (type != type2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.ApplySettingsFragment$a item = (com.adguard.android.ui.fragment.ApplySettingsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
