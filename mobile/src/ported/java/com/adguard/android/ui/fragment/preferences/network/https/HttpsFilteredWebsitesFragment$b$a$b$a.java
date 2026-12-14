package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredWebsitesFragment.kt */
public final class HttpsFilteredWebsitesFragment$b$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a$b$a e;

    static {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a$b$a item = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a$b$a();
        e = item;
    }

    public HttpsFilteredWebsitesFragment$b$a$b$a() {
        super(2);
    }

    public final Boolean a(N4.S item, int value) {
        kotlin.jvm.internal.p.g((Object) item, "$this$hideIf");
        if (value != 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        Number number = (Number) object2;
        int value = number.intValue();
        Boolean item2 = this.a(item, value);
        return item2;
    }
}
