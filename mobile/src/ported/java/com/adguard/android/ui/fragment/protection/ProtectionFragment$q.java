package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS e;
    public final com.adguard.android.ui.fragment.protection.ProtectionFragment i;
    public final String j;

    public ProtectionFragment$q(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS, com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment, String text) {
        super(1);
        this.e = constructITDS;
        this.i = protectionFragment;
        this.j = text;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = this.e;
        constructITDS.setCheckedQuietly(false);
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment = this.i;
        String text = this.j;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS2 = this.e;
        com.adguard.android.ui.fragment.protection.ProtectionFragment.L(protectionFragment, text, (android.view.View) constructITDS2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
