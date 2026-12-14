package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$G$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final String i;
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment j;
    public final T2.k k;

    public RequestDetailsFragment$G$b$a(kotlin.jvm.functions.Function1 function1, String text, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, T2.k item) {
        super(1);
        this.e = function1;
        this.i = text;
        this.j = requestDetailsFragment;
        this.k = item;
    }

    public static void a(kotlin.jvm.functions.Function1 function1, String text, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, T2.k item, y4.b item2, D4.j item3) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$b$a.c(function1, text, requestDetailsFragment, item, item2, item3);
    }

    public static final void c(kotlin.jvm.functions.Function1 function1, String text, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, T2.k item, y4.b dialog, D4.j item2) {
        kotlin.jvm.internal.p.g((Object) function1, "$payload");
        kotlin.jvm.internal.p.g((Object) text, "$rule");
        kotlin.jvm.internal.p.g((Object) requestDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$ruleType");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        function1.invoke((Object) text);
        ((y4.d) dialog).dismiss();
        T2.g item3 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.N(requestDetailsFragment);
        item3.y(item);
    }

    public final void b(D4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        kotlin.jvm.functions.Function1 function1 = this.e;
        String text = this.i;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.j;
        T2.k item2 = this.k;
        l2.r0 item3 = new l2.r0(function1, text, requestDetailsFragment, item2);
        item.e((y4.d$b) item3);
    }

    public Object invoke(Object object) {
        D4.e item = (D4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
