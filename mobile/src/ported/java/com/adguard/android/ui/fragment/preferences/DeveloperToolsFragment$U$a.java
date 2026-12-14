package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$U$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment i;

    public DeveloperToolsFragment$U$a(C5.b item, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(1);
        this.e = item;
        this.i = developerToolsFragment;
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
        I2.s$b item2 = (I2.s$b) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.i;
            java.util.List list2 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.B(developerToolsFragment, item2);
            list.addAll((java.util.Collection) list2);
            return;
        }
    }
}
