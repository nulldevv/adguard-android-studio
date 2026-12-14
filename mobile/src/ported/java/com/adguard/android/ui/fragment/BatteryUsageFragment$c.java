package com.adguard.android.ui.fragment;

/** BatteryUsageFragment.kt */
public final class BatteryUsageFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final p.a$c i;
    public final com.adguard.android.ui.fragment.BatteryUsageFragment j;

    public BatteryUsageFragment$c(java.util.List list, p.a$c item, com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment) {
        super(1);
        this.e = list;
        this.i = item;
        this.j = batteryUsageFragment;
    }

    public final void a(w4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$chart");
        java.util.List list = this.e;
        com.adguard.android.ui.fragment.BatteryUsageFragment$c$a item2 = com.adguard.android.ui.fragment.BatteryUsageFragment$c$a.e;
        item.a((java.util.Collection) list, (kotlin.jvm.functions.Function1) item2);
        p.a$c item3 = this.i;
        com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment = this.j;
        com.adguard.android.ui.fragment.BatteryUsageFragment$c$b item4 = new com.adguard.android.ui.fragment.BatteryUsageFragment$c$b(item3, batteryUsageFragment);
        item.c((kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment2 = this.j;
        com.adguard.android.ui.fragment.BatteryUsageFragment$c$c item5 = new com.adguard.android.ui.fragment.BatteryUsageFragment$c$c(batteryUsageFragment2);
        item.b((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        w4.b item = (w4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
