package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final int i;
    public final C5.a j;
    public final boolean k;
    public final X4.a l;

    public HttpsFilteredAppsFragment$a$d(String text, int value, C5.a item, boolean flag, X4.a item2) {
        super(1);
        this.e = text;
        this.i = value;
        this.j = item;
        this.k = flag;
        this.l = item2;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.l();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        int value = this.i;
        int value2 = it.n();
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        C5.a item = this.j;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag2 = item2.booleanValue();
        C5.a item3 = it.i();
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag3 = item4.booleanValue();
        if (flag2 != flag3) {
            return Boolean.valueOf(false);
        }
        boolean flag4 = this.k;
        boolean flag5 = it.k();
        if (flag4 != flag5) {
            return Boolean.valueOf(false);
        }
        X4.a item5 = this.l;
        X4.a item6 = it.j();
        if (item5 != item6) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a item = (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
