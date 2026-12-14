package com.adguard.android.ui.fragment;

/** Comparisons.kt */
public final class BatteryUsageFragment$c$b$a implements java.util.Comparator {
    public BatteryUsageFragment$c$b$a() {}

    public final int compare(Object object, Object object2) {
        java.util.Date date = (java.util.Date) object;
        long value = date.getTime();
        Long item = Long.valueOf(value);
        java.util.Date date2 = (java.util.Date) object2;
        long value2 = date2.getTime();
        Long item2 = Long.valueOf(value2);
        return i7.a.d((Comparable) item, (Comparable) item2);
    }
}
