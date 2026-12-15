package lowered.androidx.constraintlayout.widget;

/** ConstraintLayout.java (androidx.constraintlayout.widget.ConstraintLayout$Measurer) */
public final class ConstraintLayout$Measurer {
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object layout;
    public int layoutHeightSpec;
    public int layoutWidthSpec;
    public int paddingBottom;
    public int paddingHeight;
    public int paddingTop;
    public int paddingWidth;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object this$0;

    /** <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layout = arg2;
        return;
    }

    /** isSimilarSpec(III)Z */
    public static int isSimilarSpec(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    api.android.view.View$MeasureSpec.getSize(arg1);
                    arg1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i2 = 0x40000000;
                    if (arg1 != i2) { block = 7; continue; }
                case 3:
                    arg1 = -2147483648;
                    if (i1 == arg1) { block = 5; continue; }
                case 4:
                    if (i1 != 0) { block = 7; continue; }
                case 5:
                    if (arg3 != arg2) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** captureLayoutInfo(IIIIII)V */
    public static void captureLayoutInfo(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).paddingTop = arg3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).paddingBottom = arg4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).paddingWidth = arg5;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).paddingHeight = arg6;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layoutWidthSpec = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layoutHeightSpec = arg2;
        return;
    }

    /** didMeasures()V */
    public static void didMeasures(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layout;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layout;
                    o3 = ((api.android.view.ViewGroup) o3).getChildAt(i2);
                    i4 = (o3 instanceof api.androidx.constraintlayout.widget.Placeholder ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.widget.Placeholder.class);
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layout;
                    ((api.androidx.constraintlayout.widget.Placeholder) o3).updatePostMeasure(o4);
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layout;
                    o0 = api.androidx.constraintlayout.widget.ConstraintLayout.access$100(o0);
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 8; continue; }
                case 6:
                    if (i1 >= i0) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layout;
                    o2 = api.androidx.constraintlayout.widget.ConstraintLayout.access$100(o2);
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.ConstraintHelper.class);
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) self).layout;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) o2).updatePostMeasure(o3);
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** measure(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure;)V */
    public static void measure(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVisibility();
                    i4 = 8;
                    i5 = 0;
                    o5 = null;
                    if (i3 != i4) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isInPlaceholder();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredWidth = i5;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredHeight = i5;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredBaseline = i5;
                    return;
                case 5:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getParent();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).horizontalBehavior;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).verticalBehavior;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).horizontalDimension;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).verticalDimension;
                    i8 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).paddingTop;
                    i9 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).paddingBottom;
                    i8 = i8 + i9;
                    i9 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).paddingWidth;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getCompanionWidget();
                    o10 = bridge.Runtime.cast(o10, api.android.view.View.class);
                    o11 = api.androidx.constraintlayout.widget.ConstraintLayout$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;
                    i12 = ((api.java.lang.Enum) o3).ordinal();
                    i12 = ((int[]) o11)[i12];
                    i13 = 4;
                    i14 = 3;
                    i15 = 2;
                    i5 = 1;
                    if (i12 == i5) { block = 29; continue; }
                case 8:
                    if (i12 == i15) { block = 28; continue; }
                case 9:
                    if (i12 == i14) { block = 27; continue; }
                case 10:
                    if (i12 == i13) { block = 12; continue; }
                case 11:
                    i6 = 0;
                    o6 = null;
                    block = 30; continue;
                case 12:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).layoutWidthSpec;
                    i12 = -2;
                    i6 = api.android.view.ViewGroup.getChildMeasureSpec(i6, i9, i12);
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintDefaultWidth;
                    if (i9 != i5) { block = 14; continue; }
                case 13:
                    i9 = i5;
                    block = 15; continue;
                case 14:
                    i9 = 0;
                    o9 = null;
                case 15:
                    i12 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measureStrategy;
                    i13 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.TRY_GIVEN_DIMENSIONS;
                    if (i12 == i13) { block = 17; continue; }
                case 16:
                    i13 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.USE_GIVEN_DIMENSIONS;
                    if (i12 != i13) { block = 30; continue; }
                case 17:
                    i12 = ((api.android.view.View) o10).getMeasuredHeight();
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    if (i12 != i13) { block = 19; continue; }
                case 18:
                    i12 = i5;
                    block = 20; continue;
                case 19:
                    i12 = 0;
                    o12 = null;
                case 20:
                    i13 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measureStrategy;
                    i14 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.USE_GIVEN_DIMENSIONS;
                    if (i13 == i14) { block = 26; continue; }
                case 21:
                    if (i9 == 0) { block = 26; continue; }
                case 22:
                    if (i9 == 0) { block = 24; continue; }
                case 23:
                    if (i12 != 0) { block = 26; continue; }
                case 24:
                    i9 = (o10 instanceof api.androidx.constraintlayout.widget.Placeholder ? 1 : 0);
                    if (i9 != 0) { block = 26; continue; }
                case 25:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isResolvedHorizontally();
                    if (i9 == 0) { block = 30; continue; }
                case 26:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    i12 = 0x40000000;
                    i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i6, i12);
                    block = 30; continue;
                case 27:
                    i12 = 0x40000000;
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).layoutWidthSpec;
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalMargin();
                    i9 = i9 + i13;
                    i13 = -1;
                    i6 = api.android.view.ViewGroup.getChildMeasureSpec(i6, i9, i13);
                    block = 30; continue;
                case 28:
                    i12 = 0x40000000;
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).layoutWidthSpec;
                    i13 = -2;
                    i6 = api.android.view.ViewGroup.getChildMeasureSpec(i6, i9, i13);
                    block = 30; continue;
                case 29:
                    i12 = 0x40000000;
                    i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i6, i12);
                case 30:
                    i9 = ((api.java.lang.Enum) o4).ordinal();
                    i9 = ((int[]) o11)[i9];
                    if (i9 == i5) { block = 52; continue; }
                case 31:
                    if (i9 == i15) { block = 51; continue; }
                case 32:
                    i7 = 3;
                    if (i9 == i7) { block = 50; continue; }
                case 33:
                    i7 = 4;
                    if (i9 == i7) { block = 35; continue; }
                case 34:
                    i7 = 0;
                    o7 = null;
                    block = 53; continue;
                case 35:
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).layoutHeightSpec;
                    i9 = -2;
                    i7 = api.android.view.ViewGroup.getChildMeasureSpec(i7, i8, i9);
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintDefaultHeight;
                    if (i8 != i5) { block = 37; continue; }
                case 36:
                    i8 = i5;
                    block = 38; continue;
                case 37:
                    i8 = 0;
                    o8 = null;
                case 38:
                    i9 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measureStrategy;
                    i11 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.TRY_GIVEN_DIMENSIONS;
                    if (i9 == i11) { block = 40; continue; }
                case 39:
                    i11 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.USE_GIVEN_DIMENSIONS;
                    if (i9 != i11) { block = 53; continue; }
                case 40:
                    i9 = ((api.android.view.View) o10).getMeasuredWidth();
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    if (i9 != i11) { block = 42; continue; }
                case 41:
                    i9 = i5;
                    block = 43; continue;
                case 42:
                    i9 = 0;
                    o9 = null;
                case 43:
                    i11 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measureStrategy;
                    i12 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.USE_GIVEN_DIMENSIONS;
                    if (i11 == i12) { block = 49; continue; }
                case 44:
                    if (i8 == 0) { block = 49; continue; }
                case 45:
                    if (i8 == 0) { block = 47; continue; }
                case 46:
                    if (i9 != 0) { block = 49; continue; }
                case 47:
                    i8 = (o10 instanceof api.androidx.constraintlayout.widget.Placeholder ? 1 : 0);
                    if (i8 != 0) { block = 49; continue; }
                case 48:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isResolvedVertically();
                    if (i8 == 0) { block = 53; continue; }
                case 49:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    i9 = 0x40000000;
                    i7 = api.android.view.View$MeasureSpec.makeMeasureSpec(i7, i9);
                    block = 53; continue;
                case 50:
                    i9 = 0x40000000;
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).layoutHeightSpec;
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalMargin();
                    i8 = i8 + i11;
                    i11 = -1;
                    i7 = api.android.view.ViewGroup.getChildMeasureSpec(i7, i8, i11);
                    block = 53; continue;
                case 51:
                    i9 = 0x40000000;
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).layoutHeightSpec;
                    i11 = -2;
                    i7 = api.android.view.ViewGroup.getChildMeasureSpec(i7, i8, i11);
                    block = 53; continue;
                case 52:
                    i9 = 0x40000000;
                    i7 = api.android.view.View$MeasureSpec.makeMeasureSpec(i7, i9);
                case 53:
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getParent();
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    if (o8 == null) { block = 64; continue; }
                case 54:
                    o9 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).this$0;
                    i9 = api.androidx.constraintlayout.widget.ConstraintLayout.access$000(o9);
                    i11 = 256;
                    i9 = api.androidx.constraintlayout.core.widgets.Optimizer.enabled(i9, i11);
                    if (i9 == 0) { block = 64; continue; }
                case 55:
                    i9 = ((api.android.view.View) o10).getMeasuredWidth();
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    if (i9 != i11) { block = 64; continue; }
                case 56:
                    i9 = ((api.android.view.View) o10).getMeasuredWidth();
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getWidth();
                    if (i9 >= i11) { block = 64; continue; }
                case 57:
                    i9 = ((api.android.view.View) o10).getMeasuredHeight();
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    if (i9 != i11) { block = 64; continue; }
                case 58:
                    i9 = ((api.android.view.View) o10).getMeasuredHeight();
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getHeight();
                    if (i9 >= i8) { block = 64; continue; }
                case 59:
                    i8 = ((api.android.view.View) o10).getBaseline();
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getBaselineDistance();
                    if (i8 != i9) { block = 64; continue; }
                case 60:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isMeasureRequested();
                    if (i8 != 0) { block = 64; continue; }
                case 61:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getLastHorizontalMeasureSpec();
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    i8 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).isSimilarSpec(i8, i6, i9);
                    if (i8 == 0) { block = 64; continue; }
                case 62:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getLastVerticalMeasureSpec();
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    i8 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).isSimilarSpec(i8, i7, i9);
                    if (i8 == 0) { block = 64; continue; }
                case 63:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredWidth = i3;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredHeight = i3;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getBaselineDistance();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredBaseline = i1;
                    return;
                case 64:
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o3 != o8) { block = 66; continue; }
                case 65:
                    i9 = i5;
                    block = 67; continue;
                case 66:
                    i9 = 0;
                    o9 = null;
                case 67:
                    if (o4 != o8) { block = 69; continue; }
                case 68:
                    i8 = i5;
                    block = 70; continue;
                case 69:
                    i8 = 0;
                    o8 = null;
                case 70:
                    o11 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o4 == o11) { block = 74; continue; }
                case 71:
                    o12 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o4 != o12) { block = 73; continue; }
                case 72:
                    block = 74; continue;
                case 73:
                    i4 = 0;
                    o4 = null;
                    block = 75; continue;
                case 74:
                    i4 = i5;
                case 75:
                    if (o3 == o11) { block = 79; continue; }
                case 76:
                    o11 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o3 != o11) { block = 78; continue; }
                case 77:
                    block = 79; continue;
                case 78:
                    i3 = 0;
                    o3 = null;
                    block = 80; continue;
                case 79:
                    i3 = i5;
                case 80:
                    i11 = 0;
                    o11 = null;
                    if (i9 == 0) { block = 83; continue; }
                case 81:
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mDimensionRatio);
                    i12 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i11));
                    if (i12 <= 0) { block = 83; continue; }
                case 82:
                    i12 = i5;
                    block = 84; continue;
                case 83:
                    i12 = 0;
                    o12 = null;
                case 84:
                    if (i8 == 0) { block = 87; continue; }
                case 85:
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mDimensionRatio);
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i13), Float.intBitsToFloat(i11));
                    if (i11 <= 0) { block = 87; continue; }
                case 86:
                    i11 = i5;
                    block = 88; continue;
                case 87:
                    i11 = 0;
                    o11 = null;
                case 88:
                    if (o10 != null) { block = 90; continue; }
                case 89:
                    return;
                case 90:
                    o13 = ((api.android.view.View) o10).getLayoutParams();
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    i14 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measureStrategy;
                    i15 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.TRY_GIVEN_DIMENSIONS;
                    if (i14 == i15) { block = 98; continue; }
                case 91:
                    i15 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.USE_GIVEN_DIMENSIONS;
                    if (i14 == i15) { block = 98; continue; }
                case 92:
                    if (i9 == 0) { block = 98; continue; }
                case 93:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintDefaultWidth;
                    if (i9 != 0) { block = 98; continue; }
                case 94:
                    if (i8 == 0) { block = 98; continue; }
                case 95:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintDefaultHeight;
                    if (i8 == 0) { block = 97; continue; }
                case 96:
                    block = 98; continue;
                case 97:
                    i0 = -1;
                    i5 = 0;
                    o5 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    block = 129; continue;
                case 98:
                    i8 = (o10 instanceof api.androidx.constraintlayout.widget.VirtualLayout ? 1 : 0);
                    if (i8 == 0) { block = 101; continue; }
                case 99:
                    i8 = (o1 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i8 == 0) { block = 101; continue; }
                case 100:
                    o8 = o1;
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.core.widgets.VirtualLayout.class);
                    o9 = o10;
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.widget.VirtualLayout.class);
                    ((api.androidx.constraintlayout.widget.VirtualLayout) o9).onMeasure(o8, i6, i7);
                    block = 102; continue;
                case 101:
                    ((api.android.view.View) o10).measure(i6, i7);
                case 102:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setLastMeasureSpec(i6, i7);
                    i8 = ((api.android.view.View) o10).getMeasuredWidth();
                    i9 = ((api.android.view.View) o10).getMeasuredHeight();
                    i14 = ((api.android.view.View) o10).getBaseline();
                    i15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintMinWidth;
                    if (i15 <= 0) { block = 104; continue; }
                case 103:
                    i15 = api.java.lang.Math.max(i15, i8);
                    block = 105; continue;
                case 104:
                    i15 = i8;
                case 105:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintMaxWidth;
                    if (i5 <= 0) { block = 107; continue; }
                case 106:
                    i15 = api.java.lang.Math.min(i5, i15);
                case 107:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintMinHeight;
                    if (i5 <= 0) { block = 109; continue; }
                case 108:
                    i5 = api.java.lang.Math.max(i5, i9);
                    i16 = i6;
                    block = 110; continue;
                case 109:
                    i16 = i6;
                    i5 = i9;
                case 110:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintMaxHeight;
                    if (i6 <= 0) { block = 112; continue; }
                case 111:
                    i5 = api.java.lang.Math.min(i6, i5);
                case 112:
                    o6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).this$0;
                    i6 = api.androidx.constraintlayout.widget.ConstraintLayout.access$000(o6);
                    i0 = 1;
                    i6 = api.androidx.constraintlayout.core.widgets.Optimizer.enabled(i6, i0);
                    if (i6 != 0) { block = 119; continue; }
                case 113:
                    i0 = 0x3f000000;
                    if (i12 == 0) { block = 116; continue; }
                case 114:
                    if (i4 == 0) { block = 116; continue; }
                case 115:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mDimensionRatio);
                    i4 = Float.floatToRawIntBits((float) i5);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    i15 = (int) Float.intBitsToFloat(i4);
                    block = 119; continue;
                case 116:
                    if (i11 == 0) { block = 119; continue; }
                case 117:
                    if (i3 == 0) { block = 119; continue; }
                case 118:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mDimensionRatio);
                    i4 = Float.floatToRawIntBits((float) i15);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    i5 = (int) Float.intBitsToFloat(i4);
                case 119:
                    if (i8 != i15) { block = 123; continue; }
                case 120:
                    if (i9 == i5) { block = 122; continue; }
                case 121:
                    block = 123; continue;
                case 122:
                    i0 = -1;
                    block = 129; continue;
                case 123:
                    i0 = 0x40000000;
                    if (i8 == i15) { block = 125; continue; }
                case 124:
                    i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i15, i0);
                    block = 126; continue;
                case 125:
                    i6 = i16;
                case 126:
                    if (i9 == i5) { block = 128; continue; }
                case 127:
                    i7 = api.android.view.View$MeasureSpec.makeMeasureSpec(i5, i0);
                case 128:
                    ((api.android.view.View) o10).measure(i6, i7);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setLastMeasureSpec(i6, i7);
                    i15 = ((api.android.view.View) o10).getMeasuredWidth();
                    i5 = ((api.android.view.View) o10).getMeasuredHeight();
                    i14 = ((api.android.view.View) o10).getBaseline();
                    block = 122; continue;
                case 129:
                    if (i14 == i0) { block = 131; continue; }
                case 130:
                    i0 = 1;
                    block = 132; continue;
                case 131:
                    i0 = 0;
                    o0 = null;
                case 132:
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).horizontalDimension;
                    if (i15 != i3) { block = 136; continue; }
                case 133:
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).verticalDimension;
                    if (i5 == i3) { block = 135; continue; }
                case 134:
                    block = 136; continue;
                case 135:
                    i3 = 0;
                    o3 = null;
                    block = 137; continue;
                case 136:
                    i3 = 1;
                case 137:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredNeedsSolverPass = i3;
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o13).needsBaseline;
                    if (i3 == 0) { block = 139; continue; }
                case 138:
                    i0 = 1;
                case 139:
                    if (i0 == 0) { block = 143; continue; }
                case 140:
                    i3 = -1;
                    if (i14 == i3) { block = 143; continue; }
                case 141:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getBaselineDistance();
                    if (i1 == i14) { block = 143; continue; }
                case 142:
                    i1 = 1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredNeedsSolverPass = i1;
                case 143:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredWidth = i15;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredHeight = i5;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredHasBaseline = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).measuredBaseline = i14;
                    return;
            }
        }
    }
}
