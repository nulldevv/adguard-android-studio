package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$f$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final C5.a j;

    public HttpsFilteredAppsFragment$f$d(String text, String text2, C5.a item) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = item;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.j();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        String text3 = this.i;
        String text4 = it.l();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        C5.a item = this.j;
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag3 = item2.booleanValue();
        C5.a item3 = it.k();
        Object object2 = item3.a();
        Boolean item4 = (Boolean) object2;
        boolean flag4 = item4.booleanValue();
        if (flag3 != flag4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f item = (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
