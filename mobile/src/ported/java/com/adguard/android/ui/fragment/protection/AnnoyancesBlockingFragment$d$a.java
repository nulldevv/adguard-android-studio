package com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt */
public final class AnnoyancesBlockingFragment$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment e;
    public final android.widget.TextView i;
    public final I2.h$a j;

    public AnnoyancesBlockingFragment$d$a(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment, android.widget.TextView textView, I2.h$a item) {
        super(1);
        this.e = annoyancesBlockingFragment;
        this.i = textView;
        this.j = item;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment = this.e;
        I2.h item = com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.E(annoyancesBlockingFragment);
        item.k(flag);
        android.widget.TextView textView = this.i;
        if (textView == null) {
            return;
        }
        I2.h$a item2 = this.j;
        if (!flag) {
            W4.r.b((android.view.View) textView, false, 1, (Object) null);
            return;
        }
        boolean flag2 = item2.j();
        if (!flag2) {
            W4.r.c((android.view.View) textView);
            return;
        }
        W4.r.b((android.view.View) textView, false, 1, (Object) null);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
