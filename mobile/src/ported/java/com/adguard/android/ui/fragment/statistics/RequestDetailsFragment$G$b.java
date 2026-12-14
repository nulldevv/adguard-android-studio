package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$G$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final String i;
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment j;
    public final T2.k k;

    public RequestDetailsFragment$G$b(kotlin.jvm.functions.Function1 function1, String text, com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, T2.k item) {
        super(1);
        this.e = function1;
        this.i = text;
        this.j = requestDetailsFragment;
        this.k = item;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.functions.Function1 function1 = this.e;
        String text = this.i;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.j;
        T2.k item2 = this.k;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$b$a item3 = new com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$b$a(function1, text, requestDetailsFragment, item2);
        item.q((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
