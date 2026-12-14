package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import T2.k;
import C4.f;
import C4.b;
import C4.a;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$G extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final kotlin.jvm.functions.Function1 i;
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment j;
    public final k k;

    public RequestDetailsFragment$G(String text, kotlin.jvm.functions.Function1 function1, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, k item) {
        super(1);
        this.e = text;
        this.i = function1;
        this.j = requestDetailsFragment;
        this.k = item;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.cw;
        item2.h(value);
        f item3 = ((a) item).o();
        String text = this.e;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$a item4 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$a(text);
        item3.i((kotlin.jvm.functions.Function1) item4);
        kotlin.jvm.functions.Function1 function1 = this.i;
        String text2 = this.e;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.j;
        k item5 = this.k;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$b item6 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$b(function1, text2, requestDetailsFragment, item5);
        item.A((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
