package com.adguard.android.ui.fragment;

/** BatteryUsageFragment.kt */
public final class BatteryUsageFragment$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public BatteryUsageFragment$b(Object object) {
        super(1, object, com.adguard.android.ui.fragment.BatteryUsageFragment.class, "onBatteryUsageReceived", "onBatteryUsageReceived(Lcom/adguard/android/management/battery/BatteryManager$BatteryUsageHistory;)V", 0);
    }

    public final void b(p.a$c p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment = (com.adguard.android.ui.fragment.BatteryUsageFragment) object;
        com.adguard.android.ui.fragment.BatteryUsageFragment.D(batteryUsageFragment, p0);
    }

    public Object invoke(Object object) {
        p.a$c item = (p.a$c) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
