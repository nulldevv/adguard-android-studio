package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistFragment.kt */
public final class TvDialogAllowlistFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final y4.a e;
    public final com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment i;
    public final String j;

    public TvDialogAllowlistFragment$b$a$a(y4.a item, com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment, String text) {
        super(1);
        this.e = item;
        this.i = tvDialogAllowlistFragment;
        this.j = text;
    }

    public final void a(boolean flag) {
        y4.a item = this.e;
        Boolean item2 = Boolean.valueOf(flag);
        item.b((Object) item2);
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment tvDialogAllowlistFragment = this.i;
        b2.l item3 = com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment.u(tvDialogAllowlistFragment);
        String text = this.j;
        item3.i(text, flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
