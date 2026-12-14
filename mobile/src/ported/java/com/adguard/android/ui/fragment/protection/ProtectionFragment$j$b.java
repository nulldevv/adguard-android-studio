package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$j$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.U$b e;
    public final com.adguard.android.ui.fragment.protection.ProtectionFragment i;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS j;

    public ProtectionFragment$j$b(I2.U$b item, com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS) {
        super(1);
        this.e = item;
        this.i = protectionFragment;
        this.j = constructITDS;
    }

    public final void a(boolean flag) {
        if (!flag) {
            com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment = this.i;
            I2.U item = com.adguard.android.ui.fragment.protection.ProtectionFragment.H(protectionFragment);
            item.y(flag);
            return;
        }
        I2.U$b item2 = this.e;
        java.util.List list = item2.b();
        boolean flag2 = list.isEmpty();
        if (!flag2) {
            com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment2 = this.i;
            androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) protectionFragment2).getActivity();
            C5.c item3 = new C5.c((Object) fragmentActivity);
            I2.U$b item4 = this.e;
            java.util.List list2 = item4.b();
            I2.U$b item5 = this.e;
            String text = item5.d();
            com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment3 = this.i;
            p0.a item6 = com.adguard.android.ui.fragment.protection.ProtectionFragment.C(protectionFragment3);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = this.j;
            com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment4 = this.i;
            I2.U$b item7 = this.e;
            com.adguard.android.ui.fragment.protection.ProtectionFragment$j$b$a item8 = new com.adguard.android.ui.fragment.protection.ProtectionFragment$j$b$a(protectionFragment4, item7);
            u2.g.f((u2.f) protectionFragment2, item3, list2, text, item6, (android.view.View) constructITDS, (t7.a) null, (t7.a) null, (t7.a) item8, 96, (Object) null);
            return;
        }
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment5 = this.i;
        I2.U item9 = com.adguard.android.ui.fragment.protection.ProtectionFragment.H(protectionFragment5);
        item9.y(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
