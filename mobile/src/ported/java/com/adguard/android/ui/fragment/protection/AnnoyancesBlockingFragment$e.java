package com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt */
public final class AnnoyancesBlockingFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;

    public AnnoyancesBlockingFragment$e(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = annoyancesBlockingFragment;
        this.i = recyclerView;
    }

    public final void a(I2.h$b item) {
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) annoyancesBlockingFragment).getActivity();
        C5.c item2 = new C5.c((Object) fragmentActivity);
        java.util.List list = item.a();
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment2 = this.e;
        D1.h item3 = com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.B(annoyancesBlockingFragment2);
        String text = item3.i();
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment3 = this.e;
        p0.a item4 = com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.C(annoyancesBlockingFragment3);
        androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
        kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment4 = this.e;
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a item5 = new com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a(annoyancesBlockingFragment4, item);
        u2.g.f((u2.f) annoyancesBlockingFragment, item2, list, text, item4, (android.view.View) recyclerView, (t7.a) null, (t7.a) null, (t7.a) item5, 96, (Object) null);
    }

    public Object invoke(Object object) {
        I2.h$b item = (I2.h$b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
