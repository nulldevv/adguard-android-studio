package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$l$a extends kotlin.jvm.internal.r implements t7.o {
    public final android.graphics.drawable.Drawable e;
    public final String i;
    public final long j;
    public final int k;
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment l;
    public final String m;

    public RequestDetailsFragment$l$a(android.graphics.drawable.Drawable drawable, String text, long value, int value2, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, String text2) {
        super(3);
        this.e = drawable;
        this.i = text;
        this.j = value;
        this.k = value2;
        this.l = requestDetailsFragment;
        this.m = text2;
    }

    public static void a(int value, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l$a.d(value, requestDetailsFragment, view);
    }

    public static boolean b(String text, android.view.View view) {
        return com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l$a.e(text, view);
    }

    public static final void d(int value, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) requestDetailsFragment, "this$0");
        if (value != -1) {
            com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.O(requestDetailsFragment, value);
            return;
        }
    }

    public static final boolean e(String text, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) text, "$packageName");
        g5.a item = g5.a.a;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        kotlin.jvm.internal.p.d((Object) view);
        g5.a.b(item, context, view, (CharSequence) text, 0, 8, (Object) null);
        return true;
    }

    public final void c(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        android.graphics.drawable.Drawable drawable = this.e;
        p5.l$a.b((p5.l) view, drawable, false, 2, (Object) null);
        String text = this.i;
        view.setMiddleTitle(text);
        java.util.Locale locale = java.util.Locale.US;
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("HH:mm:ss", locale);
        long value = this.j;
        java.util.Date date = new java.util.Date(value);
        String text2 = ((java.text.DateFormat) simpleDateFormat).format(date);
        view.setEndTitle(text2);
        int value2 = this.k;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.l;
        l2.o0 item3 = new l2.o0(value2, requestDetailsFragment);
        ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener((android.view.View.OnClickListener) item3);
        String text3 = this.m;
        l2.p0 item4 = new l2.p0(text3);
        ((android.view.View) view).setOnLongClickListener((android.view.View.OnLongClickListener) item4);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT constructITT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.c(item, constructITT, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
