package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$d$a extends kotlin.jvm.internal.r implements t7.o {
    public final String e;
    public final CharSequence i;

    public RequestDetailsFragment$d$a(String text, CharSequence charSequence) {
        super(3);
        this.e = text;
        this.i = charSequence;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        CharSequence charSequence = this.i;
        view.setEndTitle(charSequence);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT constructITT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructITT, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
