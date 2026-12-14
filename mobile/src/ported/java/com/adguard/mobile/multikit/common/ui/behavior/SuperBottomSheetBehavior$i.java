package com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt */
public final class SuperBottomSheetBehavior$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior e;

    public SuperBottomSheetBehavior$i(com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior) {
        super(1);
        this.e = superBottomSheetBehavior;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior = this.e;
        int value = i3.j.J5;
        int value2 = typedArray.getResourceId(value, 0);
        superBottomSheetBehavior.z(value2);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior2 = this.e;
        int value3 = i3.j.D5;
        int value4 = typedArray.getResourceId(value3, 0);
        superBottomSheetBehavior2.u(value4);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior3 = this.e;
        int value5 = i3.j.I5;
        int value6 = typedArray.getDimensionPixelOffset(value5, 0);
        superBottomSheetBehavior3.y(value6);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior4 = this.e;
        int value7 = i3.j.E5;
        boolean flag = typedArray.getBoolean(value7, false);
        superBottomSheetBehavior4.D(flag);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior5 = this.e;
        int value8 = i3.j.G5;
        boolean flag2 = typedArray.getBoolean(value8, false);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.f(superBottomSheetBehavior5, flag2);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior6 = this.e;
        int value9 = i3.j.L5;
        float value10 = typedArray.getFloat(value9, 0.800000011920929f);
        superBottomSheetBehavior6.B(value10);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior7 = this.e;
        int value11 = i3.j.M5;
        int value12 = typedArray.getColor(value11, -16777216);
        superBottomSheetBehavior7.C(value12);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior8 = this.e;
        int value13 = i3.j.N5;
        int value14 = typedArray.getInt(value13, 0);
        superBottomSheetBehavior8.E(value14);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior9 = this.e;
        int value15 = i3.j.H5;
        float value16 = typedArray.getFloat(value15, 0.20000000298023224f);
        superBottomSheetBehavior9.x(value16);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior10 = this.e;
        int value17 = i3.j.F5;
        boolean flag3 = typedArray.getBoolean(value17, true);
        superBottomSheetBehavior10.v(flag3);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior11 = this.e;
        int value18 = i3.j.K5;
        int value19 = typedArray.getInt(value18, 0);
        superBottomSheetBehavior11.A(value19);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior12 = this.e;
        int value20 = i3.j.B5;
        boolean flag4 = typedArray.getBoolean(value20, false);
        superBottomSheetBehavior12.s(flag4);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior13 = this.e;
        int value21 = i3.j.A5;
        int value22 = typedArray.getResourceId(value21, 0);
        superBottomSheetBehavior13.r(value22);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior14 = this.e;
        int value23 = i3.j.C5;
        int value24 = typedArray.getResourceId(value23, 0);
        superBottomSheetBehavior14.t(value24);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        e7.E item = e7.E.a;
        return item;
    }
}
