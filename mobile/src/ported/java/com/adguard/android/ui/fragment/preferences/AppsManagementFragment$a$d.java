package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final int i;
    public final C5.a j;
    public final X4.a k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;

    public AppsManagementFragment$a$d(String text, int value, C5.a item, X4.a item2, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5) {
        super(1);
        this.e = text;
        this.i = value;
        this.j = item;
        this.k = item2;
        this.l = flag;
        this.m = flag2;
        this.n = flag3;
        this.o = flag4;
        this.p = flag5;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.n();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        int value = this.i;
        int value2 = it.r();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        C5.a item = this.j;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag2 = item2.booleanValue();
        C5.a item3 = it.j();
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag3 = item4.booleanValue();
        if (flag2 != flag3) {
            return Boolean.valueOf(false);
        }
        X4.a item5 = this.k;
        X4.a item6 = it.m();
        if (item5 != item6) {
            return Boolean.valueOf(false);
        }
        boolean flag4 = this.l;
        boolean flag5 = it.q();
        if (flag4 != flag5) {
            return Boolean.valueOf(false);
        }
        boolean flag6 = this.m;
        boolean flag7 = it.i();
        if (flag6 != flag7) {
            return Boolean.valueOf(false);
        }
        boolean flag8 = this.n;
        boolean flag9 = it.l();
        if (flag8 != flag9) {
            return Boolean.valueOf(false);
        }
        boolean flag10 = this.o;
        boolean flag11 = it.p();
        if (flag10 != flag11) {
            return Boolean.valueOf(false);
        }
        boolean flag12 = this.p;
        boolean flag13 = it.k();
        if (flag12 != flag13) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a item = (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
