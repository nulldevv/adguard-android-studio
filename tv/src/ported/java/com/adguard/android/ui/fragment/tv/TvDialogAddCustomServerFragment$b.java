package com.adguard.android.ui.fragment.tv;

/** TvDialogAddCustomServerFragment.kt */
public final class TvDialogAddCustomServerFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment e;

    public TvDialogAddCustomServerFragment$b(com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment tvDialogAddCustomServerFragment) {
        super(1);
        this.e = tvDialogAddCustomServerFragment;
    }

    public final void a(y4.b configurationHolder) {
        kotlin.jvm.internal.p.f((Object) configurationHolder, "configurationHolder");
        Object object = configurationHolder.a();
        b2.h$a item = (b2.h$a) object;
        if (item != null) {
            com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment tvDialogAddCustomServerFragment = this.e;
            com.adguard.android.ui.fragment.tv.TvDialogAddCustomServerFragment.y(tvDialogAddCustomServerFragment, item);
            return;
        }
    }

    public Object invoke(Object object) {
        y4.b item = (y4.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
