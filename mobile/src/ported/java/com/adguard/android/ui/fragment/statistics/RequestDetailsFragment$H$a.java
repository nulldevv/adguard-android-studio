package com.adguard.android.ui.fragment.statistics;
import y4.b;
import l2.s0;
import g.j;
import e7.E;
import e.f;
import H0.a;
import D4.s;
import D4.i;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$H$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final a i;

    public RequestDetailsFragment$H$a(android.content.Context context, a item) {
        super(1);
        this.e = context;
        this.i = item;
    }

    public static void a(android.content.Context context, a item, android.view.View view, b item2) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H$a.c(context, item, view, item2);
    }

    public static final void c(android.content.Context context, a item, android.view.View view, b item2) {
        kotlin.jvm.internal.p.g((Object) context, "$context");
        kotlin.jvm.internal.p.g((Object) item, "$originalCertificateInfo");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.V1;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        android.text.SpannableStringBuilder spannableStringBuilder = j.d(context, item);
        textView.setText((CharSequence) spannableStringBuilder);
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        android.content.Context context = this.e;
        a item2 = this.i;
        s0 item3 = new s0(context, item2);
        item.a((i) item3);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
