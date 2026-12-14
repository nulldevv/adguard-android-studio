package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$p extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public PreferencesFragment$p(Object object) {
        super(1, object, com.adguard.android.ui.fragment.preferences.PreferencesFragment$b.class, "onKeyboardHeightChanged", "onKeyboardHeightChanged(I)V", 0);
    }

    public final void b(int value) {
        Object object = this.receiver;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$b item = (com.adguard.android.ui.fragment.preferences.PreferencesFragment$b) object;
        item.b(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.b(value);
        e7.E item = e7.E.a;
        return item;
    }
}
