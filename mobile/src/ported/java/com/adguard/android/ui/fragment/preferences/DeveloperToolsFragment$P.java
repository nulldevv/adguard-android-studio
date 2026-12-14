package com.adguard.android.ui.fragment.preferences;
import h5.a;
import e7.E;
import e.f;
import N4.Q;
import C5.b;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$P extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment e;
    public final android.view.View i;

    public DeveloperToolsFragment$P(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment, android.view.View view) {
        super(1);
        this.e = developerToolsFragment;
        this.i = view;
    }

    public final void a(b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.e;
        Q item = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.C(developerToolsFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment2 = this.e;
            android.view.View view = this.i;
            Q item2 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.K(developerToolsFragment2, view, it);
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.J(developerToolsFragment2, item2);
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment3 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.F(developerToolsFragment3);
            if (recyclerView == null) {
                return;
            }
            android.view.View view2 = this.i;
            a item3 = a.a;
            int value = f.x7;
            android.view.View view3 = view2.findViewById(value);
            kotlin.jvm.internal.p.f((Object) view3, "findViewById(...)");
            a.p(item3, view3, (android.view.View) recyclerView, (t7.a) null, 4, (Object) null);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
