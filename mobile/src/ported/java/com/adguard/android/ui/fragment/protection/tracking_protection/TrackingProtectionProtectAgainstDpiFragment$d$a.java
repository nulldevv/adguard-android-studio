package com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionProtectAgainstDpiFragment.kt */
public final class TrackingProtectionProtectAgainstDpiFragment$d$a extends kotlin.jvm.internal.r implements t7.o {
    public final int e;
    public final int i;
    public final Integer j;
    public final X4.a k;
    public final kotlin.jvm.functions.Function1 l;
    public final I2.a0$b m;
    public final kotlin.jvm.functions.Function1 n;

    public TrackingProtectionProtectAgainstDpiFragment$d$a(int value, int value2, Integer integer, X4.a item, kotlin.jvm.functions.Function1 function1, I2.a0$b item2, kotlin.jvm.functions.Function1 function12) {
        super(3);
        this.e = value;
        this.i = value2;
        this.j = integer;
        this.k = item;
        this.l = function1;
        this.m = item2;
        this.n = function12;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = this.e;
        int value2 = this.i;
        Integer integer = this.j;
        X4.a item3 = this.k;
        kotlin.jvm.functions.Function1 function1 = this.l;
        I2.a0$b item4 = this.m;
        kotlin.jvm.functions.Function1 function12 = this.n;
        view.v(value, value2);
        if (integer == null) {
            view.setMiddleNote((String) null);
            X4.b.h((p5.m) view, item3);
            Object object = function1.invoke((Object) item4);
            Boolean item5 = (Boolean) object;
            boolean flag = item5.booleanValue();
            com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$a$a item6 = new com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$a$a(function12);
            view.w(flag, (kotlin.jvm.functions.Function1) item6);
            return;
        }
        int value3 = ((Number) integer).intValue();
        view.setMiddleNote(value3);
        X4.b.h((p5.m) view, item3);
        Object object2 = function1.invoke((Object) item4);
        Boolean item7 = (Boolean) object2;
        boolean flag2 = item7.booleanValue();
        com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$a$a item8 = new com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$a$a(function12);
        view.w(flag2, (kotlin.jvm.functions.Function1) item8);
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
