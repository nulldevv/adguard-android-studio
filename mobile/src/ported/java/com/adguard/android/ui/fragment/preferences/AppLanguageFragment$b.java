package com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt */
public final class AppLanguageFragment$b extends N4.y {
    public final String g;
    public final int h;
    public final J2.a$a i;
    public final boolean j;
    public final com.adguard.android.ui.fragment.preferences.AppLanguageFragment k;

    public AppLanguageFragment$b(com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment, String languageCode, int value, J2.a$a configuration, boolean flag) {
        super((t7.o) new com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a(languageCode, configuration, appLanguageFragment, value, flag), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$c(languageCode, value, flag), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) languageCode, "languageCode");
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        this.k = appLanguageFragment;
        this.g = languageCode;
        this.h = value;
        this.i = configuration;
        this.j = flag;
    }

    public static final boolean i(com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b item) {
        return item.j;
    }

    public final String j() {
        return this.g;
    }

    public final int k() {
        return this.h;
    }
}
