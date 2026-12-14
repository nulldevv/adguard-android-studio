package com.adguard.android.ui.fragment;

/** BatteryUsageFragment.kt */
public final class BatteryUsageFragment$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p.a$c e;
    public final com.adguard.android.ui.fragment.BatteryUsageFragment i;

    public BatteryUsageFragment$c$b(p.a$c item, com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment) {
        super(1);
        this.e = item;
        this.i = batteryUsageFragment;
    }

    public final void a(w4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$legend");
        p.a$c item2 = this.e;
        java.util.Map map = item2.a();
        java.util.Set set = map.keySet();
        com.adguard.android.ui.fragment.BatteryUsageFragment$c$b$a item3 = new com.adguard.android.ui.fragment.BatteryUsageFragment$c$b$a();
        java.util.List list = f7.q.S0((Iterable) set, (java.util.Comparator) item3);
        Object object = f7.q.l0(list);
        Object object2 = f7.q.w0(list);
        e7.n item4 = new e7.n(object, object2);
        Object object3 = item4.a();
        java.util.Date date = (java.util.Date) object3;
        Object object4 = item4.b();
        java.util.Date date2 = (java.util.Date) object4;
        com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment = this.i;
        android.content.Context context = ((androidx.fragment.app.Fragment) batteryUsageFragment).getContext();
        java.text.DateFormat dateFormat = android.text.format.DateFormat.getTimeFormat(context);
        String text = dateFormat.format(date);
        item.j(text);
        com.adguard.android.ui.fragment.BatteryUsageFragment batteryUsageFragment2 = this.i;
        android.content.Context context2 = ((androidx.fragment.app.Fragment) batteryUsageFragment2).getContext();
        java.text.DateFormat dateFormat2 = android.text.format.DateFormat.getTimeFormat(context2);
        String text2 = dateFormat2.format(date2);
        item.i(text2);
    }

    public Object invoke(Object object) {
        w4.g item = (w4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
