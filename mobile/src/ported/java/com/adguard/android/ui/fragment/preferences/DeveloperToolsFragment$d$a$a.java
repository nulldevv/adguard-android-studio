package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function2 e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS i;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment j;

    public DeveloperToolsFragment$d$a$a(kotlin.jvm.functions.Function2 function2, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(1);
        this.e = function2;
        this.i = constructITDS;
        this.j = developerToolsFragment;
    }

    public final void a(boolean flag) {
        kotlin.jvm.functions.Function2 function2 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = this.i;
        Boolean item = Boolean.valueOf(flag);
        function2.invoke((Object) constructITDS, (Object) item);
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.j;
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
