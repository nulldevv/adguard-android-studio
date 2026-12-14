package com.adguard.android.ui.fragment.preferences.network.https;
import y4.b;
import t7.a;
import e7.E;
import e.f;
import Z1.e;
import W4.c;
import D4.s;
import D4.i;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$q$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final kotlin.jvm.internal.G i;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment j;
    public final kotlin.jvm.functions.Function1 k;
    public final kotlin.jvm.functions.Function2 l;

    public HttpsExclusionsFragment$q$a(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = httpsExclusionsFragment;
        this.k = function1;
        this.l = function2;
    }

    public static void a(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2, android.view.View view, b item3) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a.c(item, item2, httpsExclusionsFragment, function1, function2, view, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2, android.view.View view, b dialog) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) item2, "$includeSubdomains");
        kotlin.jvm.internal.p.g((Object) httpsExclusionsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) function1, "$isRuleExists");
        kotlin.jvm.internal.p.g((Object) function2, "$addRule");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        int value = f.d6;
        android.view.View view2 = view.findViewById(value);
        item.e = view2;
        int value2 = f.b6;
        android.view.View view3 = view.findViewById(value2);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view3;
        constructCTI.setChecked(true);
        item2.e = view3;
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a$a item3 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a$a(httpsExclusionsFragment, item, function1, function2, item2, dialog);
        c.b(constructLEIT, (a) item3);
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        kotlin.jvm.internal.G item2 = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        kotlin.jvm.functions.Function2 function2 = this.l;
        e item4 = new e(item2, item3, httpsExclusionsFragment, function1, function2);
        item.a((i) item4);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
