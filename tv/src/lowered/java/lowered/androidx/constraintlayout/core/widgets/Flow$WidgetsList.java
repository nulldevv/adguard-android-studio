package lowered.androidx.constraintlayout.core.widgets;

/** androidx.constraintlayout.core.widgets.Flow$WidgetsList */
public final class Flow$WidgetsList {
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object biggest;
    public int biggestDimension;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mBottom;
    public int mCount;
    public int mHeight;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mLeft;
    public int mMax;
    public int mNbMatchConstraintsWidgets;
    public int mOrientation;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mRight;
    public int mStartIndex;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mTop;
    public int mWidth;
    /** Landroidx/constraintlayout/core/widgets/Flow; */
    public Object this$0;

    /** <init>(Landroidx/constraintlayout/core/widgets/Flow;ILandroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;I)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingLeft = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingTop = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingRight = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingBottom = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mStartIndex = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mCount = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mNbMatchConstraintsWidgets = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mOrientation = arg2;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mLeft = arg3;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mTop = arg4;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mRight = arg5;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mBottom = arg6;
        arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) arg1).getPaddingLeft();
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingLeft = arg2;
        arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) arg1).getPaddingTop();
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingTop = arg2;
        arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) arg1).getPaddingRight();
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingRight = arg2;
        iA1 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) arg1).getPaddingBottom();
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingBottom = iA1;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax = arg7;
        return;
    }

    /** access$2000(Landroidx/constraintlayout/core/widgets/Flow$WidgetsList;)Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object access$2000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) arg1).biggest;
        return arg1;
    }

    /** recomputeDimensions()V */
    public static void recomputeDimensions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth = i0;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest = o1;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension = i0;
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mCount;
                    i2 = i0;
                case 1:
                    if (i2 >= i1) { block = 16; continue; }
                case 2:
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mStartIndex;
                    i3 = i3 + i2;
                    o4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i4 = api.androidx.constraintlayout.core.widgets.Flow.access$400(o4);
                    if (i3 < i4) { block = 4; continue; }
                case 3:
                    block = 16; continue;
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    o3 = api.androidx.constraintlayout.core.widgets.Flow.access$500(o3);
                    i4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mStartIndex;
                    i4 = i4 + i2;
                    o3 = ((Object[]) o3)[i4];
                    i4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mOrientation;
                    i5 = 8;
                    if (i4 != 0) { block = 10; continue; }
                case 5:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getWidth();
                    o6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i6 = api.androidx.constraintlayout.core.widgets.Flow.access$000(o6);
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVisibility();
                    if (i7 != i5) { block = 7; continue; }
                case 6:
                    i6 = i0;
                case 7:
                    i5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth;
                    i4 = i4 + i6;
                    i5 = i5 + i4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth = i5;
                    o4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax;
                    i4 = api.androidx.constraintlayout.core.widgets.Flow.access$300(o4, o3, i5);
                    o5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest;
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    i5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension;
                    if (i5 >= i4) { block = 15; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest = o3;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension = i4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight = i4;
                    block = 15; continue;
                case 10:
                    o4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax;
                    i4 = api.androidx.constraintlayout.core.widgets.Flow.access$200(o4, o3, i6);
                    o6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i7 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax;
                    i6 = api.androidx.constraintlayout.core.widgets.Flow.access$300(o6, o3, i7);
                    o7 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i7 = api.androidx.constraintlayout.core.widgets.Flow.access$100(o7);
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVisibility();
                    if (i8 != i5) { block = 12; continue; }
                case 11:
                    i7 = i0;
                case 12:
                    i5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight;
                    i6 = i6 + i7;
                    i5 = i5 + i6;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight = i5;
                    o5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest;
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    i5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension;
                    if (i5 >= i4) { block = 15; continue; }
                case 14:
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest = o3;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension = i4;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth = i4;
                case 15:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** add(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mOrientation;
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax;
                    i0 = api.androidx.constraintlayout.core.widgets.Flow.access$200(o0, arg1, i3);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalDimensionBehaviour();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o3 != o4) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mNbMatchConstraintsWidgets;
                    i0 = i0 + 1;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mNbMatchConstraintsWidgets = i0;
                    i0 = i2;
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i3 = api.androidx.constraintlayout.core.widgets.Flow.access$000(o3);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVisibility();
                    if (i4 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i3;
                case 6:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth;
                    i0 = i0 + i2;
                    i1 = i1 + i0;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth = i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax;
                    i0 = api.androidx.constraintlayout.core.widgets.Flow.access$300(o0, arg1, i1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension;
                    if (i1 >= i0) { block = 17; continue; }
                case 8:
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest = arg1;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension = i0;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight = i0;
                    block = 17; continue;
                case 9:
                    o0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax;
                    i0 = api.androidx.constraintlayout.core.widgets.Flow.access$200(o0, arg1, i3);
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax;
                    i3 = api.androidx.constraintlayout.core.widgets.Flow.access$300(o3, arg1, i4);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalDimensionBehaviour();
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o4 != o5) { block = 11; continue; }
                case 10:
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mNbMatchConstraintsWidgets;
                    i3 = i3 + 1;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mNbMatchConstraintsWidgets = i3;
                    i3 = i2;
                case 11:
                    o4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i4 = api.androidx.constraintlayout.core.widgets.Flow.access$100(o4);
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVisibility();
                    if (i5 != i1) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = i4;
                case 14:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight;
                    i3 = i3 + i2;
                    i1 = i1 + i3;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight = i1;
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest;
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension;
                    if (i1 >= i0) { block = 17; continue; }
                case 16:
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest = arg1;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension = i0;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth = i0;
                case 17:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mCount;
                    iA1 = iA1 + 1;
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mCount = iA1;
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggestDimension = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).biggest = o1;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mStartIndex = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mCount = i0;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mNbMatchConstraintsWidgets = i0;
        return;
    }

    /** createConstraints(ZIZ)V */
    public static void createConstraints(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mCount;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 7; continue; }
                case 2:
                    i4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i4 = i4 + i3;
                    o5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i5 = api.androidx.constraintlayout.core.widgets.Flow.access$400(o5);
                    if (i4 < i5) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o4 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    o4 = api.androidx.constraintlayout.core.widgets.Flow.access$500(o4);
                    i5 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i5 = i5 + i3;
                    o4 = ((Object[]) o4)[i5];
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).resetAnchors();
                case 6:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 7:
                    if (i1 == 0) { block = 143; continue; }
                case 8:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).biggest;
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    block = 143; continue;
                case 10:
                    if (arg3 == 0) { block = 13; continue; }
                case 11:
                    if (arg2 != 0) { block = 13; continue; }
                case 12:
                    i4 = 1;
                    block = 14; continue;
                case 13:
                    i4 = i2;
                case 14:
                    i5 = -1;
                    i6 = i2;
                    i7 = i5;
                    i8 = i7;
                case 15:
                    if (i6 >= i1) { block = 26; continue; }
                case 16:
                    if (arg1 == 0) { block = 18; continue; }
                case 17:
                    i9 = i1 + -1;
                    i9 = i9 - i6;
                    block = 19; continue;
                case 18:
                    i9 = i6;
                case 19:
                    i10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i10 = i10 + i9;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = api.androidx.constraintlayout.core.widgets.Flow.access$400(o11);
                    if (i10 < i11) { block = 21; continue; }
                case 20:
                    block = 26; continue;
                case 21:
                    o10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    o10 = api.androidx.constraintlayout.core.widgets.Flow.access$500(o10);
                    i11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i11 = i11 + i9;
                    o9 = ((Object[]) o10)[i11];
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).getVisibility();
                    if (i9 != 0) { block = 25; continue; }
                case 22:
                    if (i7 != i5) { block = 24; continue; }
                case 23:
                    i7 = i6;
                case 24:
                    i8 = i6;
                case 25:
                    i6 = i6 + 1;
                    block = 15; continue;
                case 26:
                    i6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mOrientation;
                    i9 = 0;
                    o9 = null;
                    if (i6 != 0) { block = 93; continue; }
                case 27:
                    o6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).biggest;
                    o10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i10 = api.androidx.constraintlayout.core.widgets.Flow.access$600(o10);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalChainStyle(i10);
                    i10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingTop;
                    if (arg2 <= 0) { block = 29; continue; }
                case 28:
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = api.androidx.constraintlayout.core.widgets.Flow.access$100(o11);
                    i10 = i10 + i11;
                case 29:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mTop;
                    o12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).connect(o12, i10);
                    if (arg3 == 0) { block = 31; continue; }
                case 30:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mBottom;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mBottom;
                    i12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).connect(o11, i12);
                case 31:
                    if (arg2 <= 0) { block = 33; continue; }
                case 32:
                    o10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mTop;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).mOwner;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mBottom;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).connect(o11, i2);
                case 33:
                    o10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i10 = api.androidx.constraintlayout.core.widgets.Flow.access$700(o10);
                    i11 = 3;
                    if (i10 != i11) { block = 45; continue; }
                case 34:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).hasBaseline();
                    if (i10 != 0) { block = 45; continue; }
                case 35:
                    i10 = i2;
                case 36:
                    if (i10 >= i1) { block = 45; continue; }
                case 37:
                    if (arg1 == 0) { block = 39; continue; }
                case 38:
                    i12 = i1 + -1;
                    i12 = i12 - i10;
                    block = 40; continue;
                case 39:
                    i12 = i10;
                case 40:
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i13 = i13 + i12;
                    o14 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i14 = api.androidx.constraintlayout.core.widgets.Flow.access$400(o14);
                    if (i13 < i14) { block = 42; continue; }
                case 41:
                    block = 45; continue;
                case 42:
                    o13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    o13 = api.androidx.constraintlayout.core.widgets.Flow.access$500(o13);
                    i14 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i14 = i14 + i12;
                    o12 = ((Object[]) o13)[i14];
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).hasBaseline();
                    if (i13 == 0) { block = 44; continue; }
                case 43:
                    block = 46; continue;
                case 44:
                    i10 = i10 + 1;
                    block = 36; continue;
                case 45:
                    o12 = o6;
                case 46:
                    i10 = i2;
                case 47:
                    if (i10 >= i1) { block = 143; continue; }
                case 48:
                    if (arg1 == 0) { block = 50; continue; }
                case 49:
                    i13 = i1 + -1;
                    i13 = i13 - i10;
                    block = 51; continue;
                case 50:
                    i13 = i10;
                case 51:
                    i14 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i14 = i14 + i13;
                    o15 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i15 = api.androidx.constraintlayout.core.widgets.Flow.access$400(o15);
                    if (i14 < i15) { block = 53; continue; }
                case 52:
                    block = 143; continue;
                case 53:
                    o14 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    o14 = api.androidx.constraintlayout.core.widgets.Flow.access$500(o14);
                    i15 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i15 = i15 + i13;
                    o14 = ((Object[]) o14)[i15];
                    if (i10 != 0) { block = 55; continue; }
                case 54:
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mLeft;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mLeft;
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).connect(o15, o11, i3);
                case 55:
                    if (i13 != 0) { block = 71; continue; }
                case 56:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i3 = api.androidx.constraintlayout.core.widgets.Flow.access$800(o3);
                    i11 = 0x3f800000;
                    o13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i13 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.Flow.access$900(o13));
                    if (arg1 == 0) { block = 58; continue; }
                case 57:
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i13));
                case 58:
                    i15 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    if (i15 != 0) { block = 65; continue; }
                case 59:
                    o15 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i15 = api.androidx.constraintlayout.core.widgets.Flow.access$1000(o15);
                    if (i15 == i5) { block = 65; continue; }
                case 60:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i3 = api.androidx.constraintlayout.core.widgets.Flow.access$1000(o3);
                    if (arg1 == 0) { block = 64; continue; }
                case 61:
                    o13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i13 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.Flow.access$1100(o13));
                case 62:
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i13));
                case 63:
                    i13 = i11;
                    block = 70; continue;
                case 64:
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.Flow.access$1100(o11));
                    block = 63; continue;
                case 65:
                    if (arg3 == 0) { block = 70; continue; }
                case 66:
                    o15 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i15 = api.androidx.constraintlayout.core.widgets.Flow.access$1200(o15);
                    if (i15 == i5) { block = 70; continue; }
                case 67:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i3 = api.androidx.constraintlayout.core.widgets.Flow.access$1200(o3);
                    if (arg1 == 0) { block = 69; continue; }
                case 68:
                    o13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i13 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.Flow.access$1300(o13));
                    block = 62; continue;
                case 69:
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.Flow.access$1300(o11));
                    block = 63; continue;
                case 70:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).setHorizontalChainStyle(i3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).setHorizontalBiasPercent(Float.intBitsToFloat(i13));
                case 71:
                    i3 = i1 + -1;
                    if (i10 != i3) { block = 73; continue; }
                case 72:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mRight;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mRight;
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).connect(o3, o11, i13);
                case 73:
                    if (o9 == null) { block = 78; continue; }
                case 74:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mLeft;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mRight;
                    o13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i13 = api.androidx.constraintlayout.core.widgets.Flow.access$000(o13);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i13);
                    if (i10 != i7) { block = 76; continue; }
                case 75:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mLeft;
                    i11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).setGoneMargin(i11);
                case 76:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mRight;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i2);
                    i3 = 1;
                    i11 = i8 + 1;
                    if (i10 != i11) { block = 78; continue; }
                case 77:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mRight;
                    i9 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).setGoneMargin(i9);
                case 78:
                    if (o14 == o6) { block = 91; continue; }
                case 79:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i3 = api.androidx.constraintlayout.core.widgets.Flow.access$700(o3);
                    i9 = 3;
                    if (i3 != i9) { block = 84; continue; }
                case 80:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).hasBaseline();
                    if (i3 == 0) { block = 84; continue; }
                case 81:
                    if (o14 == o12) { block = 84; continue; }
                case 82:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).hasBaseline();
                    if (i3 == 0) { block = 84; continue; }
                case 83:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mBaseline;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).mBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i2);
                    block = 92; continue;
                case 84:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i3 = api.androidx.constraintlayout.core.widgets.Flow.access$700(o3);
                    if (i3 == 0) { block = 90; continue; }
                case 85:
                    i11 = 1;
                    if (i3 == i11) { block = 89; continue; }
                case 86:
                    if (i4 == 0) { block = 88; continue; }
                case 87:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mTop;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mTop;
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i13);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mBottom;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mBottom;
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i13);
                    block = 92; continue;
                case 88:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mTop;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i2);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mBottom;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i2);
                    block = 92; continue;
                case 89:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mBottom;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i2);
                    block = 92; continue;
                case 90:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mTop;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).connect(o11, i2);
                    block = 92; continue;
                case 91:
                    i9 = 3;
                case 92:
                    i10 = i10 + 1;
                    i11 = i9;
                    o9 = o14;
                    block = 47; continue;
                case 93:
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).biggest;
                    o6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i6 = api.androidx.constraintlayout.core.widgets.Flow.access$800(o6);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).setHorizontalChainStyle(i6);
                    i6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingLeft;
                    if (arg2 <= 0) { block = 95; continue; }
                case 94:
                    o10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i10 = api.androidx.constraintlayout.core.widgets.Flow.access$000(o10);
                    i6 = i6 + i10;
                case 95:
                    if (arg1 == 0) { block = 100; continue; }
                case 96:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mRight;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).connect(o11, i6);
                    if (arg3 == 0) { block = 98; continue; }
                case 97:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mLeft;
                    o10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mLeft;
                    i11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).connect(o10, i11);
                case 98:
                    if (arg2 <= 0) { block = 104; continue; }
                case 99:
                    o6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mRight;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mOwner;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mLeft;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).connect(o10, i2);
                    block = 104; continue;
                case 100:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mLeft;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).connect(o11, i6);
                    if (arg3 == 0) { block = 102; continue; }
                case 101:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mRight;
                    o10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mRight;
                    i11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).connect(o10, i11);
                case 102:
                    if (arg2 <= 0) { block = 104; continue; }
                case 103:
                    o6 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mLeft;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mOwner;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mRight;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).connect(o10, i2);
                case 104:
                    i6 = i2;
                case 105:
                    if (i6 >= i1) { block = 143; continue; }
                case 106:
                    i10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i10 = i10 + i6;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = api.androidx.constraintlayout.core.widgets.Flow.access$400(o11);
                    if (i10 < i11) { block = 108; continue; }
                case 107:
                    block = 143; continue;
                case 108:
                    o10 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    o10 = api.androidx.constraintlayout.core.widgets.Flow.access$500(o10);
                    i11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    i11 = i11 + i6;
                    o10 = ((Object[]) o10)[i11];
                    if (i6 != 0) { block = 116; continue; }
                case 109:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mTop;
                    o12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mTop;
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).connect(o11, o12, i13);
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = api.androidx.constraintlayout.core.widgets.Flow.access$600(o11);
                    o12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i12 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.Flow.access$1400(o12));
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mStartIndex;
                    if (i13 != 0) { block = 112; continue; }
                case 110:
                    o13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i13 = api.androidx.constraintlayout.core.widgets.Flow.access$1500(o13);
                    if (i13 == i5) { block = 112; continue; }
                case 111:
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = api.androidx.constraintlayout.core.widgets.Flow.access$1500(o11);
                    o12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i12 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.Flow.access$1600(o12));
                    block = 115; continue;
                case 112:
                    if (arg3 == 0) { block = 115; continue; }
                case 113:
                    o13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i13 = api.androidx.constraintlayout.core.widgets.Flow.access$1700(o13);
                    if (i13 == i5) { block = 115; continue; }
                case 114:
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = api.androidx.constraintlayout.core.widgets.Flow.access$1700(o11);
                    o12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i12 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.Flow.access$1800(o12));
                case 115:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).setVerticalChainStyle(i11);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).setVerticalBiasPercent(Float.intBitsToFloat(i12));
                case 116:
                    i11 = i1 + -1;
                    if (i6 != i11) { block = 118; continue; }
                case 117:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mBottom;
                    o12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mBottom;
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).connect(o11, o12, i13);
                case 118:
                    if (o9 == null) { block = 123; continue; }
                case 119:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mTop;
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mBottom;
                    o13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i13 = api.androidx.constraintlayout.core.widgets.Flow.access$100(o13);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).connect(o12, i13);
                    if (i6 != i7) { block = 121; continue; }
                case 120:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mTop;
                    i12 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).setGoneMargin(i12);
                case 121:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mBottom;
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).connect(o12, i2);
                    i11 = 1;
                    i12 = i8 + 1;
                    if (i6 != i12) { block = 123; continue; }
                case 122:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mBottom;
                    i11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).setGoneMargin(i11);
                case 123:
                    if (o10 == o3) { block = 132; continue; }
                case 124:
                    i9 = 2;
                    if (arg1 == 0) { block = 133; continue; }
                case 125:
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = api.androidx.constraintlayout.core.widgets.Flow.access$1900(o11);
                    if (i11 == 0) { block = 131; continue; }
                case 126:
                    i12 = 1;
                    if (i11 == i12) { block = 130; continue; }
                case 127:
                    if (i11 == i9) { block = 129; continue; }
                case 128:
                    block = 132; continue;
                case 129:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mLeft;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i2);
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mRight;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i2);
                    block = 132; continue;
                case 130:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mLeft;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i2);
                    block = 132; continue;
                case 131:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mRight;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i2);
                case 132:
                    i12 = 1;
                    block = 142; continue;
                case 133:
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).this$0;
                    i11 = api.androidx.constraintlayout.core.widgets.Flow.access$1900(o11);
                    if (i11 == 0) { block = 141; continue; }
                case 134:
                    i12 = 1;
                    if (i11 == i12) { block = 140; continue; }
                case 135:
                    if (i11 == i9) { block = 137; continue; }
                case 136:
                    block = 142; continue;
                case 137:
                    if (i4 == 0) { block = 139; continue; }
                case 138:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mLeft;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mLeft;
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i13);
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mRight;
                    o11 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mRight;
                    i13 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) o0).mPaddingRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i13);
                    block = 142; continue;
                case 139:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mLeft;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i2);
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mRight;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i2);
                    block = 142; continue;
                case 140:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mRight;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i2);
                    block = 142; continue;
                case 141:
                    i12 = 1;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mLeft;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).connect(o11, i2);
                case 142:
                    i6 = i6 + 1;
                    o9 = o10;
                    block = 105; continue;
                case 143:
                    return;
            }
        }
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mOrientation;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight;
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i1 = api.androidx.constraintlayout.core.widgets.Flow.access$100(o1);
                    i0 = i0 - i1;
                    return i0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mHeight;
                    return i0;
            }
        }
    }

    /** getWidth()I */
    public static int getWidth(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mOrientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth;
                    o1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i1 = api.androidx.constraintlayout.core.widgets.Flow.access$000(o1);
                    i0 = i0 - i1;
                    return i0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mWidth;
                    return i0;
            }
        }
    }

    /** measureMatchConstraints(I)V */
    public static void measureMatchConstraints(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mNbMatchConstraintsWidgets;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mCount;
                    arg1 = arg1 / i0;
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= i1) { block = 16; continue; }
                case 4:
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mStartIndex;
                    i2 = i2 + i0;
                    o3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    i3 = api.androidx.constraintlayout.core.widgets.Flow.access$400(o3);
                    if (i2 < i3) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    o2 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    o2 = api.androidx.constraintlayout.core.widgets.Flow.access$500(o2);
                    i3 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mStartIndex;
                    i3 = i3 + i0;
                    o3 = ((Object[]) o2)[i3];
                    i2 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mOrientation;
                    if (i2 != 0) { block = 11; continue; }
                case 7:
                    if (o3 == null) { block = 15; continue; }
                case 8:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHorizontalDimensionBehaviour();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o2 != o4) { block = 15; continue; }
                case 9:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mMatchConstraintDefaultWidth;
                    if (i2 != 0) { block = 15; continue; }
                case 10:
                    o2 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVerticalDimensionBehaviour();
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHeight();
                    i5 = arg1;
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o2).measure(o3, o4, i5, o6, i7);
                    block = 15; continue;
                case 11:
                    if (o3 == null) { block = 15; continue; }
                case 12:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVerticalDimensionBehaviour();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o2 != o4) { block = 15; continue; }
                case 13:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mMatchConstraintDefaultHeight;
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).this$0;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHorizontalDimensionBehaviour();
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getWidth();
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i7 = arg1;
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o2).measure(o3, o4, i5, o6, i7);
                case 15:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 16:
                    ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).recomputeDimensions();
                    return;
            }
        }
    }

    /** setStartIndex(I)V */
    public static void setStartIndex(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mStartIndex = arg1;
        return;
    }

    /** setup(ILandroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;IIIII)V */
    public static void setup(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mOrientation = arg1;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mLeft = arg2;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mTop = arg3;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mRight = arg4;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mBottom = arg5;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingLeft = arg6;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingTop = arg7;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingRight = arg8;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mPaddingBottom = arg9;
        ((api.androidx.constraintlayout.core.widgets.Flow$WidgetsList) self).mMax = arg10;
        return;
    }
}
