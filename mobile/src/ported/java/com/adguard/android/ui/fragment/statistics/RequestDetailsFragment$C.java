package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$C extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;
    public final android.view.View i;

    public RequestDetailsFragment$C(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, android.view.View view) {
        super(1);
        this.e = requestDetailsFragment;
        this.i = view;
    }

    public final void a(int value) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        b5.a item = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.J(requestDetailsFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment2 = this.e;
            android.view.View view = this.i;
            a5.h item2 = new a5.h(view);
            a5.b item3 = ((a5.b) item2).s(value, (kotlin.jvm.functions.Function1) null);
            a5.h item4 = (a5.h) item3;
            b5.c item5 = ((a5.b) item4).j();
            b5.a item6 = (b5.a) item5;
            com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.P(requestDetailsFragment2, item6);
            com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment3 = this.e;
            b5.a item7 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.J(requestDetailsFragment3);
            if (item7 == null) {
                return;
            }
            ((b5.c) item7).d();
            return;
        }
        ((b5.c) item).a();
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment4 = this.e;
        android.view.View view2 = this.i;
        a5.h item8 = new a5.h(view2);
        a5.b item9 = ((a5.b) item8).s(value, (kotlin.jvm.functions.Function1) null);
        a5.h item10 = (a5.h) item9;
        b5.c item11 = ((a5.b) item10).j();
        b5.a item12 = (b5.a) item11;
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.P(requestDetailsFragment4, item12);
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment5 = this.e;
        b5.a item13 = com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.J(requestDetailsFragment5);
        if (item13 == null) {
            return;
        }
        ((b5.c) item13).d();
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        e7.E item = e7.E.a;
        return item;
    }
}
