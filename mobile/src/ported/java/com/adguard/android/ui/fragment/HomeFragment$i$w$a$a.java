package com.adguard.android.ui.fragment;
import e7.E;
import e.l;

/** HomeFragment.kt */
public final class HomeFragment$i$w$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.HomeFragment$i$w$a$a e;

    static {
        com.adguard.android.ui.fragment.HomeFragment$i$w$a$a item = new com.adguard.android.ui.fragment.HomeFragment$i$w$a$a();
        e = item;
    }

    public HomeFragment$i$w$a$a() {
        super(2);
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI, com.adguard.android.management.protection.PauseDuration duration) {
        kotlin.jvm.internal.p.g((Object) constructRTI, "constructRTI");
        kotlin.jvm.internal.p.g((Object) duration, "duration");
        int[] array = com.adguard.android.ui.fragment.HomeFragment$i$w$a$a$a.a;
        int value = ((Enum) duration).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            int value3 = l.Xb;
            constructRTI.setMiddleTitle(value3);
            return;
        }
        if (value2 == 2) {
            int value4 = l.Wb;
            constructRTI.setMiddleTitle(value4);
            return;
        }
        if (value2 != 3) {
            e7.l item = new e7.l();
            throw item;
        }
        int value5 = l.Yb;
        constructRTI.setMiddleTitle(value5);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        com.adguard.android.management.protection.PauseDuration pauseDuration = (com.adguard.android.management.protection.PauseDuration) object2;
        this.a(constructRTI, pauseDuration);
        E item = E.a;
        return item;
    }
}
