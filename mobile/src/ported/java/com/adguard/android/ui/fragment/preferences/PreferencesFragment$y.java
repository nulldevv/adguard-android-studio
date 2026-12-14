package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment i;

    public PreferencesFragment$y(C5.b item, com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment) {
        super(1);
        this.e = item;
        this.i = preferencesFragment;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.e;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.i;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$y$a item3 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$y$a(item2, preferencesFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$y$b item4 = com.adguard.android.ui.fragment.preferences.PreferencesFragment$y$b.e;
        ((N4.a) item).q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
