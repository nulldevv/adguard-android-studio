package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt */
public final class LowLevelPreferencesBlockingModeDetailsFragment$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final CharSequence e;
    public final CharSequence i;

    public LowLevelPreferencesBlockingModeDetailsFragment$c$c(CharSequence charSequence, CharSequence charSequence2) {
        super(1);
        this.e = charSequence;
        this.i = charSequence2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        CharSequence charSequence = this.e;
        CharSequence charSequence2 = it.i();
        boolean flag = kotlin.jvm.internal.p.b((Object) charSequence, (Object) charSequence2);
        if (flag) {
            return Boolean.valueOf(true);
        }
        CharSequence charSequence3 = this.i;
        CharSequence charSequence4 = it.j();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) charSequence3, (Object) charSequence4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c item = (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
