package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;

    public PreferencesFragment$d$c(String text, String text2) {
        super(1);
        this.e = text;
        this.i = text2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.PreferencesFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.k();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = this.i;
        String text4 = it.j();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$d item = (com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
