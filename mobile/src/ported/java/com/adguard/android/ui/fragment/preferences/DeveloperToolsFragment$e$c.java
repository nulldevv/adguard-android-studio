package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public DeveloperToolsFragment$e$c(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it.i();
        boolean flag2 = this.e;
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e item = (com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
