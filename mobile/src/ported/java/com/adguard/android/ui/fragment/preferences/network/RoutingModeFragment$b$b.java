package com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt */
public final class RoutingModeFragment$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final int i;

    public RoutingModeFragment$b$b(boolean flag, int value) {
        super(1);
        this.e = flag;
        this.i = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        boolean flag2 = it.i();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        int value = this.i;
        int value2 = it.j();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b item = (com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
