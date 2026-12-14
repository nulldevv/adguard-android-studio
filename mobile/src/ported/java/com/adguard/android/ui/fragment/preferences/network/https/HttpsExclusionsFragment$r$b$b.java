package com.adguard.android.ui.fragment.preferences.network.https;
import y4.d$b;
import y4.b;
import i5.d;
import e7.E;
import e.l;
import Z1.i;
import D4.j;
import D4.e;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$r$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final String i;

    public HttpsExclusionsFragment$r$b$b(kotlin.jvm.functions.Function1 function1, String text) {
        super(1);
        this.e = function1;
        this.i = text;
    }

    public static void a(kotlin.jvm.functions.Function1 function1, String text, b item, j item2) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$b.c(function1, text, item, item2);
    }

    public static final void c(kotlin.jvm.functions.Function1 function1, String text, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) function1, "$removeRule");
        kotlin.jvm.internal.p.g((Object) text, "$rule");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        function1.invoke((Object) text);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.fe;
        item2.h(value);
        kotlin.jvm.functions.Function1 function1 = this.e;
        String text = this.i;
        i item3 = new i(function1, text);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
