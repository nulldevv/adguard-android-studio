package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$e$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public HttpsExclusionsFragment$e$b(String text) {
        super(1);
        this.e = text;
    }

    public final Boolean a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.k();
        String text2 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e item = (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
