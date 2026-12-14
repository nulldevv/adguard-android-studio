package com.adguard.android.ui.fragment.preferences.network.https;
import i5.d;
import e7.E;
import e.l;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.management.https.HttpsFilteringMode e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment i;
    public final kotlin.jvm.functions.Function1 j;
    public final kotlin.jvm.functions.Function2 k;

    public HttpsExclusionsFragment$q(com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2) {
        super(1);
        this.e = httpsFilteringMode;
        this.i = httpsExclusionsFragment;
        this.j = function1;
        this.k = function2;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.je;
        item2.h(value);
        f item3 = ((a) item).o();
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.e;
        int[] array = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$c.a;
        int value2 = ((Enum) httpsFilteringMode).ordinal();
        int value3 = array[value2];
        if (value3 == 1) {
            int value4 = l.he;
            item3.g(value4);
            kotlin.jvm.internal.G item4 = new kotlin.jvm.internal.G();
            kotlin.jvm.internal.G item5 = new kotlin.jvm.internal.G();
            int value5 = g.T4;
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.i;
            kotlin.jvm.functions.Function1 function1 = this.j;
            kotlin.jvm.functions.Function2 function2 = this.k;
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a item6 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a(item4, item5, httpsExclusionsFragment, function1, function2);
            item.C(value5, (kotlin.jvm.functions.Function1) item6);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment2 = this.i;
            kotlin.jvm.functions.Function1 function12 = this.j;
            kotlin.jvm.functions.Function2 function22 = this.k;
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b item7 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b(httpsExclusionsFragment2, item4, function12, function22, item5);
            item.A((kotlin.jvm.functions.Function1) item7);
            return;
        }
        if (value3 != 2) {
            e7.l item8 = new e7.l();
            throw item8;
        }
        int value6 = l.ie;
        item3.g(value6);
        kotlin.jvm.internal.G item9 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item10 = new kotlin.jvm.internal.G();
        int value7 = g.T4;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment3 = this.i;
        kotlin.jvm.functions.Function1 function13 = this.j;
        kotlin.jvm.functions.Function2 function23 = this.k;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a item11 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a(item9, item10, httpsExclusionsFragment3, function13, function23);
        item.C(value7, (kotlin.jvm.functions.Function1) item11);
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment4 = this.i;
        kotlin.jvm.functions.Function1 function14 = this.j;
        kotlin.jvm.functions.Function2 function24 = this.k;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b item12 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b(httpsExclusionsFragment4, item9, function14, function24, item10);
        item.A((kotlin.jvm.functions.Function1) item12);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
