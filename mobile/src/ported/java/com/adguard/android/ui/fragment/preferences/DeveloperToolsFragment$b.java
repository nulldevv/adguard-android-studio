package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$b extends N4.v {
    public final int g;
    public final com.adguard.android.storage.LogLevel h;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment i;

    public DeveloperToolsFragment$b(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment, int value, com.adguard.android.storage.LogLevel logLevel, kotlin.jvm.functions.Function1 payload) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b$a(value, developerToolsFragment, logLevel, payload), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b$c(logLevel), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) logLevel, "logLevel");
        kotlin.jvm.internal.p.g((Object) payload, "payload");
        this.i = developerToolsFragment;
        this.g = value;
        this.h = logLevel;
    }

    public final com.adguard.android.storage.LogLevel i() {
        return this.h;
    }
}
