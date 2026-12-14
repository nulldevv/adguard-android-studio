package com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public AdBlockingFragment$b$c(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = this.e;
        boolean flag2 = com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b.i(it);
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b item = (com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
