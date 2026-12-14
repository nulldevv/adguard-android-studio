package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public DeveloperToolsFragment$d$c(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it.i();
        boolean flag2 = this.e;
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d item = (com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
