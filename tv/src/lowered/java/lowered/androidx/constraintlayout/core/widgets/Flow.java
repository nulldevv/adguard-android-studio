package lowered.androidx.constraintlayout.core.widgets;

/** Flow.java (androidx.constraintlayout.core.widgets.Flow) */
public final class Flow {
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static int WRAP_NONE;
    /** [Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object[] mAlignedBiggestElementsInCols;
    /** [Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object[] mAlignedBiggestElementsInRows;
    /** [I */
    public int[] mAlignedDimensions;
    /** Ljava/util/ArrayList; */
    public Object mChainList;
    /** [Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object[] mDisplayedWidgets;
    public int mDisplayedWidgetsCount;
    public float mFirstHorizontalBias;
    public int mFirstHorizontalStyle;
    public float mFirstVerticalBias;
    public int mFirstVerticalStyle;
    public int mHorizontalAlign;
    public float mHorizontalBias;
    public int mHorizontalGap;
    public int mHorizontalStyle;
    public float mLastHorizontalBias;
    public int mLastHorizontalStyle;
    public float mLastVerticalBias;
    public int mLastVerticalStyle;
    public int mMaxElementsWrap;
    public int mOrientation;
    public int mVerticalAlign;
    public float mVerticalBias;
    public int mVerticalGap;
    public int mVerticalStyle;
    public int mWrapMode;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalStyle = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalStyle = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstHorizontalStyle = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstVerticalStyle = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastHorizontalStyle = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastVerticalStyle = i0;
        i1 = 0x3f000000;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalBias = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalBias = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstHorizontalBias = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstVerticalBias = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastHorizontalBias = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastVerticalBias = Float.intBitsToFloat(i1);
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalGap = i1;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalGap = i1;
        i2 = 2;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalAlign = i2;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalAlign = i2;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mWrapMode = i1;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mMaxElementsWrap = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mOrientation = i1;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mChainList = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows = o0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols = o0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedDimensions = o0;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mDisplayedWidgetsCount = i1;
        return;
    }

    /** access$000(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mHorizontalGap;
        return iA0;
    }

    /** access$100(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mVerticalGap;
        return iA0;
    }

    /** access$1000(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$1000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mFirstHorizontalStyle;
        return iA0;
    }

    /** access$1100(Landroidx/constraintlayout/core/widgets/Flow;)F */
    public static float access$1100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mFirstHorizontalBias);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1200(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$1200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mLastHorizontalStyle;
        return iA0;
    }

    /** access$1300(Landroidx/constraintlayout/core/widgets/Flow;)F */
    public static float access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mLastHorizontalBias);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1400(Landroidx/constraintlayout/core/widgets/Flow;)F */
    public static float access$1400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mVerticalBias);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1500(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$1500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mFirstVerticalStyle;
        return iA0;
    }

    /** access$1600(Landroidx/constraintlayout/core/widgets/Flow;)F */
    public static float access$1600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mFirstVerticalBias);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1700(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$1700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mLastVerticalStyle;
        return iA0;
    }

    /** access$1800(Landroidx/constraintlayout/core/widgets/Flow;)F */
    public static float access$1800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mLastVerticalBias);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1900(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$1900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mHorizontalAlign;
        return iA0;
    }

    /** access$200(Landroidx/constraintlayout/core/widgets/Flow;Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)I */
    public static int access$200(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).getWidgetWidth(arg2, arg3);
        return iA0;
    }

    /** access$300(Landroidx/constraintlayout/core/widgets/Flow;Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)I */
    public static int access$300(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).getWidgetHeight(arg2, arg3);
        return iA0;
    }

    /** access$400(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mDisplayedWidgetsCount;
        return iA0;
    }

    /** access$500(Landroidx/constraintlayout/core/widgets/Flow;)[Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object access$500(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mDisplayedWidgets;
        return arg1;
    }

    /** access$600(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mVerticalStyle;
        return iA0;
    }

    /** access$700(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mVerticalAlign;
        return iA0;
    }

    /** access$800(Landroidx/constraintlayout/core/widgets/Flow;)I */
    public static int access$800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mHorizontalStyle;
        return iA0;
    }

    /** access$900(Landroidx/constraintlayout/core/widgets/Flow;)F */
    public static float access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mHorizontalBias);
        return Float.intBitsToFloat(iA0);
    }

    /** createAlignedConstraints(Z)V */
    public static void createAlignedConstraints(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedDimensions;
                    if (o0 == null) { block = 55; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols;
                    if (o0 == null) { block = 55; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 55; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 5:
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mDisplayedWidgetsCount;
                    if (i1 >= i2) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mDisplayedWidgets;
                    o2 = ((Object[]) o2)[i1];
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).resetAnchors();
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedDimensions;
                    i2 = ((int[]) o1)[i0];
                    i3 = 1;
                    i1 = ((int[]) o1)[i3];
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalBias);
                    i5 = 0;
                    o5 = null;
                    i6 = i0;
                case 8:
                    i7 = 8;
                    if (i6 >= i2) { block = 24; continue; }
                case 9:
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    i4 = i2 - i6;
                    i4 = i4 - i3;
                    i8 = 0x3f800000;
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalBias);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i9));
                    block = 12; continue;
                case 11:
                    i8 = i4;
                    i4 = i6;
                case 12:
                    o9 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols;
                    o4 = ((Object[]) o9)[i4];
                    if (o4 == null) { block = 23; continue; }
                case 13:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getVisibility();
                    if (i9 != i7) { block = 15; continue; }
                case 14:
                    block = 23; continue;
                case 15:
                    if (i6 != 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mLeft;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    i10 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingLeft();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).connect(o7, o9, i10);
                    i7 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalStyle;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setHorizontalChainStyle(i7);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setHorizontalBiasPercent(Float.intBitsToFloat(i8));
                case 17:
                    i7 = i2 + -1;
                    if (i6 != i7) { block = 19; continue; }
                case 18:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mRight;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    i10 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingRight();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).connect(o7, o9, i10);
                case 19:
                    if (i6 <= 0) { block = 22; continue; }
                case 20:
                    if (o5 == null) { block = 22; continue; }
                case 21:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mLeft;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mRight;
                    i10 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalGap;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).connect(o7, o9, i10);
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mRight;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).connect(o7, o9, i0);
                case 22:
                    o5 = o4;
                case 23:
                    i6 = i6 + 1;
                    i4 = i8;
                    block = 8; continue;
                case 24:
                    arg1 = i0;
                case 25:
                    if (arg1 >= i1) { block = 38; continue; }
                case 26:
                    o4 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows;
                    o4 = ((Object[]) o4)[arg1];
                    if (o4 == null) { block = 37; continue; }
                case 27:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getVisibility();
                    if (i6 != i7) { block = 29; continue; }
                case 28:
                    block = 37; continue;
                case 29:
                    if (arg1 != 0) { block = 31; continue; }
                case 30:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mTop;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    i9 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingTop();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).connect(o6, o8, i9);
                    i6 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalStyle;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setVerticalChainStyle(i6);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalBias);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setVerticalBiasPercent(Float.intBitsToFloat(i6));
                case 31:
                    i6 = i1 + -1;
                    if (arg1 != i6) { block = 33; continue; }
                case 32:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mBottom;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    i9 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingBottom();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).connect(o6, o8, i9);
                case 33:
                    if (arg1 <= 0) { block = 36; continue; }
                case 34:
                    if (o5 == null) { block = 36; continue; }
                case 35:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mTop;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mBottom;
                    i9 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalGap;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).connect(o6, o8, i9);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mBottom;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).connect(o6, o8, i0);
                case 36:
                    o5 = o4;
                case 37:
                    arg1 = arg1 + 1;
                    block = 25; continue;
                case 38:
                    arg1 = i0;
                case 39:
                    if (arg1 >= i2) { block = 55; continue; }
                case 40:
                    i4 = i0;
                case 41:
                    if (i4 >= i1) { block = 54; continue; }
                case 42:
                    i5 = i4 * i2;
                    i5 = i5 + arg1;
                    i6 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mOrientation;
                    if (i6 != i3) { block = 44; continue; }
                case 43:
                    i5 = arg1 * i1;
                    i5 = i5 + i4;
                case 44:
                    o6 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mDisplayedWidgets;
                    i8 = java.lang.reflect.Array.getLength(o6);
                    if (i5 < i8) { block = 46; continue; }
                case 45:
                    block = 53; continue;
                case 46:
                    o5 = ((Object[]) o6)[i5];
                    if (o5 == null) { block = 53; continue; }
                case 47:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getVisibility();
                    if (i6 != i7) { block = 49; continue; }
                case 48:
                    block = 53; continue;
                case 49:
                    o6 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols;
                    o6 = ((Object[]) o6)[arg1];
                    o8 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows;
                    o8 = ((Object[]) o8)[i4];
                    if (o5 == o6) { block = 51; continue; }
                case 50:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mLeft;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).connect(o9, o10, i0);
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mRight;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).connect(o9, o6, i0);
                case 51:
                    if (o5 == o8) { block = 53; continue; }
                case 52:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mTop;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).connect(o6, o9, i0);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mBottom;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).connect(o6, o8, i0);
                case 53:
                    i4 = i4 + 1;
                    block = 41; continue;
                case 54:
                    arg1 = arg1 + 1;
                    block = 39; continue;
                case 55:
                    return;
            }
        }
    }

    /** getWidgetHeight(Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)I */
    public static int getWidgetHeight(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalDimensionBehaviour();
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o1 != o2) { block = 13; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintDefaultHeight;
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i0 = 2;
                    i2 = 1;
                    if (i1 != i0) { block = 9; continue; }
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintPercentHeight);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(arg2));
                    arg2 = (int) Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    if (arg2 == i0) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMeasureRequested(i2);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalDimensionBehaviour();
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    o3 = self;
                    o4 = arg1;
                    i8 = arg2;
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o3).measure(o4, o5, i6, o7, i8);
                case 8:
                    return arg2;
                case 9:
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    return iA1;
                case 11:
                    arg2 = 3;
                    if (i1 != arg2) { block = 13; continue; }
                case 12:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDimensionRatio);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(iA1));
                    iA1 = 0x3f000000;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(iA1));
                    iA1 = (int) Float.intBitsToFloat(arg2);
                    return iA1;
                case 13:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    return iA1;
            }
        }
    }

    /** getWidgetWidth(Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)I */
    public static int getWidgetWidth(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalDimensionBehaviour();
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o1 != o2) { block = 13; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintDefaultWidth;
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i0 = 2;
                    i2 = 1;
                    if (i1 != i0) { block = 9; continue; }
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintPercentWidth);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(arg2));
                    arg2 = (int) Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    if (arg2 == i0) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMeasureRequested(i2);
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalDimensionBehaviour();
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    o3 = self;
                    o4 = arg1;
                    i6 = arg2;
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o3).measure(o4, o5, i6, o7, i8);
                case 8:
                    return arg2;
                case 9:
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    return iA1;
                case 11:
                    arg2 = 3;
                    if (i1 != arg2) { block = 13; continue; }
                case 12:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDimensionRatio);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(iA1));
                    iA1 = 0x3f000000;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(iA1));
                    iA1 = (int) Float.intBitsToFloat(arg2);
                    return iA1;
                case 13:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    return iA1;
            }
        }
    }

    /** measureAligned([Landroidx/constraintlayout/core/widgets/ConstraintWidget;III[I)V */
    public static void measureAligned(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 != 0) { block = 13; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mMaxElementsWrap;
                    if (i1 > 0) { block = 12; continue; }
                case 2:
                    i1 = i0;
                    i2 = i1;
                    i3 = i2;
                case 3:
                    if (i2 >= arg2) { block = 12; continue; }
                case 4:
                    if (i2 <= 0) { block = 6; continue; }
                case 5:
                    i4 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalGap;
                    i3 = i3 + i4;
                case 6:
                    o4 = ((Object[]) arg1)[i2];
                    if (o4 != null) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i4 = ((api.androidx.constraintlayout.core.widgets.Flow) self).getWidgetWidth(o4, arg4);
                    i3 = i3 + i4;
                    if (i3 <= arg4) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i1 = i1 + 1;
                case 11:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 12:
                    i2 = i1;
                    i1 = i0;
                    block = 25; continue;
                case 13:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mMaxElementsWrap;
                    if (i1 > 0) { block = 24; continue; }
                case 14:
                    i1 = i0;
                    i2 = i1;
                    i3 = i2;
                case 15:
                    if (i2 >= arg2) { block = 24; continue; }
                case 16:
                    if (i2 <= 0) { block = 18; continue; }
                case 17:
                    i4 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalGap;
                    i3 = i3 + i4;
                case 18:
                    o4 = ((Object[]) arg1)[i2];
                    if (o4 != null) { block = 20; continue; }
                case 19:
                    block = 23; continue;
                case 20:
                    i4 = ((api.androidx.constraintlayout.core.widgets.Flow) self).getWidgetHeight(o4, arg4);
                    i3 = i3 + i4;
                    if (i3 <= arg4) { block = 22; continue; }
                case 21:
                    block = 24; continue;
                case 22:
                    i1 = i1 + 1;
                case 23:
                    i2 = i2 + 1;
                    block = 15; continue;
                case 24:
                    i2 = i0;
                case 25:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedDimensions;
                    if (o3 != null) { block = 27; continue; }
                case 26:
                    i3 = 2;
                    o3 = new int[i3];
                    ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedDimensions = o3;
                case 27:
                    i3 = 1;
                    if (i1 != 0) { block = 29; continue; }
                case 28:
                    if (arg3 == i3) { block = 31; continue; }
                case 29:
                    if (i2 != 0) { block = 32; continue; }
                case 30:
                    if (arg3 != 0) { block = 32; continue; }
                case 31:
                    i4 = i3;
                    block = 33; continue;
                case 32:
                    i4 = i0;
                case 33:
                    if (i4 != 0) { block = 86; continue; }
                case 34:
                    if (arg3 != 0) { block = 36; continue; }
                case 35:
                    i1 = Float.floatToRawIntBits((float) arg2);
                    i5 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i5));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l5)));
                    i1 = (int) Double.longBitsToDouble(l5);
                    block = 37; continue;
                case 36:
                    i2 = Float.floatToRawIntBits((float) arg2);
                    i5 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i5));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l5)));
                    i2 = (int) Double.longBitsToDouble(l5);
                case 37:
                    o5 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols;
                    i6 = 0;
                    o6 = null;
                    if (o5 == null) { block = 41; continue; }
                case 38:
                    i7 = java.lang.reflect.Array.getLength(o5);
                    if (i7 >= i2) { block = 40; continue; }
                case 39:
                    block = 41; continue;
                case 40:
                    api.java.util.Arrays.fill(o5, o6);
                    block = 42; continue;
                case 41:
                    o5 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[i2];
                    ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols = o5;
                case 42:
                    o5 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows;
                    if (o5 == null) { block = 46; continue; }
                case 43:
                    i7 = java.lang.reflect.Array.getLength(o5);
                    if (i7 >= i1) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    api.java.util.Arrays.fill(o5, o6);
                    block = 47; continue;
                case 46:
                    o5 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[i1];
                    ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows = o5;
                case 47:
                    i5 = i0;
                case 48:
                    if (i5 >= i2) { block = 65; continue; }
                case 49:
                    i6 = i0;
                case 50:
                    if (i6 >= i1) { block = 64; continue; }
                case 51:
                    i7 = i6 * i2;
                    i7 = i7 + i5;
                    if (arg3 != i3) { block = 53; continue; }
                case 52:
                    i7 = i5 * i1;
                    i7 = i7 + i6;
                case 53:
                    i8 = java.lang.reflect.Array.getLength(arg1);
                    if (i7 < i8) { block = 55; continue; }
                case 54:
                    block = 63; continue;
                case 55:
                    o7 = ((Object[]) arg1)[i7];
                    if (o7 != null) { block = 57; continue; }
                case 56:
                    block = 63; continue;
                case 57:
                    i8 = ((api.androidx.constraintlayout.core.widgets.Flow) self).getWidgetWidth(o7, arg4);
                    o9 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols;
                    o9 = ((Object[]) o9)[i5];
                    if (o9 == null) { block = 59; continue; }
                case 58:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).getWidth();
                    if (i9 >= i8) { block = 60; continue; }
                case 59:
                    o8 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols;
                    ((Object[]) o8)[i5] = o7;
                case 60:
                    i8 = ((api.androidx.constraintlayout.core.widgets.Flow) self).getWidgetHeight(o7, arg4);
                    o9 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows;
                    o9 = ((Object[]) o9)[i6];
                    if (o9 == null) { block = 62; continue; }
                case 61:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).getHeight();
                    if (i9 >= i8) { block = 63; continue; }
                case 62:
                    o8 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows;
                    ((Object[]) o8)[i6] = o7;
                case 63:
                    i6 = i6 + 1;
                    block = 50; continue;
                case 64:
                    i5 = i5 + 1;
                    block = 48; continue;
                case 65:
                    i5 = i0;
                    i6 = i5;
                case 66:
                    if (i5 >= i2) { block = 72; continue; }
                case 67:
                    o7 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInCols;
                    o7 = ((Object[]) o7)[i5];
                    if (o7 == null) { block = 71; continue; }
                case 68:
                    if (i5 <= 0) { block = 70; continue; }
                case 69:
                    i8 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalGap;
                    i6 = i6 + i8;
                case 70:
                    i7 = ((api.androidx.constraintlayout.core.widgets.Flow) self).getWidgetWidth(o7, arg4);
                    i6 = i6 + i7;
                case 71:
                    i5 = i5 + 1;
                    block = 66; continue;
                case 72:
                    i5 = i0;
                    i7 = i5;
                case 73:
                    if (i5 >= i1) { block = 79; continue; }
                case 74:
                    o8 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedBiggestElementsInRows;
                    o8 = ((Object[]) o8)[i5];
                    if (o8 == null) { block = 78; continue; }
                case 75:
                    if (i5 <= 0) { block = 77; continue; }
                case 76:
                    i9 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalGap;
                    i7 = i7 + i9;
                case 77:
                    i8 = ((api.androidx.constraintlayout.core.widgets.Flow) self).getWidgetHeight(o8, arg4);
                    i7 = i7 + i8;
                case 78:
                    i5 = i5 + 1;
                    block = 73; continue;
                case 79:
                    ((int[]) arg5)[i0] = i6;
                    ((int[]) arg5)[i3] = i7;
                    if (arg3 != 0) { block = 83; continue; }
                case 80:
                    if (i6 <= arg4) { block = 31; continue; }
                case 81:
                    if (i2 <= i3) { block = 31; continue; }
                case 82:
                    i2 = i2 + -1;
                    block = 33; continue;
                case 83:
                    if (i7 <= arg4) { block = 31; continue; }
                case 84:
                    if (i1 <= i3) { block = 31; continue; }
                case 85:
                    i1 = i1 + -1;
                    block = 33; continue;
                case 86:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mAlignedDimensions;
                    ((int[]) arg1)[i0] = i2;
                    ((int[]) arg1)[i3] = i1;
                    return;
            }
        }
    }

    /** measureChainWrap([Landroidx/constraintlayout/core/widgets/ConstraintWidget;III[I)V */
    public static void measureChainWrap(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o21 = null, o23 = null, o24 = null, o26 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i25 = 0, i27 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    i9 = arg2;
                    i15 = arg4;
                    if (i9 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    ((api.java.util.ArrayList) o0).clear();
                    o10 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.$allocate();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mLeft;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mRight;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    o0 = o10;
                    o1 = self;
                    i2 = arg3;
                    i7 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).$init(o1, i2, o3, o4, o5, o6, i7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    ((api.java.util.ArrayList) o0).add(o10);
                    i20 = 1;
                    i21 = 0;
                    o21 = null;
                    if (arg3 != 0) { block = 23; continue; }
                case 3:
                    i0 = i21;
                    i1 = i0;
                    i11 = i1;
                case 4:
                    if (i11 >= i9) { block = 43; continue; }
                case 5:
                    o12 = ((Object[]) arg1)[i11];
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).getWidgetWidth(o12, i15);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).getHorizontalDimensionBehaviour();
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o2 != o3) { block = 7; continue; }
                case 6:
                    i0 = i0 + 1;
                case 7:
                    i14 = i0;
                    if (i1 == i15) { block = 9; continue; }
                case 8:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mHorizontalGap;
                    i0 = i0 + i1;
                    i0 = i0 + i13;
                    if (i0 <= i15) { block = 11; continue; }
                case 9:
                    o0 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.access$2000(o10);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = i20;
                    block = 12; continue;
                case 11:
                    i0 = i21;
                case 12:
                    if (i0 != 0) { block = 17; continue; }
                case 13:
                    if (i11 <= 0) { block = 17; continue; }
                case 14:
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mMaxElementsWrap;
                    if (i2 <= 0) { block = 17; continue; }
                case 15:
                    i2 = i11 % i2;
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    o10 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.$allocate();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mLeft;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mRight;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    o0 = o10;
                    o1 = self;
                    i2 = arg3;
                    i7 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).$init(o1, i2, o3, o4, o5, o6, i7);
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o10).setStartIndex(i11);
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    ((api.java.util.ArrayList) o0).add(o10);
                case 19:
                    i1 = i13;
                    block = 22; continue;
                case 20:
                    if (i11 <= 0) { block = 19; continue; }
                case 21:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mHorizontalGap;
                    i0 = i0 + i13;
                    i1 = i1 + i0;
                case 22:
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o10).add(o12);
                    i11 = i11 + 1;
                    i0 = i14;
                    block = 4; continue;
                case 23:
                    i0 = i21;
                    i1 = i0;
                    i11 = i1;
                case 24:
                    if (i11 >= i9) { block = 43; continue; }
                case 25:
                    o12 = ((Object[]) arg1)[i11];
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).getWidgetHeight(o12, i15);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).getVerticalDimensionBehaviour();
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o2 != o3) { block = 27; continue; }
                case 26:
                    i0 = i0 + 1;
                case 27:
                    i14 = i0;
                    if (i1 == i15) { block = 29; continue; }
                case 28:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mVerticalGap;
                    i0 = i0 + i1;
                    i0 = i0 + i13;
                    if (i0 <= i15) { block = 31; continue; }
                case 29:
                    o0 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.access$2000(o10);
                    if (o0 == null) { block = 31; continue; }
                case 30:
                    i0 = i20;
                    block = 32; continue;
                case 31:
                    i0 = i21;
                case 32:
                    if (i0 != 0) { block = 37; continue; }
                case 33:
                    if (i11 <= 0) { block = 37; continue; }
                case 34:
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mMaxElementsWrap;
                    if (i2 <= 0) { block = 37; continue; }
                case 35:
                    i2 = i11 % i2;
                    if (i2 != 0) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    if (i0 == 0) { block = 40; continue; }
                case 38:
                    o10 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.$allocate();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mLeft;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mRight;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    o0 = o10;
                    o1 = self;
                    i2 = arg3;
                    i7 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).$init(o1, i2, o3, o4, o5, o6, i7);
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o10).setStartIndex(i11);
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    ((api.java.util.ArrayList) o0).add(o10);
                case 39:
                    i1 = i13;
                    block = 42; continue;
                case 40:
                    if (i11 <= 0) { block = 39; continue; }
                case 41:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mVerticalGap;
                    i0 = i0 + i13;
                    i1 = i1 + i0;
                case 42:
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o10).add(o12);
                    i11 = i11 + 1;
                    i0 = i14;
                    block = 24; continue;
                case 43:
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mLeft;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mRight;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    i6 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingLeft();
                    i7 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingTop();
                    i9 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingRight();
                    i10 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingBottom();
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHorizontalDimensionBehaviour();
                    o12 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o11 == o12) { block = 47; continue; }
                case 44:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getVerticalDimensionBehaviour();
                    if (o11 != o12) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    i11 = i21;
                    block = 48; continue;
                case 47:
                    i11 = i20;
                case 48:
                    if (i0 <= 0) { block = 56; continue; }
                case 49:
                    if (i11 == 0) { block = 56; continue; }
                case 50:
                    i0 = i21;
                case 51:
                    if (i0 >= i1) { block = 56; continue; }
                case 52:
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    o11 = ((api.java.util.ArrayList) o11).get(i0);
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.class);
                    if (arg3 != 0) { block = 54; continue; }
                case 53:
                    i12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o11).getWidth();
                    i12 = i15 - i12;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o11).measureMatchConstraints(i12);
                    block = 55; continue;
                case 54:
                    i12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o11).getHeight();
                    i12 = i15 - i12;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o11).measureMatchConstraints(i12);
                case 55:
                    i0 = i0 + 1;
                    block = 51; continue;
                case 56:
                    i22 = i7;
                    i0 = i9;
                    i12 = i21;
                    i13 = i12;
                    i14 = i13;
                    i7 = i6;
                    o6 = o3;
                    o3 = o2;
                    i2 = i10;
                case 57:
                    if (i14 >= i1) { block = 72; continue; }
                case 58:
                    o9 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    o9 = ((api.java.util.ArrayList) o9).get(i14);
                    o23 = o9;
                    o23 = bridge.Runtime.cast(o23, api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.class);
                    if (arg3 != 0) { block = 65; continue; }
                case 59:
                    i2 = i1 + -1;
                    if (i14 >= i2) { block = 61; continue; }
                case 60:
                    o2 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    i5 = i14 + 1;
                    o2 = ((api.java.util.ArrayList) o2).get(i5);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.class);
                    o2 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.access$2000(o2);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mTop;
                    i5 = i21;
                    block = 62; continue;
                case 61:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    i5 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingBottom();
                case 62:
                    o9 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.access$2000(o23);
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mBottom;
                    o9 = o23;
                    i10 = arg3;
                    o24 = o11;
                    o11 = o3;
                    arg1 = o3;
                    i3 = i12;
                    o12 = o6;
                    i6 = i13;
                    o13 = o4;
                    oA2 = o4;
                    i4 = i14;
                    o14 = o2;
                    i15 = i7;
                    i16 = i22;
                    i17 = i0;
                    i18 = i5;
                    i19 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o9).setup(i10, o11, o12, o13, o14, i15, i16, i17, i18, i19);
                    i9 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o23).getWidth();
                    i6 = api.java.lang.Math.max(i6, i9);
                    i9 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o23).getHeight();
                    i12 = i3 + i9;
                    if (i4 <= 0) { block = 64; continue; }
                case 63:
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mVerticalGap;
                    i12 = i12 + i3;
                case 64:
                    o3 = arg1;
                    i13 = i6;
                    i22 = i21;
                    o6 = o24;
                    o24 = oA2;
                    i27 = i5;
                    o5 = o2;
                    i2 = i27;
                    block = 71; continue;
                case 65:
                    arg1 = o3;
                    i3 = i12;
                    i0 = i13;
                    i4 = i14;
                    i9 = i1 + -1;
                    if (i4 >= i9) { block = 67; continue; }
                case 66:
                    o9 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    i14 = i4 + 1;
                    o9 = ((api.java.util.ArrayList) o9).get(i14);
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.class);
                    o9 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.access$2000(o9);
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mLeft;
                    o24 = o9;
                    i25 = i21;
                    block = 68; continue;
                case 67:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mRight;
                    i10 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingRight();
                    o24 = o9;
                    i25 = i10;
                case 68:
                    o9 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.access$2000(o23);
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mRight;
                    o9 = o23;
                    i10 = arg3;
                    o11 = arg1;
                    o12 = o6;
                    o13 = o24;
                    o14 = o5;
                    o26 = o15;
                    i15 = i7;
                    i16 = i22;
                    i17 = i25;
                    i18 = i2;
                    i19 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o9).setup(i10, o11, o12, o13, o14, i15, i16, i17, i18, i19);
                    i7 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o23).getWidth();
                    i13 = i0 + i7;
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o23).getHeight();
                    i0 = api.java.lang.Math.max(i3, i0);
                    if (i4 <= 0) { block = 70; continue; }
                case 69:
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mHorizontalGap;
                    i13 = i13 + i3;
                case 70:
                    i12 = i0;
                    i7 = i21;
                    i0 = i25;
                    o3 = o26;
                case 71:
                    i14 = i4 + 1;
                    i15 = arg4;
                    o4 = o24;
                    block = 57; continue;
                case 72:
                    i3 = i12;
                    i0 = i13;
                    ((int[]) arg5)[i21] = i0;
                    ((int[]) arg5)[i20] = i3;
                    return;
            }
        }
    }

    /** measureNoWrap([Landroidx/constraintlayout/core/widgets/ConstraintWidget;III[I)V */
    public static void measureNoWrap(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    i9 = arg2;
                    if (i9 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i10 = 0;
                    o10 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o11 = api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.$allocate();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mLeft;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mRight;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    o0 = o11;
                    o1 = self;
                    i2 = arg3;
                    i7 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).$init(o1, i2, o3, o4, o5, o6, i7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    ((api.java.util.ArrayList) o0).add(o11);
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow) o8).mChainList;
                    o0 = ((api.java.util.ArrayList) o0).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.class);
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).clear();
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mLeft;
                    o14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mRight;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    i17 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingLeft();
                    i18 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingTop();
                    i19 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingRight();
                    i20 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingBottom();
                    o11 = o0;
                    i12 = arg3;
                    o16 = o1;
                    i21 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o11).setup(i12, o13, o14, o15, o16, i17, i18, i19, i20, i21);
                case 5:
                    i0 = i10;
                case 6:
                    if (i0 >= i9) { block = 8; continue; }
                case 7:
                    o1 = ((Object[]) arg1)[i0];
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o11).add(o1);
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o11).getWidth();
                    ((int[]) arg5)[i10] = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o11).getHeight();
                    i1 = 1;
                    ((int[]) arg5)[i1] = i0;
                    return;
            }
        }
    }

    /** addToSolver(Landroidx/constraintlayout/core/LinearSystem;Z)V */
    public static void addToSolver(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$parent$addToSolver(arg1, arg2);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    arg2 = 0;
                    oA2 = null;
                    i0 = 1;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).isRtl();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = i0;
                    block = 4; continue;
                case 3:
                    iA1 = arg2;
                case 4:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mWrapMode;
                    if (i1 == 0) { block = 15; continue; }
                case 5:
                    if (i1 == i0) { block = 9; continue; }
                case 6:
                    i0 = 2;
                    if (i1 == i0) { block = 8; continue; }
                case 7:
                    block = 17; continue;
                case 8:
                    ((api.androidx.constraintlayout.core.widgets.Flow) self).createAlignedConstraints(iA1);
                    block = 17; continue;
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mChainList;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = arg2;
                case 10:
                    if (i2 >= i1) { block = 17; continue; }
                case 11:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mChainList;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.class);
                    i4 = i1 + -1;
                    if (i2 != i4) { block = 13; continue; }
                case 12:
                    i4 = i0;
                    block = 14; continue;
                case 13:
                    i4 = arg2;
                case 14:
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o3).createConstraints(iA1, i2, i4);
                    i2 = i2 + 1;
                    block = 10; continue;
                case 15:
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mChainList;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 <= 0) { block = 17; continue; }
                case 16:
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow) self).mChainList;
                    o1 = ((api.java.util.ArrayList) o1).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.Flow$WidgetsList.class);
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o1).createConstraints(iA1, arg2, i0);
                case 17:
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).needsCallbackFromSolver(arg2);
                    return;
            }
        }
    }

    /** copy(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Ljava/util/HashMap;)V */
    public static void copy(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).$parent$copy(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.Flow.class);
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mHorizontalStyle;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalStyle = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mVerticalStyle;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalStyle = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mFirstHorizontalStyle;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstHorizontalStyle = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mFirstVerticalStyle;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstVerticalStyle = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mLastHorizontalStyle;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastHorizontalStyle = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mLastVerticalStyle;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastVerticalStyle = iA2;
        iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mHorizontalBias);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalBias = Float.intBitsToFloat(iA2);
        iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mVerticalBias);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalBias = Float.intBitsToFloat(iA2);
        iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mFirstHorizontalBias);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstHorizontalBias = Float.intBitsToFloat(iA2);
        iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mFirstVerticalBias);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstVerticalBias = Float.intBitsToFloat(iA2);
        iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mLastHorizontalBias);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastHorizontalBias = Float.intBitsToFloat(iA2);
        iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Flow) arg1).mLastVerticalBias);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastVerticalBias = Float.intBitsToFloat(iA2);
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mHorizontalGap;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalGap = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mVerticalGap;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalGap = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mHorizontalAlign;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalAlign = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mVerticalAlign;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalAlign = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mWrapMode;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mWrapMode = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mMaxElementsWrap;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mMaxElementsWrap = iA2;
        iA1 = ((api.androidx.constraintlayout.core.widgets.Flow) arg1).mOrientation;
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mOrientation = iA1;
        return;
    }

    /** measure(IIII)V */
    public static void measure(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o11 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i7 = arg1;
                    i8 = arg2;
                    i9 = arg3;
                    i10 = arg4;
                    i0 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o6).mWidgetsCount;
                    i11 = 0;
                    o11 = null;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).measureChildren();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o6).setMeasure(i11, i11);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o6).needsCallbackFromSolver(i11);
                    return;
                case 3:
                    i12 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingLeft();
                    i13 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingRight();
                    i14 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingTop();
                    i15 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).getPaddingBottom();
                    i0 = 2;
                    o5 = new int[i0];
                    i1 = i8 - i12;
                    i1 = i1 - i13;
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mOrientation;
                    i4 = 1;
                    if (i2 != i4) { block = 5; continue; }
                case 4:
                    i1 = i10 - i14;
                    i1 = i1 - i15;
                case 5:
                    i16 = i1;
                    i1 = -1;
                    if (i2 != 0) { block = 10; continue; }
                case 6:
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mHorizontalStyle;
                    if (i2 != i1) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.core.widgets.Flow) o6).mHorizontalStyle = i11;
                case 8:
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mVerticalStyle;
                    if (i2 != i1) { block = 14; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.Flow) o6).mVerticalStyle = i11;
                    block = 14; continue;
                case 10:
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mHorizontalStyle;
                    if (i2 != i1) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.Flow) o6).mHorizontalStyle = i11;
                case 12:
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mVerticalStyle;
                    if (i2 != i1) { block = 14; continue; }
                case 13:
                    ((api.androidx.constraintlayout.core.widgets.Flow) o6).mVerticalStyle = i11;
                case 14:
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o6).mWidgets;
                    i2 = i11;
                    i3 = i2;
                case 15:
                    i11 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o6).mWidgetsCount;
                    i0 = 8;
                    if (i2 >= i11) { block = 19; continue; }
                case 16:
                    o11 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o6).mWidgets;
                    o11 = ((Object[]) o11)[i2];
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getVisibility();
                    if (i11 != i0) { block = 18; continue; }
                case 17:
                    i3 = i3 + 1;
                case 18:
                    i2 = i2 + 1;
                    i0 = 2;
                    block = 15; continue;
                case 19:
                    if (i3 <= 0) { block = 26; continue; }
                case 20:
                    i11 = i11 - i3;
                    o1 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[i11];
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 21:
                    i11 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o6).mWidgetsCount;
                    if (i2 >= i11) { block = 25; continue; }
                case 22:
                    o11 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o6).mWidgets;
                    o11 = ((Object[]) o11)[i2];
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getVisibility();
                    if (i4 == i0) { block = 24; continue; }
                case 23:
                    ((Object[]) o1)[i3] = o11;
                    i3 = i3 + 1;
                case 24:
                    i2 = i2 + 1;
                    i4 = 1;
                    block = 21; continue;
                case 25:
                    i2 = i3;
                    block = 27; continue;
                case 26:
                    i2 = i11;
                case 27:
                    ((api.androidx.constraintlayout.core.widgets.Flow) o6).mDisplayedWidgets = o1;
                    ((api.androidx.constraintlayout.core.widgets.Flow) o6).mDisplayedWidgetsCount = i2;
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mWrapMode;
                    if (i0 == 0) { block = 34; continue; }
                case 28:
                    i4 = 1;
                    if (i0 == i4) { block = 33; continue; }
                case 29:
                    i3 = 2;
                    if (i0 == i3) { block = 32; continue; }
                case 30:
                    i11 = i4;
                    o17 = o5;
                case 31:
                    i0 = 0;
                    o0 = null;
                    block = 35; continue;
                case 32:
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mOrientation;
                    o0 = self;
                    i11 = i4;
                    i4 = i16;
                    o17 = o5;
                    ((api.androidx.constraintlayout.core.widgets.Flow) o0).measureAligned(o1, i2, i3, i4, o5);
                    block = 31; continue;
                case 33:
                    i11 = i4;
                    o17 = o5;
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mOrientation;
                    o0 = self;
                    i4 = i16;
                    ((api.androidx.constraintlayout.core.widgets.Flow) o0).measureChainWrap(o1, i2, i3, i4, o5);
                    block = 31; continue;
                case 34:
                    o17 = o5;
                    i11 = 1;
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow) o6).mOrientation;
                    o0 = self;
                    i4 = i16;
                    ((api.androidx.constraintlayout.core.widgets.Flow) o0).measureNoWrap(o1, i2, i3, i4, o5);
                    block = 31; continue;
                case 35:
                    i1 = ((int[]) o17)[i0];
                    i1 = i1 + i12;
                    i1 = i1 + i13;
                    i2 = ((int[]) o17)[i11];
                    i2 = i2 + i14;
                    i2 = i2 + i15;
                    i3 = -2147483648;
                    i4 = 0x40000000;
                    if (i7 != i4) { block = 37; continue; }
                case 36:
                    i1 = i8;
                    block = 42; continue;
                case 37:
                    if (i7 != i3) { block = 39; continue; }
                case 38:
                    i1 = api.java.lang.Math.min(i1, i8);
                    block = 42; continue;
                case 39:
                    if (i7 != 0) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    i1 = i0;
                case 42:
                    if (i9 != i4) { block = 44; continue; }
                case 43:
                    i2 = i10;
                    block = 49; continue;
                case 44:
                    if (i9 != i3) { block = 46; continue; }
                case 45:
                    i2 = api.java.lang.Math.min(i2, i10);
                    block = 49; continue;
                case 46:
                    if (i9 != 0) { block = 48; continue; }
                case 47:
                    block = 49; continue;
                case 48:
                    i2 = i0;
                case 49:
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o6).setMeasure(i1, i2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setWidth(i1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHeight(i2);
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o6).mWidgetsCount;
                    if (i1 <= 0) { block = 51; continue; }
                case 50:
                    block = 52; continue;
                case 51:
                    i11 = i0;
                case 52:
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o6).needsCallbackFromSolver(i11);
                    return;
            }
        }
    }

    /** setFirstHorizontalBias(F)V */
    public static void setFirstHorizontalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstHorizontalBias = Float.intBitsToFloat(bits1);
        return;
    }

    /** setFirstHorizontalStyle(I)V */
    public static void setFirstHorizontalStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstHorizontalStyle = arg1;
        return;
    }

    /** setFirstVerticalBias(F)V */
    public static void setFirstVerticalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstVerticalBias = Float.intBitsToFloat(bits1);
        return;
    }

    /** setFirstVerticalStyle(I)V */
    public static void setFirstVerticalStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mFirstVerticalStyle = arg1;
        return;
    }

    /** setHorizontalAlign(I)V */
    public static void setHorizontalAlign(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalAlign = arg1;
        return;
    }

    /** setHorizontalBias(F)V */
    public static void setHorizontalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalBias = Float.intBitsToFloat(bits1);
        return;
    }

    /** setHorizontalGap(I)V */
    public static void setHorizontalGap(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalGap = arg1;
        return;
    }

    /** setHorizontalStyle(I)V */
    public static void setHorizontalStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mHorizontalStyle = arg1;
        return;
    }

    /** setLastHorizontalBias(F)V */
    public static void setLastHorizontalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastHorizontalBias = Float.intBitsToFloat(bits1);
        return;
    }

    /** setLastHorizontalStyle(I)V */
    public static void setLastHorizontalStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastHorizontalStyle = arg1;
        return;
    }

    /** setLastVerticalBias(F)V */
    public static void setLastVerticalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastVerticalBias = Float.intBitsToFloat(bits1);
        return;
    }

    /** setLastVerticalStyle(I)V */
    public static void setLastVerticalStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mLastVerticalStyle = arg1;
        return;
    }

    /** setMaxElementsWrap(I)V */
    public static void setMaxElementsWrap(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mMaxElementsWrap = arg1;
        return;
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mOrientation = arg1;
        return;
    }

    /** setVerticalAlign(I)V */
    public static void setVerticalAlign(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalAlign = arg1;
        return;
    }

    /** setVerticalBias(F)V */
    public static void setVerticalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalBias = Float.intBitsToFloat(bits1);
        return;
    }

    /** setVerticalGap(I)V */
    public static void setVerticalGap(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalGap = arg1;
        return;
    }

    /** setVerticalStyle(I)V */
    public static void setVerticalStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mVerticalStyle = arg1;
        return;
    }

    /** setWrapMode(I)V */
    public static void setWrapMode(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow) self).mWrapMode = arg1;
        return;
    }
}
