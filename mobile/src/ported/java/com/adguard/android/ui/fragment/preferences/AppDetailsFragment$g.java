package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS e;
    public final boolean i;
    public final int j;
    public final int k;

    public AppDetailsFragment$g(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, boolean flag, int value, int value2) {
        super(1);
        this.e = constructITS;
        this.i = flag;
        this.j = value;
        this.k = value2;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.e;
        if (!flag) {
            int value = this.k;
            p5.l$a.a((p5.l) constructITS, value, false, 2, (Object) null);
            return;
        }
        boolean flag2 = this.i;
        if (!flag2) {
            int value2 = this.k;
            p5.l$a.a((p5.l) constructITS, value2, false, 2, (Object) null);
            return;
        }
        int value3 = this.j;
        p5.l$a.a((p5.l) constructITS, value3, false, 2, (Object) null);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
