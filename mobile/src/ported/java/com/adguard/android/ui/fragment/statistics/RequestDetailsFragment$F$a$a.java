package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$F$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;
    public final H.w i;
    public final int j;

    public RequestDetailsFragment$F$a$a(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, H.w item, int value) {
        super(1);
        this.e = requestDetailsFragment;
        this.i = item;
        this.j = value;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, H.w item, int value, y4.b item2, D4.j item3) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F$a$a.c(requestDetailsFragment, item, value, item2, item3);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, H.w item, int value, y4.b dialog, D4.j item2) {
        kotlin.jvm.internal.p.g((Object) requestDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$strategy");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        T2.g item3 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.N(requestDetailsFragment);
        item3.m(item, value);
        ((y4.d) dialog).dismiss();
    }

    public final void b(D4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        H.w item2 = this.i;
        int value = this.j;
        l2.q0 item3 = new l2.q0(requestDetailsFragment, item2, value);
        item.e((y4.d$b) item3);
    }

    public Object invoke(Object object) {
        D4.e item = (D4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
