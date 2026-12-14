package com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt */
public final class AppLanguageFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final int i;
    public final boolean j;

    public AppLanguageFragment$b$c(String text, int value, boolean flag) {
        super(1);
        this.e = text;
        this.i = value;
        this.j = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        int value = this.i;
        int value2 = it.k();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = this.j;
        boolean flag3 = com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b.i(it);
        if (flag2 != flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b item = (com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
