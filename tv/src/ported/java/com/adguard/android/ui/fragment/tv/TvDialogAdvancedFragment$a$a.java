package com.adguard.android.ui.fragment.tv;

/** TvDialogAdvancedFragment.kt */
public final class TvDialogAdvancedFragment$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment e;

    public TvDialogAdvancedFragment$a$a(com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment tvDialogAdvancedFragment) {
        super(1);
        this.e = tvDialogAdvancedFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment tvDialogAdvancedFragment = this.e;
        b2.i item = com.adguard.android.ui.fragment.tv.TvDialogAdvancedFragment.s(tvDialogAdvancedFragment);
        item.d(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
