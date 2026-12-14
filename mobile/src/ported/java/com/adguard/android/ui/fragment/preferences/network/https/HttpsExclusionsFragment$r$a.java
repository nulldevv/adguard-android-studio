package com.adguard.android.ui.fragment.preferences.network.https;
import y4.b;
import e7.E;
import e.f;
import Z1.g;
import D4.s;
import D4.i;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$r$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final kotlin.jvm.internal.G i;
    public final String j;
    public final boolean k;

    public HttpsExclusionsFragment$r$a(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, String text, boolean flag) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = text;
        this.k = flag;
    }

    public static void a(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, String text, boolean flag, android.view.View view, b item3) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$a.c(item, item2, text, flag, view, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, String text, boolean flag, android.view.View view, b item3) {
        kotlin.jvm.internal.p.g((Object) item, "$input");
        kotlin.jvm.internal.p.g((Object) item2, "$includeSubdomains");
        kotlin.jvm.internal.p.g((Object) text, "$rule");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        int value = f.d6;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view2;
        if (constructLEIT == null) {
            item.e = null;
            int value2 = f.b6;
            android.view.View view3 = view.findViewById(value2);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view3;
            constructCTI.setChecked(flag);
            item2.e = view3;
            return;
        }
        constructLEIT.setText((CharSequence) text);
        item.e = constructLEIT;
        int value3 = f.b6;
        android.view.View view4 = view.findViewById(value3);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) view4;
        constructCTI2.setChecked(flag);
        item2.e = view4;
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        kotlin.jvm.internal.G item2 = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        String text = this.j;
        boolean flag = this.k;
        g item4 = new g(item2, item3, text, flag);
        item.a((i) item4);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
