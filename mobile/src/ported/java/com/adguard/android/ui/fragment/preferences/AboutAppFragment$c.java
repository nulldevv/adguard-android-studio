package com.adguard.android.ui.fragment.preferences;

/** AboutAppFragment.kt */
public final class AboutAppFragment$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public AboutAppFragment$c(Object object) {
        super(2, object, com.adguard.android.ui.fragment.preferences.AboutAppFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
    }

    public final void b(int value, android.os.Bundle bundle) {
        Object object = this.receiver;
        com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment = (com.adguard.android.ui.fragment.preferences.AboutAppFragment) object;
        com.adguard.android.ui.fragment.preferences.AboutAppFragment.F(aboutAppFragment, value, bundle);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.b(value, bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
