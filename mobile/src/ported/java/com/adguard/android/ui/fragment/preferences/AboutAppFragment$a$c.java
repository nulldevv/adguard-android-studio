package com.adguard.android.ui.fragment.preferences;

/** AboutAppFragment.kt */
public final class AboutAppFragment$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;

    public AboutAppFragment$a$c(String text, String text2) {
        super(1);
        this.e = text;
        this.i = text2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.AboutAppFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = com.adguard.android.ui.fragment.preferences.AboutAppFragment$a.j(it);
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = com.adguard.android.ui.fragment.preferences.AboutAppFragment$a.i(it);
        String text4 = this.i;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.AboutAppFragment$a item = (com.adguard.android.ui.fragment.preferences.AboutAppFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
