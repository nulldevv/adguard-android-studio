package com.adguard.android.ui.fragment.statistics;
import e7.E;
import e.f;
import L4.e;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RecentActivityFragment e;
    public final android.widget.ImageView i;

    public RecentActivityFragment$i(com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment, android.widget.ImageView imageView) {
        super(1);
        this.e = recentActivityFragment;
        this.i = imageView;
    }

    public final void a(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popup");
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) recentActivityFragment).getActivity();
        if (fragmentActivity != null) {
            int value = f.z3;
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment2 = this.e;
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$a item2 = new com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$a(recentActivityFragment2);
            item.c(value, (kotlin.jvm.functions.Function1) item2);
            int value2 = f.c2;
            android.widget.ImageView imageView = this.i;
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment3 = this.e;
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$b item3 = new com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$b(imageView, recentActivityFragment3, fragmentActivity);
            item.c(value2, (kotlin.jvm.functions.Function1) item3);
            return;
        }
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
