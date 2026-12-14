package com.adguard.android.ui.fragment;
import m5.j;
import m5.a;
import e.l;

/** BatteryUsageFragment.kt */
public final class BatteryUsageFragment$c$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.BatteryUsageFragment e;

    public BatteryUsageFragment$c$c$a$a(com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment) {
        super(1);
        this.e = batteryUsageFragment;
    }

    public final String a(j point) {
        kotlin.jvm.internal.p.g((Object) point, "point");
        com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment = this.e;
        int value = l.b4;
        Number number = ((a) point).b();
        float value2 = number.floatValue();
        double value3 = (double) value2;
        double value4 = (double) 100;
        double value5 = (value3 * value4);
        com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment2 = this.e;
        p.a item = com.adguard.android.ui.fragment.BatteryUsageFragment.C(batteryUsageFragment2);
        double value6 = item.m();
        double value7 = (value5 / value6);
        Double item2 = Double.valueOf(value7);
        Number number2 = ((a) point).b();
        Number number3 = ((a) point).a();
        long value8 = number3.longValue();
        CharSequence charSequence = android.text.format.DateFormat.format((CharSequence) "d MMM HH:mm", value8);
        Object[] array = new Object[] {item2, number2, charSequence};
        return com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) batteryUsageFragment, value, array, (String) null, 4, (Object) null);
    }

    public Object invoke(Object object) {
        j item = (j) object;
        String text = this.a(item);
        return text;
    }
}
