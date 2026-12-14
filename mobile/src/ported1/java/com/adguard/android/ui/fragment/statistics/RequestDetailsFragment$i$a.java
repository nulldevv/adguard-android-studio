package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$i$a extends kotlin.jvm.internal.r implements t7.o {
    public final String e;
    public final String i;
    public final int j;
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment k;
    public final H0.a l;

    public RequestDetailsFragment$i$a(String text, String text2, int value, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, H0.a item) {
        super(3);
        this.e = text;
        this.i = text2;
        this.j = value;
        this.k = requestDetailsFragment;
        this.l = item;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, H0.a item, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i$a.c(requestDetailsFragment, item, view);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, H0.a item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) requestDetailsFragment, "this$0");
        kotlin.jvm.internal.p.g((Object) item, "$originalCertificateInfo");
        kotlin.jvm.internal.p.d((Object) view);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.T(requestDetailsFragment, item, view);
    }

    public final void b(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        String text2 = this.i;
        view.s((CharSequence) text, (CharSequence) text2);
        int value = this.j;
        p5.d$a.a((p5.d) view, value, false, 2, (Object) null);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.k;
        H0.a item3 = this.l;
        l2.n0 item4 = new l2.n0(requestDetailsFragment, item3);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item4);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.b(item, constructITI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
