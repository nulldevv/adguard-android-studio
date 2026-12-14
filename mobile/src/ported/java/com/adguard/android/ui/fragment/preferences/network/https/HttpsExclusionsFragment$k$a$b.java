package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$k$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$a$b e;

    static {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$a$b item = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$a$b();
        e = item;
    }

    public HttpsExclusionsFragment$k$a$b() {
        super(2);
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filterWithNormalizedQuery");
        kotlin.jvm.internal.p.g((Object) query, "query");
        boolean flag = item instanceof com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c;
        if (!flag) {
            boolean flag2 = item instanceof com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e;
            if (!flag2) {
                return Boolean.valueOf(true);
            }
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item2 = (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) item;
            String text = item2.k();
            boolean flag3 = N8.o.N((CharSequence) text, (CharSequence) query, true);
            return Boolean.valueOf(flag3);
        }
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c item3 = (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c) item;
        String text2 = item3.m();
        boolean flag4 = N8.o.N((CharSequence) text2, (CharSequence) query, true);
        return Boolean.valueOf(flag4);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
