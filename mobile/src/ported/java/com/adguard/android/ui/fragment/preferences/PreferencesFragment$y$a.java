package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$y$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment i;

    public PreferencesFragment$y$a(C5.b item, com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment) {
        super(1);
        this.e = item;
        this.i = preferencesFragment;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "$this$entities");
        C5.b item = this.e;
        Object object = item.a();
        R2.c$b item2 = (R2.c$b) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.i;
            java.util.List list2 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.M(preferencesFragment, item2);
            boolean flag = ((java.util.Collection) list2).isEmpty();
            if (!flag) {
                list.addAll((java.util.Collection) list2);
                return;
            }
            com.adguard.android.ui.fragment.preferences.PreferencesFragment$c item3 = new com.adguard.android.ui.fragment.preferences.PreferencesFragment$c();
            java.util.List list3 = f7.q.e((Object) item3);
            list.addAll((java.util.Collection) list3);
            return;
        }
    }
}
