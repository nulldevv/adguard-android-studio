package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final C5.a j;
    public final X4.a k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;

    public AppsManagementFragment$b$d(String text, String text2, C5.a item, X4.a item2, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = item;
        this.k = item2;
        this.l = flag;
        this.m = flag2;
        this.n = flag3;
        this.o = flag4;
        this.p = flag5;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.n();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = this.i;
        String text4 = it.q();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        C5.a item = this.j;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag3 = item2.booleanValue();
        C5.a item3 = it.j();
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag4 = item4.booleanValue();
        if (flag3 != flag4) {
            return Boolean.valueOf(false);
        }
        X4.a item5 = this.k;
        X4.a item6 = it.m();
        if (item5 != item6) {
            return Boolean.valueOf(false);
        }
        boolean flag5 = this.l;
        boolean flag6 = it.r();
        if (flag5 != flag6) {
            return Boolean.valueOf(false);
        }
        boolean flag7 = this.m;
        boolean flag8 = it.i();
        if (flag7 != flag8) {
            return Boolean.valueOf(false);
        }
        boolean flag9 = this.n;
        boolean flag10 = it.l();
        if (flag9 != flag10) {
            return Boolean.valueOf(false);
        }
        boolean flag11 = this.o;
        boolean flag12 = it.p();
        if (flag11 != flag12) {
            return Boolean.valueOf(false);
        }
        boolean flag13 = this.p;
        boolean flag14 = it.k();
        if (flag13 != flag14) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b item = (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
