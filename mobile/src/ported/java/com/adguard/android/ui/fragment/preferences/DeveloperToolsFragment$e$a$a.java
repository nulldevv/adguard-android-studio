package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment i;

    public DeveloperToolsFragment$e$a$a(kotlin.jvm.functions.Function1 function1, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(1);
        this.e = function1;
        this.i = developerToolsFragment;
    }

    public final void a(boolean flag) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Boolean item = Boolean.valueOf(flag);
        function1.invoke((Object) item);
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.i;
        N4.Q item2 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.C(developerToolsFragment);
        if (item2 == null) {
            return;
        }
        item2.a();
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
