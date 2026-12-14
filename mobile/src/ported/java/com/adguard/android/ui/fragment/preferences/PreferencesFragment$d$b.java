package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public PreferencesFragment$d$b(String text) {
        super(1);
        this.e = text;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.PreferencesFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.i();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$d item = (com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
