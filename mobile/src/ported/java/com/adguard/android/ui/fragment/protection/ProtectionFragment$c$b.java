package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.ProtectionFragment e;

    public ProtectionFragment$c$b(com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment) {
        super(1);
        this.e = protectionFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment = this.e;
        I2.U item = com.adguard.android.ui.fragment.protection.ProtectionFragment.H(protectionFragment);
        item.A(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
