package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$j$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.protection.ProtectionFragment e;

    public ProtectionFragment$j$j(com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment) {
        super(2);
        this.e = protectionFragment;
    }

    public final void a(int value, android.os.Bundle bundle) {
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment = this.e;
        com.adguard.android.ui.fragment.protection.ProtectionFragment.I(protectionFragment, value, bundle);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.a(value, bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
