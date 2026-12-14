package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt */
public final class HttpsFilteredAppsFragment$o extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public HttpsFilteredAppsFragment$o(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        S2.b$g item2 = (S2.b$g) object;
        if (item2 == null) {
            C5.b item3 = this.e;
            Object object2 = item3.a();
            S2.b$g item4 = (S2.b$g) object2;
            if (item4 == null) {
                return Boolean.valueOf(false);
            }
            boolean flag = item4.d();
            if (flag) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        boolean flag2 = item2.e();
        if (flag2) {
            C5.b item5 = this.e;
            Object object3 = item5.a();
            S2.b$g item6 = (S2.b$g) object3;
            if (item6 == null) {
                return Boolean.valueOf(false);
            }
            boolean flag3 = item6.d();
            if (flag3) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
