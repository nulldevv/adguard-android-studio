package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$z$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;
    public final I2.P$a i;
    public final androidx.fragment.app.FragmentActivity j;

    public PreferencesFragment$z$a(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, I2.P$a item, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = preferencesFragment;
        this.i = item;
        this.j = fragmentActivity;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        I2.P$a item2 = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a$a item3 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a$a(preferencesFragment, item2, fragmentActivity);
        item.m((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
