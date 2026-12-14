package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final C5.a j;
    public final boolean k;
    public final C5.a l;
    public final X4.a m;

    public HttpsFilteredAppsFragment$b$d(String text, String text2, C5.a item, boolean flag, C5.a item2, X4.a item3) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = item;
        this.k = flag;
        this.l = item2;
        this.m = item3;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.n();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = this.i;
        String text4 = it.p();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        C5.a item = this.j;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag3 = item2.booleanValue();
        C5.a item3 = it.i();
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag4 = item4.booleanValue();
        if (flag3 != flag4) {
            return Boolean.valueOf(false);
        }
        boolean flag5 = this.k;
        boolean flag6 = it.k();
        if (flag5 != flag6) {
            return Boolean.valueOf(false);
        }
        C5.a item5 = this.l;
        Object object3 = item5.a();
        Boolean item6 = (Boolean) object3;
        boolean flag7 = item6.booleanValue();
        C5.a item7 = it.o();
        Object object4 = item7.a();
        Boolean item8 = (Boolean) object4;
        boolean flag8 = item8.booleanValue();
        if (flag7 != flag8) {
            return Boolean.valueOf(false);
        }
        X4.a item9 = this.m;
        X4.a item10 = it.j();
        if (item9 != item10) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b item = (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
