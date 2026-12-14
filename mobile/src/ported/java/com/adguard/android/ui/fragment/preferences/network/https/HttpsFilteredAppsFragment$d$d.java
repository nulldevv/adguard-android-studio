package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$d$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final int i;

    public HttpsFilteredAppsFragment$d$d(String text, int value) {
        super(1);
        this.e = text;
        this.i = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = this.e;
        String text2 = it.i();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        int value = it.k();
        int value2 = this.i;
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d item = (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
