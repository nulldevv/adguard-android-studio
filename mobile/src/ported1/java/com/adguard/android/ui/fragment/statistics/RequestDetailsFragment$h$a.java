package com.adguard.android.ui.fragment.statistics;
import t7.o;
import l2.m0;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$h$a extends kotlin.jvm.internal.r implements o {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;

    public RequestDetailsFragment$h$a(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment) {
        super(3);
        this.e = requestDetailsFragment;
    }

    public static void a(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, android.view.View view) {
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$h$a.c(requestDetailsFragment, view);
    }

    public static final void c(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) requestDetailsFragment, "this$0");
        com.adguard.mobile.multikit.common.ui.extension.i.h((androidx.fragment.app.Fragment) requestDetailsFragment);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.n1;
        android.view.View view2 = item.b(value);
        if (view2 == null) {
            return;
        }
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
        m0 item3 = new m0(requestDetailsFragment);
        view2.setOnClickListener((android.view.View.OnClickListener) item3);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.b(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
