package com.adguard.android.ui.fragment.preferences;
import e7.E;
import e.f;
import L4.e;
import I2.P$a;

/** PreferencesFragment.kt */
public final class PreferencesFragment$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;
    public final android.view.View i;
    public final P$a j;

    public PreferencesFragment$x(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, android.view.View view, P$a item) {
        super(1);
        this.e = preferencesFragment;
        this.i = view;
        this.j = item;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        int value = f.A3;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$a item2 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$a(preferencesFragment);
        item.c(value, (kotlin.jvm.functions.Function1) item2);
        int value2 = f.Z5;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment2 = this.e;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$b item3 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$b(preferencesFragment2);
        item.c(value2, (kotlin.jvm.functions.Function1) item3);
        int value3 = f.M8;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment3 = this.e;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$c item4 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$c(preferencesFragment3);
        item.c(value3, (kotlin.jvm.functions.Function1) item4);
        int value4 = f.p2;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment4 = this.e;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d item5 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d(preferencesFragment4);
        item.c(value4, (kotlin.jvm.functions.Function1) item5);
        int value5 = f.m8;
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment5 = this.e;
        P$a item6 = this.j;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$e item7 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$e(view, preferencesFragment5, item6);
        item.c(value5, (kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
