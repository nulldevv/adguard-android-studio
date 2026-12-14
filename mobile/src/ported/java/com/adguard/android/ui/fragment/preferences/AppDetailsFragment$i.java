package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final com.adguard.android.ui.fragment.preferences.AppDetailsFragment i;

    public AppDetailsFragment$i(kotlin.jvm.functions.Function1 function1, com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment) {
        super(1);
        this.e = function1;
        this.i = appDetailsFragment;
    }

    public final void a(boolean flag) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Boolean item = Boolean.valueOf(flag);
        function1.invoke((Object) item);
        com.adguard.android.ui.fragment.preferences.AppDetailsFragment appDetailsFragment = this.i;
        I2.i item2 = com.adguard.android.ui.fragment.preferences.AppDetailsFragment.I(appDetailsFragment);
        item2.z(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
