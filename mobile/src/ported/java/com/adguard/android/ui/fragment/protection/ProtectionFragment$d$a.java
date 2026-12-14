package com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt */
public final class ProtectionFragment$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS e;
    public final com.adguard.android.ui.fragment.protection.ProtectionFragment i;

    public ProtectionFragment$d$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS, com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment) {
        super(1);
        this.e = constructITDS;
        this.i = protectionFragment;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS = this.e;
        constructITDS.setCheckedQuietly(false);
        g5.k item = g5.k.a;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS constructITDS2 = this.e;
        android.content.Context context = ((android.view.View) constructITDS2).getContext();
        android.os.Bundle bundle = new android.os.Bundle();
        com.adguard.android.ui.fragment.protection.ProtectionFragment protectionFragment = this.i;
        z.e item2 = protectionFragment.R();
        android.os.Bundle bundle2 = x3.c.i(bundle, (J3.k) item2);
        Class type = com.adguard.android.ui.activity.PromoActivity.class;
        g5.k.x(item, context, type, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
