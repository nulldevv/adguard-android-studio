package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredWebsitesFragment.kt */
public final class HttpsFilteredWebsitesFragment$f extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public HttpsFilteredWebsitesFragment$f(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        S2.c$a item2 = (S2.c$a) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.c();
        if (!flag) {
            return Boolean.valueOf(true);
        }
        boolean flag2 = item2.b();
        if (flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
