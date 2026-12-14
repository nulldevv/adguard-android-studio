package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$r$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final String i;
    public final kotlin.jvm.functions.Function1 j;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment k;
    public final t7.o l;
    public final kotlin.jvm.internal.G m;
    public final kotlin.jvm.functions.Function1 n;

    public HttpsExclusionsFragment$r$b(kotlin.jvm.internal.G item, String text, kotlin.jvm.functions.Function1 function1, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, t7.o item2, kotlin.jvm.internal.G item3, kotlin.jvm.functions.Function1 function12) {
        super(1);
        this.e = item;
        this.i = text;
        this.j = function1;
        this.k = httpsExclusionsFragment;
        this.l = item2;
        this.m = item3;
        this.n = function12;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.G item2 = this.e;
        String text = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.k;
        t7.o item3 = this.l;
        kotlin.jvm.internal.G item4 = this.m;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a item5 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a(item2, text, function1, httpsExclusionsFragment, item3, item4);
        item.q((kotlin.jvm.functions.Function1) item5);
        kotlin.jvm.functions.Function1 function12 = this.n;
        String text2 = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$b item6 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$b(function12, text2);
        item.m((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
