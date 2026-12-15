package lowered.W4;

/** ApplyConfigExtensions.kt (W4.a) */
public final class ApplyConfigExtensions {

    /** a(Landroid/view/View;IIIIIIIIF)V */
    public static void a(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, float arg10) throws Throwable {
        int bits9 = Float.floatToRawIntBits(arg10);
        Object o0 = null, oA1 = null, oA9 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = api.W4.ApplyConfigExtensions$a.$allocate();
                    ((api.W4.ApplyConfigExtensions$a) o0).$init(arg1);
                    i1 = -1082130432;
                    api.W4.ApplyConfigExtensions.i(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits9), o0);
                    oA9 = api.W4.ApplyConfigExtensions$b.$allocate();
                    ((api.W4.ApplyConfigExtensions$b) oA9).$init(arg1);
                    i0 = -1;
                    api.W4.ApplyConfigExtensions.j(i0, arg2, oA9);
                    oA1 = api.W4.ApplyConfigExtensions$c.$allocate();
                    ((api.W4.ApplyConfigExtensions$c) oA1).$init(arg1);
                    api.W4.ApplyConfigExtensions.j(i0, arg4, oA1);
                    oA1 = api.W4.ApplyConfigExtensions$d.$allocate();
                    ((api.W4.ApplyConfigExtensions$d) oA1).$init(arg1);
                    api.W4.ApplyConfigExtensions.j(i0, arg6, oA1);
                    oA1 = api.W4.ApplyConfigExtensions$e.$allocate();
                    ((api.W4.ApplyConfigExtensions$e) oA1).$init(arg1);
                    api.W4.ApplyConfigExtensions.j(i0, arg7, oA1);
                    oA1 = api.W4.ApplyConfigExtensions$f.$allocate();
                    ((api.W4.ApplyConfigExtensions$f) oA1).$init(arg1);
                    api.W4.ApplyConfigExtensions.j(i0, arg8, oA1);
                    oA1 = api.W4.ApplyConfigExtensions$g.$allocate();
                    ((api.W4.ApplyConfigExtensions$g) oA1).$init(arg1);
                    api.W4.ApplyConfigExtensions.j(i0, arg9, oA1);
                    oA1 = api.W4.ApplyConfigExtensions$h.$allocate();
                    ((api.W4.ApplyConfigExtensions$h) oA1).$init(arg1);
                    api.W4.ApplyConfigExtensions.j(i0, arg3, oA1);
                    oA1 = api.W4.ApplyConfigExtensions$i.$allocate();
                    ((api.W4.ApplyConfigExtensions$i) oA1).$init(arg1);
                    api.W4.ApplyConfigExtensions.j(i0, arg5, oA1);
                    block = 6; continue;
                case 5:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    oA1 = "Layout params is not \'ConstraintLayout.LayoutParams\' during applying Constraint config";
                    ((api.C3.AsyncLoggerDecorator) arg1).warn(oA1);
                case 6:
                    return;
            }
        }
    }

    /** b(Landroid/view/View;IIIIIIIIFILjava/lang/Object;)V */
    public static void b(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, float arg10, int arg11, Object arg12) throws Throwable {
        int bits9 = Float.floatToRawIntBits(arg10);
        int i0 = 0, iA11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA11 = arg11 & 1;
                    i0 = -1;
                    if (iA11 == 0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                case 2:
                    iA11 = arg11 & 2;
                    if (iA11 == 0) { block = 4; continue; }
                case 3:
                    arg3 = i0;
                case 4:
                    iA11 = arg11 & 4;
                    if (iA11 == 0) { block = 6; continue; }
                case 5:
                    arg4 = i0;
                case 6:
                    iA11 = arg11 & 8;
                    if (iA11 == 0) { block = 8; continue; }
                case 7:
                    arg5 = i0;
                case 8:
                    iA11 = arg11 & 16;
                    if (iA11 == 0) { block = 10; continue; }
                case 9:
                    arg6 = i0;
                case 10:
                    iA11 = arg11 & 32;
                    if (iA11 == 0) { block = 12; continue; }
                case 11:
                    arg7 = i0;
                case 12:
                    iA11 = arg11 & 64;
                    if (iA11 == 0) { block = 14; continue; }
                case 13:
                    arg8 = i0;
                case 14:
                    iA11 = arg11 & 128;
                    if (iA11 == 0) { block = 16; continue; }
                case 15:
                    arg9 = i0;
                case 16:
                    arg11 = arg11 & 256;
                    if (arg11 == 0) { block = 18; continue; }
                case 17:
                    bits9 = -1082130432;
                case 18:
                    api.W4.ApplyConfigExtensions.a(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, Float.intBitsToFloat(bits9));
                    return;
            }
        }
    }

    /** c(Landroid/widget/TextView;I)V */
    public static void c(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.com.google.android.material.R$attr.lineHeight;
        i1 = ((api.android.widget.TextView) arg1).getLineHeight();
        arg2 = api.W4.ApplyConfigExtensions.h(arg1, i0, arg2, i1);
        ((api.android.widget.TextView) arg1).setLineHeight(arg2);
        return;
    }

    /** d(Landroid/view/View;IIIIIIII)V */
    public static void d(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA5 = null, oA6 = null, oA7 = null, oA8 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = new int[] {arg6, arg7, arg8, arg9};
                    i0 = api.W4.ApplyConfigExtensions.g(o0);
                    o1 = "getContext(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = ((api.android.view.View) arg1).getPaddingStart();
                    arg6 = api.y3.DimensionExtensions.c(o0, arg6, i2);
                    o0 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = ((api.android.view.View) arg1).getPaddingTop();
                    arg7 = api.y3.DimensionExtensions.c(o0, arg7, i2);
                    o0 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = ((api.android.view.View) arg1).getPaddingEnd();
                    arg8 = api.y3.DimensionExtensions.c(o0, arg8, i2);
                    o0 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = ((api.android.view.View) arg1).getPaddingBottom();
                    arg9 = api.y3.DimensionExtensions.c(o0, arg9, i2);
                    ((api.android.view.View) arg1).setPaddingRelative(arg6, arg7, arg8, arg9);
                case 2:
                    oA5 = ((api.android.view.View) arg1).getLayoutParams();
                    arg7 = (oA5 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    arg8 = 0;
                    oA7 = null;
                    if (arg7 == 0) { block = 4; continue; }
                case 3:
                    oA5 = bridge.Runtime.cast(oA5, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 5; continue;
                case 4:
                    oA5 = oA7;
                case 5:
                    if (oA5 == null) { block = 34; continue; }
                case 6:
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA6, o1);
                    arg9 = ((api.android.view.ViewGroup$MarginLayoutParams) oA5).getMarginStart();
                    arg7 = api.y3.DimensionExtensions.c(oA6, arg2, arg9);
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA5).setMarginStart(arg7);
                case 8:
                    if (arg4 == 0) { block = 10; continue; }
                case 9:
                    oA6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA6, o1);
                    arg9 = ((api.android.view.ViewGroup$MarginLayoutParams) oA5).getMarginEnd();
                    arg7 = api.y3.DimensionExtensions.c(oA6, arg4, arg9);
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA5).setMarginEnd(arg7);
                case 10:
                    oA6 = new int[] {arg3, arg5, arg2, arg4};
                    arg7 = api.W4.ApplyConfigExtensions.g(oA6);
                    if (arg7 == 0) { block = 35; continue; }
                case 11:
                    oA6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA6, o1);
                    oA8 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (oA8 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    oA8 = bridge.Runtime.cast(oA8, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 14; continue;
                case 13:
                    oA8 = oA7;
                case 14:
                    i0 = 0;
                    o0 = null;
                    if (oA8 == null) { block = 16; continue; }
                case 15:
                    arg9 = ((api.android.view.ViewGroup$MarginLayoutParams) oA8).leftMargin;
                    block = 17; continue;
                case 16:
                    arg9 = i0;
                case 17:
                    arg2 = api.y3.DimensionExtensions.c(oA6, arg2, arg9);
                    oA6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA6, o1);
                    oA8 = ((api.android.view.View) arg1).getLayoutParams();
                    i2 = (oA8 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    oA8 = bridge.Runtime.cast(oA8, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 20; continue;
                case 19:
                    oA8 = oA7;
                case 20:
                    if (oA8 == null) { block = 22; continue; }
                case 21:
                    arg9 = ((api.android.view.ViewGroup$MarginLayoutParams) oA8).topMargin;
                    block = 23; continue;
                case 22:
                    arg9 = i0;
                case 23:
                    arg3 = api.y3.DimensionExtensions.c(oA6, arg3, arg9);
                    oA6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA6, o1);
                    oA8 = ((api.android.view.View) arg1).getLayoutParams();
                    i2 = (oA8 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    oA8 = bridge.Runtime.cast(oA8, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 26; continue;
                case 25:
                    oA8 = oA7;
                case 26:
                    if (oA8 == null) { block = 28; continue; }
                case 27:
                    arg9 = ((api.android.view.ViewGroup$MarginLayoutParams) oA8).rightMargin;
                    block = 29; continue;
                case 28:
                    arg9 = i0;
                case 29:
                    arg4 = api.y3.DimensionExtensions.c(oA6, arg4, arg9);
                    oA6 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA6, o1);
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg9 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (arg9 == 0) { block = 31; continue; }
                case 30:
                    oA7 = arg1;
                    oA7 = bridge.Runtime.cast(oA7, api.android.view.ViewGroup$MarginLayoutParams.class);
                case 31:
                    if (oA7 == null) { block = 33; continue; }
                case 32:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) oA7).bottomMargin;
                case 33:
                    iA0 = api.y3.DimensionExtensions.c(oA6, arg5, i0);
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA5).setMargins(arg2, arg3, arg4, iA0);
                    block = 35; continue;
                case 34:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    oA1 = "Layout params is not \'ViewGroup.MarginLayoutParams\' during applying of margin padding config";
                    ((api.C3.AsyncLoggerDecorator) arg1).warn(oA1);
                case 35:
                    return;
            }
        }
    }

    /** e(Landroid/view/View;IIIIIIIIILjava/lang/Object;)V */
    public static void e(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, Object arg11) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA10 = arg10 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA10 == 0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                case 2:
                    iA10 = arg10 & 2;
                    if (iA10 == 0) { block = 4; continue; }
                case 3:
                    arg3 = i0;
                case 4:
                    iA10 = arg10 & 4;
                    if (iA10 == 0) { block = 6; continue; }
                case 5:
                    arg4 = i0;
                case 6:
                    iA10 = arg10 & 8;
                    if (iA10 == 0) { block = 8; continue; }
                case 7:
                    arg5 = i0;
                case 8:
                    iA10 = arg10 & 16;
                    if (iA10 == 0) { block = 10; continue; }
                case 9:
                    arg6 = i0;
                case 10:
                    iA10 = arg10 & 32;
                    if (iA10 == 0) { block = 12; continue; }
                case 11:
                    arg7 = i0;
                case 12:
                    iA10 = arg10 & 64;
                    if (iA10 == 0) { block = 14; continue; }
                case 13:
                    arg8 = i0;
                case 14:
                    arg10 = arg10 & 128;
                    if (arg10 == 0) { block = 16; continue; }
                case 15:
                    arg9 = i0;
                case 16:
                    api.W4.ApplyConfigExtensions.d(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
                    return;
            }
        }
    }

    /** f(Landroid/view/View;I)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 15; continue; }
                case 4:
                    i1 = 0x10103b5;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).getMarginStart();
                    i1 = api.W4.ApplyConfigExtensions.h(arg1, i1, arg2, i3);
                    o3 = ((api.android.view.View) arg1).getLayoutParams();
                    i4 = (o3 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 7; continue;
                case 6:
                    o3 = o2;
                case 7:
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).topMargin;
                    block = 10; continue;
                case 9:
                    i3 = i4;
                case 10:
                    i5 = 0x10103b6;
                    i6 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).getMarginEnd();
                    i5 = api.W4.ApplyConfigExtensions.h(arg1, i5, arg2, i6);
                    o6 = ((api.android.view.View) arg1).getLayoutParams();
                    i7 = (o6 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    o2 = o6;
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup$MarginLayoutParams.class);
                case 12:
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).bottomMargin;
                case 14:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).setMargins(i1, i3, i5, i4);
                case 15:
                    i0 = 0x10103b3;
                    i1 = ((api.android.view.View) arg1).getPaddingStart();
                    i0 = api.W4.ApplyConfigExtensions.h(arg1, i0, arg2, i1);
                    i1 = ((api.android.view.View) arg1).getPaddingTop();
                    i2 = 0x10103b4;
                    i3 = ((api.android.view.View) arg1).getPaddingEnd();
                    arg2 = api.W4.ApplyConfigExtensions.h(arg1, i2, arg2, i3);
                    i2 = ((api.android.view.View) arg1).getPaddingBottom();
                    ((api.android.view.View) arg1).setPaddingRelative(i0, i1, arg2, i2);
                    return;
            }
        }
    }

    /** g([I)Z */
    public static int g(Object ints) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(ints);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = ((int[]) ints)[i2];
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** h(Landroid/view/View;III)I */
    public static int h(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        arg1 = ((api.android.view.View) arg1).getContext();
        oA1 = new int[] {arg2};
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg3, oA1);
        oA1 = "obtainStyledAttributes(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, oA1);
        arg2 = 0;
        oA1 = null;
        arg2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg2, arg4);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return arg2;
    }

    /** i(FFLkotlin/jvm/functions/Function1;)V */
    public static void i(float unknownValue, float value, Object setter) throws Throwable {
        int bits0 = Float.floatToRawIntBits(unknownValue);
        int bits1 = Float.floatToRawIntBits(value);
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits0));
                    if (bits0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    oA0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits1));
                    ((api.kotlin.jvm.functions.Function1) setter).invoke(oA0);
                case 3:
                    return;
            }
        }
    }

    /** j(IILkotlin/jvm/functions/Function1;)V */
    public static void j(int unknownValue, int value, Object setter) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value == unknownValue) { block = 2; continue; }
                case 1:
                    oA0 = api.java.lang.Integer.valueOf(value);
                    ((api.kotlin.jvm.functions.Function1) setter).invoke(oA0);
                case 2:
                    return;
            }
        }
    }
}
