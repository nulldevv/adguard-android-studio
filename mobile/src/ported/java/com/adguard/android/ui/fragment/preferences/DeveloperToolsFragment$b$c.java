package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.LogLevel e;

    public DeveloperToolsFragment$b$c(com.adguard.android.storage.LogLevel logLevel) {
        super(1);
        this.e = logLevel;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.storage.LogLevel logLevel = it.i();
        com.adguard.android.storage.LogLevel logLevel2 = this.e;
        if (logLevel != logLevel2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b item = (com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
