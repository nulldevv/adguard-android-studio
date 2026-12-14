package com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt */
public final class SuperBottomSheetBehavior$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior e;

    public SuperBottomSheetBehavior$i(com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior) {
        super(1);
        this.e = superBottomSheetBehavior;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior = this.e;
        int value = l2.i.w5;
        int value2 = typedArray.getResourceId(value, 0);
        superBottomSheetBehavior.z(value2);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior2 = this.e;
        int value3 = l2.i.q5;
        int value4 = typedArray.getResourceId(value3, 0);
        superBottomSheetBehavior2.u(value4);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior3 = this.e;
        int value5 = l2.i.v5;
        int value6 = typedArray.getDimensionPixelOffset(value5, 0);
        superBottomSheetBehavior3.y(value6);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior4 = this.e;
        int value7 = l2.i.r5;
        boolean flag = typedArray.getBoolean(value7, false);
        superBottomSheetBehavior4.D(flag);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior5 = this.e;
        int value8 = l2.i.t5;
        boolean flag2 = typedArray.getBoolean(value8, false);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.f(superBottomSheetBehavior5, flag2);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior6 = this.e;
        int value9 = l2.i.y5;
        float value10 = typedArray.getFloat(value9, 0.800000011920929f);
        superBottomSheetBehavior6.B(value10);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior7 = this.e;
        int value11 = l2.i.z5;
        int value12 = typedArray.getColor(value11, -16777216);
        superBottomSheetBehavior7.C(value12);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior8 = this.e;
        int value13 = l2.i.A5;
        int value14 = typedArray.getInt(value13, 0);
        superBottomSheetBehavior8.E(value14);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior9 = this.e;
        int value15 = l2.i.u5;
        float value16 = typedArray.getFloat(value15, 0.20000000298023224f);
        superBottomSheetBehavior9.x(value16);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior10 = this.e;
        int value17 = l2.i.s5;
        boolean flag3 = typedArray.getBoolean(value17, true);
        superBottomSheetBehavior10.v(flag3);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior11 = this.e;
        int value18 = l2.i.x5;
        int value19 = typedArray.getInt(value18, 0);
        superBottomSheetBehavior11.A(value19);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior12 = this.e;
        int value20 = l2.i.o5;
        boolean flag4 = typedArray.getBoolean(value20, false);
        superBottomSheetBehavior12.s(flag4);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior13 = this.e;
        int value21 = l2.i.n5;
        int value22 = typedArray.getResourceId(value21, 0);
        superBottomSheetBehavior13.r(value22);
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior14 = this.e;
        int value23 = l2.i.p5;
        int value24 = typedArray.getResourceId(value23, 0);
        superBottomSheetBehavior14.t(value24);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        m6.E item = m6.E.a;
        return item;
    }
}
