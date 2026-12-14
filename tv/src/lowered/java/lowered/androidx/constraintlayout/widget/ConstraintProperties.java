package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ConstraintProperties */
public final class ConstraintProperties {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int END = 7;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int WRAP_CONTENT = -2;
    /** Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams; */
    public Object mParams;
    /** Landroid/view/View; */
    public Object mView;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams = o0;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Only children of ConstraintLayout.LayoutParams supported";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** sideToString(I)Ljava/lang/String; */
    public static Object sideToString(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    oA1 = "undefined";
                    return oA1;
                case 2:
                    oA1 = "end";
                    return oA1;
                case 3:
                    oA1 = "start";
                    return oA1;
                case 4:
                    oA1 = "baseline";
                    return oA1;
                case 5:
                    oA1 = "bottom";
                    return oA1;
                case 6:
                    oA1 = "top";
                    return oA1;
                case 7:
                    oA1 = "right";
                    return oA1;
                case 8:
                    oA1 = "left";
                    return oA1;
            }
        }
    }

    /** addToHorizontalChain(II)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object addToHorizontalChain(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i1, arg1, i2, i3);
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    i2 = i0;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg2, i2, i3);
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o2 = ((api.android.view.View) o2).getParent();
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    oA1 = ((api.android.view.View) o2).findViewById(arg1);
                    o2 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o2).$init(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    arg1 = ((api.android.view.View) oA1).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o2).connect(i0, arg1, i1, i3);
                case 8:
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    oA1 = ((api.android.view.View) oA1).getParent();
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.ViewGroup.class);
                    oA1 = ((api.android.view.View) oA1).findViewById(arg2);
                    oA2 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) oA2).$init(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    arg1 = ((api.android.view.View) oA1).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) oA2).connect(i1, arg1, i0, i3);
                case 10:
                    return self;
            }
        }
    }

    /** addToHorizontalChainRTL(II)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object addToHorizontalChainRTL(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 7;
                    i1 = 6;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i1, arg1, i2, i3);
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    i2 = i0;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg2, i2, i3);
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o2 = ((api.android.view.View) o2).getParent();
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    oA1 = ((api.android.view.View) o2).findViewById(arg1);
                    o2 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o2).$init(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    arg1 = ((api.android.view.View) oA1).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o2).connect(i0, arg1, i1, i3);
                case 8:
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    oA1 = ((api.android.view.View) oA1).getParent();
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.ViewGroup.class);
                    oA1 = ((api.android.view.View) oA1).findViewById(arg2);
                    oA2 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) oA2).$init(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    arg1 = ((api.android.view.View) oA1).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) oA2).connect(i1, arg1, i0, i3);
                case 10:
                    return self;
            }
        }
    }

    /** addToVerticalChain(II)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object addToVerticalChain(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 3;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i1, arg1, i2, i3);
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    i2 = i0;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg2, i2, i3);
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o2 = ((api.android.view.View) o2).getParent();
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    oA1 = ((api.android.view.View) o2).findViewById(arg1);
                    o2 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o2).$init(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    arg1 = ((api.android.view.View) oA1).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o2).connect(i0, arg1, i1, i3);
                case 8:
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    oA1 = ((api.android.view.View) oA1).getParent();
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.ViewGroup.class);
                    oA1 = ((api.android.view.View) oA1).findViewById(arg2);
                    oA2 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) oA2).$init(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    arg1 = ((api.android.view.View) oA1).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) oA2).connect(i1, arg1, i0, i3);
                case 10:
                    return self;
            }
        }
    }

    /** alpha(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object alpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(bits1));
        return self;
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        return;
    }

    /** center(IIIIIIF)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object center(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float arg7) throws Throwable {
        int bits7 = Float.floatToRawIntBits(arg7);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "margin must be > 0";
                    if (arg3 < 0) { block = 16; continue; }
                case 1:
                    if (arg6 < 0) { block = 15; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits7), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 14; continue; }
                case 3:
                    i0 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits7), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 14; continue; }
                case 4:
                    i0 = 2;
                    i1 = 1;
                    if (arg2 == i1) { block = 12; continue; }
                case 5:
                    if (arg2 != i0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    i0 = 7;
                    i1 = 6;
                    if (arg2 == i1) { block = 11; continue; }
                case 8:
                    if (arg2 != i0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = 3;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg1, arg2, arg3);
                    arg1 = 4;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(arg1, arg4, arg5, arg6);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).verticalBias = Float.intBitsToFloat(bits7);
                    block = 13; continue;
                case 11:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i1, arg1, arg2, arg3);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg4, arg5, arg6);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).horizontalBias = Float.intBitsToFloat(bits7);
                    block = 13; continue;
                case 12:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i1, arg1, arg2, arg3);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg4, arg5, arg6);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).horizontalBias = Float.intBitsToFloat(bits7);
                case 13:
                    return self;
                case 14:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "bias must be between 0 and 1 inclusive";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 15:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 16:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** centerHorizontally(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object centerHorizontally(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    i6 = 0;
                    o6 = null;
                    i7 = 0x3f000000;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    o0 = self;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o0).center(i1, i2, i3, i4, i5, i6, Float.intBitsToFloat(i7));
                    block = 3; continue;
                case 2:
                    i6 = 0;
                    o6 = null;
                    i7 = 0x3f000000;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i5 = 1;
                    o0 = self;
                    i1 = arg1;
                    i4 = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o0).center(i1, i2, i3, i4, i5, i6, Float.intBitsToFloat(i7));
                case 3:
                    return self;
            }
        }
    }

    /** centerHorizontally(IIIIIIF)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object centerHorizontally$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float arg7) throws Throwable {
        int bits7 = Float.floatToRawIntBits(arg7);
        Object oA1 = null;
        int i0 = 0;
        i0 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg1, arg2, arg3);
        arg1 = 2;
        ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(arg1, arg4, arg5, arg6);
        oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).horizontalBias = Float.intBitsToFloat(bits7);
        return self;
    }

    /** centerHorizontallyRtl(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object centerHorizontallyRtl(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    i6 = 0;
                    o6 = null;
                    i7 = 0x3f000000;
                    i1 = 0;
                    o1 = null;
                    i2 = 6;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 7;
                    o0 = self;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o0).center(i1, i2, i3, i4, i5, i6, Float.intBitsToFloat(i7));
                    block = 3; continue;
                case 2:
                    i6 = 0;
                    o6 = null;
                    i7 = 0x3f000000;
                    i2 = 7;
                    i3 = 0;
                    o3 = null;
                    i5 = 6;
                    o0 = self;
                    i1 = arg1;
                    i4 = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o0).center(i1, i2, i3, i4, i5, i6, Float.intBitsToFloat(i7));
                case 3:
                    return self;
            }
        }
    }

    /** centerHorizontallyRtl(IIIIIIF)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object centerHorizontallyRtl$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float arg7) throws Throwable {
        int bits7 = Float.floatToRawIntBits(arg7);
        Object oA1 = null;
        int i0 = 0;
        i0 = 6;
        ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg1, arg2, arg3);
        arg1 = 7;
        ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(arg1, arg4, arg5, arg6);
        oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).horizontalBias = Float.intBitsToFloat(bits7);
        return self;
    }

    /** centerVertically(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object centerVertically(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    i6 = 0;
                    o6 = null;
                    i7 = 0x3f000000;
                    i1 = 0;
                    o1 = null;
                    i2 = 3;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 4;
                    o0 = self;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o0).center(i1, i2, i3, i4, i5, i6, Float.intBitsToFloat(i7));
                    block = 3; continue;
                case 2:
                    i6 = 0;
                    o6 = null;
                    i7 = 0x3f000000;
                    i2 = 4;
                    i3 = 0;
                    o3 = null;
                    i5 = 3;
                    o0 = self;
                    i1 = arg1;
                    i4 = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o0).center(i1, i2, i3, i4, i5, i6, Float.intBitsToFloat(i7));
                case 3:
                    return self;
            }
        }
    }

    /** centerVertically(IIIIIIF)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object centerVertically$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float arg7) throws Throwable {
        int bits7 = Float.floatToRawIntBits(arg7);
        Object oA1 = null;
        int i0 = 0;
        i0 = 3;
        ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(i0, arg1, arg2, arg3);
        arg1 = 4;
        ((api.androidx.constraintlayout.widget.ConstraintProperties) self).connect(arg1, arg4, arg5, arg6);
        oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).verticalBias = Float.intBitsToFloat(bits7);
        return self;
    }

    /** connect(IIII)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object connect(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o6 = null, o7 = null, oA1 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    i2 = 6;
                    i3 = 7;
                    i4 = 4;
                    i5 = 3;
                    o6 = "right to ";
                    o7 = " undefined";
                    i8 = -1;
                    switch (arg1) {
                        case 1: block = 40; continue;
                        case 2: block = 34; continue;
                        case 3: block = 28; continue;
                        case 4: block = 22; continue;
                        case 5: block = 14; continue;
                        case 6: block = 8; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg1);
                    ((api.java.lang.StringBuilder) oA4).append(oA1);
                    oA1 = " to ";
                    ((api.java.lang.StringBuilder) oA4).append(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg3);
                    ((api.java.lang.StringBuilder) oA4).append(oA1);
                    oA1 = " unknown";
                    ((api.java.lang.StringBuilder) oA4).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 2:
                    if (arg3 != i3) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).endToEnd = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).endToStart = i8;
                    block = 6; continue;
                case 4:
                    if (arg3 != i2) { block = 7; continue; }
                case 5:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).endToStart = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).endToEnd = i8;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).setMarginEnd(arg4);
                    block = 45; continue;
                case 7:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o6);
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg3);
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(o7);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 8:
                    if (arg3 != i2) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).startToStart = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).startToEnd = i8;
                    block = 12; continue;
                case 10:
                    if (arg3 != i3) { block = 13; continue; }
                case 11:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).startToEnd = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).startToStart = i8;
                case 12:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).setMarginStart(arg4);
                    block = 45; continue;
                case 13:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o6);
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg3);
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(o7);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 14:
                    arg1 = 5;
                    if (arg3 != arg1) { block = 16; continue; }
                case 15:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBaseline = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToBottom = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToBottom = i8;
                case 16:
                    if (arg3 != i5) { block = 18; continue; }
                case 17:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToTop = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToBottom = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToBottom = i8;
                    block = 20; continue;
                case 18:
                    if (arg3 != i4) { block = 21; continue; }
                case 19:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBottom = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToBottom = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToBottom = i8;
                case 20:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineMargin = arg4;
                    block = 45; continue;
                case 21:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o6);
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg3);
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(o7);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 22:
                    if (arg3 != i4) { block = 24; continue; }
                case 23:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToBottom = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBaseline = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBottom = i8;
                    block = 26; continue;
                case 24:
                    if (arg3 != i5) { block = 27; continue; }
                case 25:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToTop = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToBottom = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBaseline = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBottom = i8;
                case 26:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).bottomMargin = arg4;
                    block = 45; continue;
                case 27:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o6);
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg3);
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(o7);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 28:
                    if (arg3 != i5) { block = 30; continue; }
                case 29:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToTop = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToBottom = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBaseline = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBottom = i8;
                    block = 32; continue;
                case 30:
                    if (arg3 != i4) { block = 33; continue; }
                case 31:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToBottom = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBaseline = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToTop = i8;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBottom = i8;
                case 32:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).topMargin = arg4;
                    block = 45; continue;
                case 33:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o6);
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg3);
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(o7);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 34:
                    if (arg3 != i1) { block = 36; continue; }
                case 35:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).rightToLeft = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).rightToRight = i8;
                    block = 38; continue;
                case 36:
                    if (arg3 != i0) { block = 39; continue; }
                case 37:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).rightToRight = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).rightToLeft = i8;
                case 38:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).rightMargin = arg4;
                    block = 45; continue;
                case 39:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o6);
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg3);
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(o7);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 40:
                    if (arg3 != i1) { block = 42; continue; }
                case 41:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).leftToLeft = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).leftToRight = i8;
                    block = 44; continue;
                case 42:
                    if (arg3 != i0) { block = 46; continue; }
                case 43:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).leftToRight = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).leftToLeft = i8;
                case 44:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).leftMargin = arg4;
                case 45:
                    return self;
                case 46:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA4 = "Left to ";
                    ((api.java.lang.StringBuilder) oA2).append(oA4);
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).sideToString(arg3);
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(o7);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** constrainDefaultHeight(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object constrainDefaultHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).matchConstraintDefaultHeight = arg1;
        return self;
    }

    /** constrainDefaultWidth(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object constrainDefaultWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).matchConstraintDefaultWidth = arg1;
        return self;
    }

    /** constrainHeight(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object constrainHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.android.view.ViewGroup$MarginLayoutParams) o0).height = arg1;
        return self;
    }

    /** constrainMaxHeight(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object constrainMaxHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).matchConstraintMaxHeight = arg1;
        return self;
    }

    /** constrainMaxWidth(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object constrainMaxWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).matchConstraintMaxWidth = arg1;
        return self;
    }

    /** constrainMinHeight(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object constrainMinHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).matchConstraintMinHeight = arg1;
        return self;
    }

    /** constrainMinWidth(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object constrainMinWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).matchConstraintMinWidth = arg1;
        return self;
    }

    /** constrainWidth(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object constrainWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.android.view.ViewGroup$MarginLayoutParams) o0).width = arg1;
        return self;
    }

    /** dimensionRatio(Ljava/lang/String;)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object dimensionRatio(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).dimensionRatio = arg1;
        return self;
    }

    /** elevation(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object elevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setElevation(Float.intBitsToFloat(bits1));
        return self;
    }

    /** goneMargin(II)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object goneMargin(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "unknown constraint";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneEndMargin = arg2;
                    block = 9; continue;
                case 3:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneStartMargin = arg2;
                    block = 9; continue;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "baseline does not support margins";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneBottomMargin = arg2;
                    block = 9; continue;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneTopMargin = arg2;
                    block = 9; continue;
                case 7:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneRightMargin = arg2;
                    block = 9; continue;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneLeftMargin = arg2;
                case 9:
                    return self;
            }
        }
    }

    /** horizontalBias(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object horizontalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).horizontalBias = Float.intBitsToFloat(bits1);
        return self;
    }

    /** horizontalChainStyle(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object horizontalChainStyle(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).horizontalChainStyle = arg1;
        return self;
    }

    /** horizontalWeight(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object horizontalWeight(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).horizontalWeight = Float.intBitsToFloat(bits1);
        return self;
    }

    /** margin(II)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object margin(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "unknown constraint";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).setMarginEnd(arg2);
                    block = 9; continue;
                case 3:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).setMarginStart(arg2);
                    block = 9; continue;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "baseline does not support margins";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).bottomMargin = arg2;
                    block = 9; continue;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).topMargin = arg2;
                    block = 9; continue;
                case 7:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).rightMargin = arg2;
                    block = 9; continue;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).leftMargin = arg2;
                case 9:
                    return self;
            }
        }
    }

    /** removeConstraints(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object removeConstraints(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    i1 = -1;
                    switch (arg1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "unknown constraint";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).endToStart = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).endToEnd = i1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).setMarginEnd(i1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneEndMargin = i0;
                    block = 9; continue;
                case 3:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).startToEnd = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).startToStart = i1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).setMarginStart(i1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneStartMargin = i0;
                    block = 9; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).baselineToBaseline = i1;
                    block = 9; continue;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToTop = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).bottomToBottom = i1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).bottomMargin = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneBottomMargin = i0;
                    block = 9; continue;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToBottom = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).topToTop = i1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).topMargin = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneTopMargin = i0;
                    block = 9; continue;
                case 7:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).rightToRight = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).rightToLeft = i1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).rightMargin = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneRightMargin = i0;
                    block = 9; continue;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).leftToRight = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).leftToLeft = i1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) oA1).leftMargin = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).goneLeftMargin = i0;
                case 9:
                    return self;
            }
        }
    }

    /** removeFromHorizontalChain()Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object removeFromHorizontalChain(Object self) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).leftToRight;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).rightToLeft;
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    if (i1 != i4) { block = 15; continue; }
                case 1:
                    if (i2 == i4) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).startToEnd;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).endToStart;
                    i5 = 6;
                    i6 = 7;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    if (i0 == i4) { block = 14; continue; }
                case 5:
                    o7 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o7 = ((api.android.view.View) o7).getParent();
                    o7 = bridge.Runtime.cast(o7, api.android.view.ViewGroup.class);
                    o7 = ((api.android.view.View) o7).findViewById(i2);
                    o8 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o8).$init(o7);
                    o7 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o7 = ((api.android.view.View) o7).getParent();
                    o7 = bridge.Runtime.cast(o7, api.android.view.ViewGroup.class);
                    o7 = ((api.android.view.View) o7).findViewById(i0);
                    o9 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o9).$init(o7);
                    o7 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    if (i2 == i4) { block = 8; continue; }
                case 6:
                    if (i0 == i4) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o8).connect(i6, i0, i5, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o9).connect(i5, i1, i6, i3);
                    block = 14; continue;
                case 8:
                    if (i1 != i4) { block = 10; continue; }
                case 9:
                    if (i0 == i4) { block = 14; continue; }
                case 10:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).rightToRight;
                    if (i0 == i4) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o8).connect(i6, i0, i6, i3);
                    block = 14; continue;
                case 12:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).leftToLeft;
                    if (i0 == i4) { block = 14; continue; }
                case 13:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o9).connect(i5, i0, i5, i3);
                case 14:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).removeConstraints(i5);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).removeConstraints(i6);
                    block = 25; continue;
                case 15:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o0 = ((api.android.view.View) o0).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    o5 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o5).$init(o0);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o0 = ((api.android.view.View) o0).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o0 = ((api.android.view.View) o0).findViewById(i2);
                    o6 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o6).$init(o0);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    i7 = 1;
                    i8 = 2;
                    if (i1 == i4) { block = 18; continue; }
                case 16:
                    if (i2 == i4) { block = 18; continue; }
                case 17:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o5).connect(i8, i2, i7, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o6).connect(i7, i1, i8, i3);
                    block = 24; continue;
                case 18:
                    if (i1 != i4) { block = 20; continue; }
                case 19:
                    if (i2 == i4) { block = 24; continue; }
                case 20:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).rightToRight;
                    if (i1 == i4) { block = 22; continue; }
                case 21:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o5).connect(i8, i1, i8, i3);
                    block = 24; continue;
                case 22:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).leftToLeft;
                    if (i0 == i4) { block = 24; continue; }
                case 23:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o6).connect(i7, i0, i7, i3);
                case 24:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).removeConstraints(i7);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).removeConstraints(i8);
                case 25:
                    return self;
            }
        }
    }

    /** removeFromVerticalChain()Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object removeFromVerticalChain(Object self) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).topToBottom;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).bottomToTop;
                    i2 = 3;
                    i3 = 4;
                    i4 = -1;
                    if (i1 != i4) { block = 2; continue; }
                case 1:
                    if (i0 == i4) { block = 11; continue; }
                case 2:
                    o5 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o5 = ((api.android.view.View) o5).getParent();
                    o5 = bridge.Runtime.cast(o5, api.android.view.ViewGroup.class);
                    o5 = ((api.android.view.View) o5).findViewById(i1);
                    o6 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o6).$init(o5);
                    o5 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
                    o5 = ((api.android.view.View) o5).getParent();
                    o5 = bridge.Runtime.cast(o5, api.android.view.ViewGroup.class);
                    o5 = ((api.android.view.View) o5).findViewById(i0);
                    o7 = api.androidx.constraintlayout.widget.ConstraintProperties.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o7).$init(o5);
                    o5 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
                    i8 = 0;
                    o8 = null;
                    if (i1 == i4) { block = 5; continue; }
                case 3:
                    if (i0 == i4) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o6).connect(i3, i0, i2, i8);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o7).connect(i2, i1, i3, i8);
                    block = 11; continue;
                case 5:
                    if (i1 != i4) { block = 7; continue; }
                case 6:
                    if (i0 == i4) { block = 11; continue; }
                case 7:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).bottomToBottom;
                    if (i0 == i4) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o6).connect(i3, i0, i3, i8);
                    block = 11; continue;
                case 9:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).topToTop;
                    if (i0 == i4) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) o7).connect(i2, i0, i2, i8);
                case 11:
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).removeConstraints(i2);
                    ((api.androidx.constraintlayout.widget.ConstraintProperties) self).removeConstraints(i3);
                    return self;
            }
        }
    }

    /** rotation(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object rotation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setRotation(Float.intBitsToFloat(bits1));
        return self;
    }

    /** rotationX(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object rotationX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setRotationX(Float.intBitsToFloat(bits1));
        return self;
    }

    /** rotationY(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object rotationY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setRotationY(Float.intBitsToFloat(bits1));
        return self;
    }

    /** scaleX(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object scaleX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setScaleY(Float.intBitsToFloat(bits1));
        return self;
    }

    /** scaleY(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object scaleY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        return self;
    }

    /** transformPivot(FF)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object transformPivot(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setPivotX(Float.intBitsToFloat(bits1));
        oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) oA1).setPivotY(Float.intBitsToFloat(bits2));
        return self;
    }

    /** transformPivotX(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object transformPivotX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setPivotX(Float.intBitsToFloat(bits1));
        return self;
    }

    /** transformPivotY(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object transformPivotY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setPivotY(Float.intBitsToFloat(bits1));
        return self;
    }

    /** translation(FF)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object translation(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(bits1));
        oA1 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) oA1).setTranslationY(Float.intBitsToFloat(bits2));
        return self;
    }

    /** translationX(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object translationX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(bits1));
        return self;
    }

    /** translationY(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object translationY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(bits1));
        return self;
    }

    /** translationZ(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object translationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setTranslationZ(Float.intBitsToFloat(bits1));
        return self;
    }

    /** verticalBias(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object verticalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).verticalBias = Float.intBitsToFloat(bits1);
        return self;
    }

    /** verticalChainStyle(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object verticalChainStyle(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).verticalChainStyle = arg1;
        return self;
    }

    /** verticalWeight(F)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object verticalWeight(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mParams;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).verticalWeight = Float.intBitsToFloat(bits1);
        return self;
    }

    /** visibility(I)Landroidx/constraintlayout/widget/ConstraintProperties; */
    public static Object visibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintProperties) self).mView;
        ((api.android.view.View) o0).setVisibility(arg1);
        return self;
    }
}
