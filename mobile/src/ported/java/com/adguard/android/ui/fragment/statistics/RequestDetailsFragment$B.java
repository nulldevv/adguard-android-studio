package com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt */
public final class RequestDetailsFragment$B extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RequestDetailsFragment e;

    public RequestDetailsFragment$B(com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment) {
        super(1);
        this.e = requestDetailsFragment;
    }

    public final void a(T2.g$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof T2.g$b$a;
        if (!flag) {
            boolean flag2 = it instanceof T2.g$b$b;
            if (!flag2) {
                return;
            }
            com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment = this.e;
            T2.g$b$b item = (T2.g$b$b) it;
            int value = item.c();
            String text = item.b();
            com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.Q(requestDetailsFragment, item, value, text);
            return;
        }
        com.adguard.android.ui.fragment.statistics.RequestDetailsFragment requestDetailsFragment2 = this.e;
        com.adguard.mobile.multikit.common.ui.extension.i.b((androidx.fragment.app.Fragment) requestDetailsFragment2, false, (t7.a) null, 3, (Object) null);
    }

    public Object invoke(Object object) {
        T2.g$b item = (T2.g$b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
