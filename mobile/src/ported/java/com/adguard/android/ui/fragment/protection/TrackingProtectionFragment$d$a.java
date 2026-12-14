package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$d$a extends kotlin.jvm.internal.r implements t7.o {
    public final int e;
    public final int i;
    public final boolean j;
    public final kotlin.jvm.functions.Function1 k;
    public final X4.a l;

    public TrackingProtectionFragment$d$a(int value, int value2, boolean flag, kotlin.jvm.functions.Function1 function1, X4.a item) {
        super(3);
        this.e = value;
        this.i = value2;
        this.j = flag;
        this.k = function1;
        this.l = item;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        int value2 = this.i;
        view.v(value, value2);
        boolean flag = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        view.w(flag, function1);
        X4.a item3 = this.l;
        X4.b.h((p5.m) view, item3);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructITS, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
