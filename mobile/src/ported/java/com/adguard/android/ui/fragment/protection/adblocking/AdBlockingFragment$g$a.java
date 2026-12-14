package com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;
    public final com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment i;

    public AdBlockingFragment$g$a(C5.b item, com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment) {
        super(1);
        this.e = item;
        this.i = adBlockingFragment;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "$this$entities");
        C5.b item = this.e;
        Object object = item.a();
        I2.d$a item2 = (I2.d$a) object;
        if (item2 != null) {
            com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment = this.i;
            com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment.B(adBlockingFragment, list, item2);
            return;
        }
    }
}
