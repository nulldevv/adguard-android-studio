package lowered.androidx.constraintlayout.widget;

/** ConstraintLayout.java (androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) */
public final class ConstraintLayout$LayoutParams {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int CIRCLE = 8;
    public static final int END = 7;
    public static final int GONE_UNSET = -2147483648;
    public static final int HORIZONTAL = 0;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int VERTICAL = 1;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    public int baselineMargin;
    public int baselineToBaseline;
    public int baselineToBottom;
    public int baselineToTop;
    public int bottomToBottom;
    public int bottomToTop;
    public float circleAngle;
    public int circleConstraint;
    public int circleRadius;
    public boolean constrainedHeight;
    public boolean constrainedWidth;
    public String constraintTag;
    public String dimensionRatio;
    public int dimensionRatioSide;
    public float dimensionRatioValue;
    public int editorAbsoluteX;
    public int editorAbsoluteY;
    public int endToEnd;
    public int endToStart;
    public int goneBaselineMargin;
    public int goneBottomMargin;
    public int goneEndMargin;
    public int goneLeftMargin;
    public int goneRightMargin;
    public int goneStartMargin;
    public int goneTopMargin;
    public int guideBegin;
    public int guideEnd;
    public float guidePercent;
    public boolean heightSet;
    public boolean helped;
    public float horizontalBias;
    public int horizontalChainStyle;
    public boolean horizontalDimensionFixed;
    public float horizontalWeight;
    public boolean isGuideline;
    public boolean isHelper;
    public boolean isInPlaceholder;
    public boolean isVirtualGroup;
    public int leftToLeft;
    public int leftToRight;
    public int matchConstraintDefaultHeight;
    public int matchConstraintDefaultWidth;
    public int matchConstraintMaxHeight;
    public int matchConstraintMaxWidth;
    public int matchConstraintMinHeight;
    public int matchConstraintMinWidth;
    public float matchConstraintPercentHeight;
    public float matchConstraintPercentWidth;
    public boolean needsBaseline;
    public int orientation;
    public int resolveGoneLeftMargin;
    public int resolveGoneRightMargin;
    public int resolvedGuideBegin;
    public int resolvedGuideEnd;
    public float resolvedGuidePercent;
    public float resolvedHorizontalBias;
    public int resolvedLeftToLeft;
    public int resolvedLeftToRight;
    public int resolvedRightToLeft;
    public int resolvedRightToRight;
    public int rightToLeft;
    public int rightToRight;
    public int startToEnd;
    public int startToStart;
    public int topToBottom;
    public int topToTop;
    public float verticalBias;
    public int verticalChainStyle;
    public boolean verticalDimensionFixed;
    public float verticalWeight;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object widget;
    public boolean widthSet;
    public int wrapBehaviorInParent;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).$init(arg1, arg2);
        arg1 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd = arg1;
        arg2 = -1082130432;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToTop = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToBottom = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToTop = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToBottom = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBaseline = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToTop = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBottom = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleConstraint = arg1;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleRadius = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleAngle = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd = arg1;
        i2 = -2147483648;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneLeftMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneTopMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneRightMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBottomMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBaselineMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineMargin = i0;
        i3 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widthSet = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).heightSet = i3;
        i4 = 0x3f000000;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalBias = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalBias = Float.intBitsToFloat(i4);
        i5 = 0;
        o5 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatio = o5;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioValue = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioSide = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalWeight = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalWeight = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalChainStyle = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalChainStyle = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight = i0;
        arg2 = 0x3f800000;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentWidth = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentHeight = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteX = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteY = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constraintTag = o5;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).wrapBehaviorInParent = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).needsBaseline = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isGuideline = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isHelper = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isInPlaceholder = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isVirtualGroup = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneLeftMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneRightMargin = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedHorizontalBias = Float.intBitsToFloat(i4);
        oA1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget = oA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).helped = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).$init(arg1, arg2);
                    i0 = -1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd = i0;
                    i1 = -1082130432;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToTop = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToBottom = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToTop = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToBottom = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBaseline = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToTop = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBottom = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleConstraint = i0;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleRadius = i2;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleAngle = Float.intBitsToFloat(i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd = i0;
                    i4 = -2147483648;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneLeftMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneTopMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneRightMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBottomMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBaselineMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineMargin = i2;
                    i5 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widthSet = i5;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).heightSet = i5;
                    i6 = 0x3f000000;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalBias = Float.intBitsToFloat(i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalBias = Float.intBitsToFloat(i6);
                    i7 = 0;
                    o7 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatio = o7;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioValue = Float.intBitsToFloat(i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioSide = i5;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalWeight = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalWeight = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalChainStyle = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalChainStyle = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight = i2;
                    i1 = 0x3f800000;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentWidth = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentHeight = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteX = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteY = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constraintTag = o7;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).wrapBehaviorInParent = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i5;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i5;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).needsBaseline = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isGuideline = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isHelper = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isInPlaceholder = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isVirtualGroup = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = i0;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneLeftMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneRightMargin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedHorizontalBias = Float.intBitsToFloat(i6);
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget = o1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).helped = i2;
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = i2;
                case 1:
                    if (i1 >= iA2) { block = 91; continue; }
                case 2:
                    i4 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    o6 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams$Table.map;
                    i6 = ((api.android.util.SparseIntArray) o6).get(i4);
                    o7 = "ConstraintLayout";
                    i8 = 2;
                    i9 = -2;
                    switch (i6) {
                        case 1: block = 89; continue;
                        case 2: block = 87; continue;
                        case 3: block = 86; continue;
                        case 4: block = 84; continue;
                        case 5: block = 83; continue;
                        case 6: block = 82; continue;
                        case 7: block = 81; continue;
                        case 8: block = 79; continue;
                        case 9: block = 77; continue;
                        case 10: block = 75; continue;
                        case 11: block = 73; continue;
                        case 12: block = 71; continue;
                        case 13: block = 69; continue;
                        case 14: block = 67; continue;
                        case 15: block = 65; continue;
                        case 16: block = 63; continue;
                        case 17: block = 61; continue;
                        case 18: block = 59; continue;
                        case 19: block = 57; continue;
                        case 20: block = 55; continue;
                        case 21: block = 54; continue;
                        case 22: block = 53; continue;
                        case 23: block = 52; continue;
                        case 24: block = 51; continue;
                        case 25: block = 50; continue;
                        case 26: block = 49; continue;
                        case 27: block = 48; continue;
                        case 28: block = 47; continue;
                        case 29: block = 46; continue;
                        case 30: block = 45; continue;
                        case 31: block = 43; continue;
                        case 32: block = 41; continue;
                        case 33: block = 37; continue;
                        case 34: block = 33; continue;
                        case 35: block = 32; continue;
                        case 36: block = 28; continue;
                        case 37: block = 24; continue;
                        case 38: block = 23; continue;
                    }
                case 3:
                    switch (i6) {
                        case 44: block = 22; continue;
                        case 45: block = 21; continue;
                        case 46: block = 20; continue;
                        case 47: block = 19; continue;
                        case 48: block = 18; continue;
                        case 49: block = 17; continue;
                        case 50: block = 16; continue;
                        case 51: block = 15; continue;
                        case 52: block = 13; continue;
                        case 53: block = 11; continue;
                        case 54: block = 10; continue;
                        case 55: block = 9; continue;
                    }
                case 4:
                    switch (i6) {
                        case 64: block = 8; continue;
                        case 65: block = 7; continue;
                        case 66: block = 6; continue;
                    }
                case 5:
                    block = 90; continue;
                case 6:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).wrapBehaviorInParent;
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).wrapBehaviorInParent = i4;
                    block = 90; continue;
                case 7:
                    api.androidx.constraintlayout.widget.ConstraintSet.parseDimensionConstraints(self, arg1, i4, i5);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).heightSet = i5;
                    block = 90; continue;
                case 8:
                    api.androidx.constraintlayout.widget.ConstraintSet.parseDimensionConstraints(self, arg1, i4, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widthSet = i5;
                    block = 90; continue;
                case 9:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBaselineMargin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBaselineMargin = i4;
                    block = 90; continue;
                case 10:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineMargin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineMargin = i4;
                    block = 90; continue;
                case 11:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBottom;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBottom = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 12:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBottom = i4;
                    block = 90; continue;
                case 13:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToTop;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToTop = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 14:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToTop = i4;
                    block = 90; continue;
                case 15:
                    o4 = ((api.android.content.res.TypedArray) arg1).getString(i4);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constraintTag = o4;
                    block = 90; continue;
                case 16:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteY;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteY = i4;
                    block = 90; continue;
                case 17:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteX;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteX = i4;
                    block = 90; continue;
                case 18:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalChainStyle = i4;
                    block = 90; continue;
                case 19:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalChainStyle = i4;
                    block = 90; continue;
                case 20:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalWeight);
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i4, Float.intBitsToFloat(i6)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalWeight = Float.intBitsToFloat(i4);
                    block = 90; continue;
                case 21:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalWeight);
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i4, Float.intBitsToFloat(i6)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalWeight = Float.intBitsToFloat(i4);
                    block = 90; continue;
                case 22:
                    o4 = ((api.android.content.res.TypedArray) arg1).getString(i4);
                    api.androidx.constraintlayout.widget.ConstraintSet.parseDimensionRatioString(self, o4);
                    block = 90; continue;
                case 23:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentHeight);
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i4, Float.intBitsToFloat(i6)));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentHeight = Float.intBitsToFloat(i4);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight = i8;
                    block = 90; continue;
                case 24:
                    try {
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight;
                        i6 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight = i6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 90; continue;
                case 26:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight;
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i6);
                    if (i4 != i9) { block = 90; continue; }
                case 27:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight = i9;
                    block = 90; continue;
                case 28:
                    try {
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight;
                        i6 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight = i6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    block = 90; continue;
                case 30:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight;
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i6);
                    if (i4 != i9) { block = 90; continue; }
                case 31:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight = i9;
                    block = 90; continue;
                case 32:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentWidth);
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i4, Float.intBitsToFloat(i6)));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentWidth = Float.intBitsToFloat(i4);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth = i8;
                    block = 90; continue;
                case 33:
                    try {
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth;
                        i6 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth = i6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 34:
                    block = 90; continue;
                case 35:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth;
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i6);
                    if (i4 != i9) { block = 90; continue; }
                case 36:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth = i9;
                    block = 90; continue;
                case 37:
                    try {
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth;
                        i6 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth = i6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 38:
                    block = 90; continue;
                case 39:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth;
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i6);
                    if (i4 != i9) { block = 90; continue; }
                case 40:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth = i9;
                    block = 90; continue;
                case 41:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight = i4;
                    if (i4 != i5) { block = 90; continue; }
                case 42:
                    o4 = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o7, o4);
                    block = 90; continue;
                case 43:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth = i4;
                    if (i4 != i5) { block = 90; continue; }
                case 44:
                    o4 = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o7, o4);
                    block = 90; continue;
                case 45:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalBias);
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i4, Float.intBitsToFloat(i6)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalBias = Float.intBitsToFloat(i4);
                    block = 90; continue;
                case 46:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalBias);
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i4, Float.intBitsToFloat(i6)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalBias = Float.intBitsToFloat(i4);
                    block = 90; continue;
                case 47:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight;
                    i4 = ((api.android.content.res.TypedArray) arg1).getBoolean(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight = i4;
                    block = 90; continue;
                case 48:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth;
                    i4 = ((api.android.content.res.TypedArray) arg1).getBoolean(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth = i4;
                    block = 90; continue;
                case 49:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin = i4;
                    block = 90; continue;
                case 50:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin = i4;
                    block = 90; continue;
                case 51:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBottomMargin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBottomMargin = i4;
                    block = 90; continue;
                case 52:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneRightMargin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneRightMargin = i4;
                    block = 90; continue;
                case 53:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneTopMargin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneTopMargin = i4;
                    block = 90; continue;
                case 54:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneLeftMargin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneLeftMargin = i4;
                    block = 90; continue;
                case 55:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 56:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd = i4;
                    block = 90; continue;
                case 57:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 58:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart = i4;
                    block = 90; continue;
                case 59:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 60:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart = i4;
                    block = 90; continue;
                case 61:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 62:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd = i4;
                    block = 90; continue;
                case 63:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBaseline;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBaseline = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 64:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBaseline = i4;
                    block = 90; continue;
                case 65:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToBottom;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToBottom = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 66:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToBottom = i4;
                    block = 90; continue;
                case 67:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToTop;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToTop = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 68:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToTop = i4;
                    block = 90; continue;
                case 69:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToBottom;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToBottom = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 70:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToBottom = i4;
                    block = 90; continue;
                case 71:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToTop;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToTop = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 72:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToTop = i4;
                    block = 90; continue;
                case 73:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 74:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight = i4;
                    block = 90; continue;
                case 75:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 76:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft = i4;
                    block = 90; continue;
                case 77:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 78:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight = i4;
                    block = 90; continue;
                case 79:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 80:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft = i4;
                    block = 90; continue;
                case 81:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent);
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i4, Float.intBitsToFloat(i6)));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent = Float.intBitsToFloat(i4);
                    block = 90; continue;
                case 82:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd = i4;
                    block = 90; continue;
                case 83:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin = i4;
                    block = 90; continue;
                case 84:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleAngle);
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i4, Float.intBitsToFloat(i6)));
                    i6 = 0x43b40000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) % Float.intBitsToFloat(i6));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleAngle = Float.intBitsToFloat(i4);
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    if (i7 >= 0) { block = 90; continue; }
                case 85:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) % Float.intBitsToFloat(i6));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleAngle = Float.intBitsToFloat(i4);
                    block = 90; continue;
                case 86:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleRadius;
                    i4 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleRadius = i4;
                    block = 90; continue;
                case 87:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleConstraint;
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleConstraint = i6;
                    if (i6 != i0) { block = 90; continue; }
                case 88:
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleConstraint = i4;
                    block = 90; continue;
                case 89:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation;
                    i4 = ((api.android.content.res.TypedArray) arg1).getInt(i4, i6);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation = i4;
                case 90:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 91:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).validate();
                    return;
            }
        }
    }

    /** <init>(Landroid/view/ViewGroup$LayoutParams;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).$init(arg1);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd = iA1;
        i0 = -1082130432;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToTop = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToBottom = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToTop = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToBottom = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBaseline = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToTop = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBottom = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleConstraint = iA1;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleRadius = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleAngle = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd = iA1;
        i3 = -2147483648;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneLeftMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneTopMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneRightMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBottomMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBaselineMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineMargin = i1;
        i4 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widthSet = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).heightSet = i4;
        i5 = 0x3f000000;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalBias = Float.intBitsToFloat(i5);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalBias = Float.intBitsToFloat(i5);
        i6 = 0;
        o6 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatio = o6;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioValue = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioSide = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalWeight = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalWeight = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalChainStyle = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalChainStyle = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight = i1;
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentWidth = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentHeight = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteX = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteY = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constraintTag = o6;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).wrapBehaviorInParent = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).needsBaseline = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isGuideline = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isHelper = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isInPlaceholder = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isVirtualGroup = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneLeftMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneRightMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedHorizontalBias = Float.intBitsToFloat(i5);
        arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).helped = i1;
        return;
    }

    /** <init>(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).$init$2(arg1);
        i0 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd = i0;
        i1 = -1082130432;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToTop = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToBottom = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToTop = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToBottom = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBaseline = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToTop = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBottom = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleConstraint = i0;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleRadius = i2;
        i3 = 0;
        o3 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleAngle = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd = i0;
        i4 = -2147483648;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneLeftMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneTopMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneRightMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBottomMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBaselineMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineMargin = i2;
        i5 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widthSet = i5;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).heightSet = i5;
        i6 = 0x3f000000;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalBias = Float.intBitsToFloat(i6);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalBias = Float.intBitsToFloat(i6);
        i7 = 0;
        o7 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatio = o7;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioValue = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioSide = i5;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalWeight = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalWeight = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalChainStyle = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalChainStyle = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight = i2;
        i1 = 0x3f800000;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentWidth = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentHeight = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteX = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteY = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constraintTag = o7;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).wrapBehaviorInParent = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i5;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i5;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).needsBaseline = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isGuideline = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isHelper = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isInPlaceholder = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isVirtualGroup = i2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneLeftMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneRightMargin = i4;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedHorizontalBias = Float.intBitsToFloat(i6);
        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).helped = i2;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).guideBegin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).guideEnd;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).guidePercent);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).leftToLeft;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).leftToRight;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).rightToLeft;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).rightToRight;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).topToTop;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToTop = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).topToBottom;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).topToBottom = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).bottomToTop;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToTop = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).bottomToBottom;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).bottomToBottom = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).baselineToBaseline;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBaseline = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).baselineToTop;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToTop = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).baselineToBottom;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineToBottom = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).circleConstraint;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleConstraint = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).circleRadius;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleRadius = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).circleAngle);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).circleAngle = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).startToEnd;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).startToStart;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).endToStart;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).endToEnd;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).goneLeftMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneLeftMargin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).goneTopMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneTopMargin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).goneRightMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneRightMargin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).goneBottomMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBottomMargin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).goneStartMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).goneEndMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).goneBaselineMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneBaselineMargin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).baselineMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).baselineMargin = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).horizontalBias);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalBias = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).verticalBias);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalBias = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).dimensionRatio;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatio = o0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).dimensionRatioValue);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioValue = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).dimensionRatioSide;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).dimensionRatioSide = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).horizontalWeight);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalWeight = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).verticalWeight);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalWeight = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).horizontalChainStyle;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalChainStyle = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).verticalChainStyle;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalChainStyle = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).constrainedWidth;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).constrainedHeight;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).matchConstraintDefaultWidth;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).matchConstraintDefaultHeight;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).matchConstraintMinWidth;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinWidth = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).matchConstraintMaxWidth;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxWidth = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).matchConstraintMinHeight;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMinHeight = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).matchConstraintMaxHeight;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintMaxHeight = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).matchConstraintPercentWidth);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentWidth = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).matchConstraintPercentHeight);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintPercentHeight = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).editorAbsoluteX;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteX = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).editorAbsoluteY;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).editorAbsoluteY = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).orientation;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).horizontalDimensionFixed;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).verticalDimensionFixed;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).needsBaseline;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).needsBaseline = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).isGuideline;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isGuideline = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).resolvedLeftToLeft;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).resolvedLeftToRight;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).resolvedRightToLeft;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).resolvedRightToRight;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).resolveGoneLeftMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneLeftMargin = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).resolveGoneRightMargin;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneRightMargin = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).resolvedHorizontalBias);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedHorizontalBias = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).constraintTag;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constraintTag = o0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).wrapBehaviorInParent;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).wrapBehaviorInParent = i0;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).widget;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget = o0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).widthSet;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widthSet = i0;
        iA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).heightSet;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).heightSet = iA1;
        return;
    }

    /** getConstraintTag()Ljava/lang/String; */
    public static Object getConstraintTag(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constraintTag;
        return o0;
    }

    /** getConstraintWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getConstraintWidget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget;
        return o0;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).reset();
                case 2:
                    return;
            }
        }
    }

    /** resolveLayoutDirection(I)V */
    public static void resolveLayoutDirection(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) self).leftMargin;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) self).rightMargin;
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).$parent$resolveLayoutDirection(arg1);
                    arg1 = ((api.android.view.ViewGroup$MarginLayoutParams) self).getLayoutDirection();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i3 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = i3;
                    block = 3; continue;
                case 2:
                    arg1 = i2;
                case 3:
                    i4 = -1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = i4;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneLeftMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneLeftMargin = i5;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneRightMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneRightMargin = i5;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalBias);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedHorizontalBias = Float.intBitsToFloat(i5);
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuideBegin = i6;
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuideEnd = i7;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuidePercent = Float.intBitsToFloat(i8);
                    i9 = -2147483648;
                    if (arg1 == 0) { block = 27; continue; }
                case 4:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd;
                    if (arg1 == i4) { block = 7; continue; }
                case 5:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = arg1;
                case 6:
                    i2 = i3;
                    block = 9; continue;
                case 7:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart;
                    if (arg1 == i4) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = arg1;
                    block = 6; continue;
                case 9:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart;
                    if (arg1 == i4) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = arg1;
                    i2 = i3;
                case 11:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd;
                    if (arg1 == i4) { block = 13; continue; }
                case 12:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = arg1;
                    i2 = i3;
                case 13:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin;
                    if (arg1 == i9) { block = 15; continue; }
                case 14:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneRightMargin = arg1;
                case 15:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin;
                    if (arg1 == i9) { block = 17; continue; }
                case 16:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneLeftMargin = arg1;
                case 17:
                    arg1 = 0x3f800000;
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedHorizontalBias = Float.intBitsToFloat(i2);
                case 19:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isGuideline;
                    if (i2 == 0) { block = 39; continue; }
                case 20:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation;
                    if (i2 != i3) { block = 39; continue; }
                case 21:
                    i2 = -1082130432;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i8), Float.intBitsToFloat(i2));
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(i8));
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuidePercent = Float.intBitsToFloat(arg1);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuideBegin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuideEnd = i4;
                    block = 39; continue;
                case 23:
                    if (i6 == i4) { block = 25; continue; }
                case 24:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuideEnd = i6;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuideBegin = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuidePercent = Float.intBitsToFloat(i2);
                    block = 39; continue;
                case 25:
                    if (i7 == i4) { block = 39; continue; }
                case 26:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuideBegin = i7;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuideEnd = i4;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedGuidePercent = Float.intBitsToFloat(i2);
                    block = 39; continue;
                case 27:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd;
                    if (arg1 == i4) { block = 29; continue; }
                case 28:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = arg1;
                case 29:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart;
                    if (arg1 == i4) { block = 31; continue; }
                case 30:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = arg1;
                case 31:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart;
                    if (arg1 == i4) { block = 33; continue; }
                case 32:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = arg1;
                case 33:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd;
                    if (arg1 == i4) { block = 35; continue; }
                case 34:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = arg1;
                case 35:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneStartMargin;
                    if (arg1 == i9) { block = 37; continue; }
                case 36:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneLeftMargin = arg1;
                case 37:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).goneEndMargin;
                    if (arg1 == i9) { block = 39; continue; }
                case 38:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolveGoneRightMargin = arg1;
                case 39:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToStart;
                    if (arg1 != i4) { block = 59; continue; }
                case 40:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).endToEnd;
                    if (arg1 != i4) { block = 59; continue; }
                case 41:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToStart;
                    if (arg1 != i4) { block = 59; continue; }
                case 42:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).startToEnd;
                    if (arg1 != i4) { block = 59; continue; }
                case 43:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToLeft;
                    if (arg1 == i4) { block = 47; continue; }
                case 44:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToLeft = arg1;
                    arg1 = ((api.android.view.ViewGroup$MarginLayoutParams) self).rightMargin;
                    if (arg1 > 0) { block = 51; continue; }
                case 45:
                    if (i1 <= 0) { block = 51; continue; }
                case 46:
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).rightMargin = i1;
                    block = 51; continue;
                case 47:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).rightToRight;
                    if (arg1 == i4) { block = 51; continue; }
                case 48:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedRightToRight = arg1;
                    arg1 = ((api.android.view.ViewGroup$MarginLayoutParams) self).rightMargin;
                    if (arg1 > 0) { block = 51; continue; }
                case 49:
                    if (i1 <= 0) { block = 51; continue; }
                case 50:
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).rightMargin = i1;
                case 51:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToLeft;
                    if (arg1 == i4) { block = 55; continue; }
                case 52:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToLeft = arg1;
                    arg1 = ((api.android.view.ViewGroup$MarginLayoutParams) self).leftMargin;
                    if (arg1 > 0) { block = 59; continue; }
                case 53:
                    if (i0 <= 0) { block = 59; continue; }
                case 54:
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).leftMargin = i0;
                    block = 59; continue;
                case 55:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).leftToRight;
                    if (arg1 == i4) { block = 59; continue; }
                case 56:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).resolvedLeftToRight = arg1;
                    arg1 = ((api.android.view.ViewGroup$MarginLayoutParams) self).leftMargin;
                    if (arg1 > 0) { block = 59; continue; }
                case 57:
                    if (i0 <= 0) { block = 59; continue; }
                case 58:
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).leftMargin = i0;
                case 59:
                    return;
            }
        }
    }

    /** setWidgetDebugName(Ljava/lang/String;)V */
    public static void setWidgetDebugName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setDebugName(arg1);
        return;
    }

    /** validate()V */
    public static void validate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isGuideline = i0;
                    i1 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i1;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) self).width;
                    i3 = -2;
                    if (i2 != i3) { block = 4; continue; }
                case 1:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth;
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i0;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth;
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth = i1;
                case 4:
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) self).height;
                    if (i4 != i3) { block = 8; continue; }
                case 5:
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight;
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i0;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight;
                    if (i5 != 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight = i1;
                case 8:
                    i5 = -1;
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    if (i2 != i5) { block = 13; continue; }
                case 10:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i0;
                    if (i2 != 0) { block = 13; continue; }
                case 11:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultWidth;
                    if (i2 != i1) { block = 13; continue; }
                case 12:
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).width = i3;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedWidth = i1;
                case 13:
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    if (i4 != i5) { block = 18; continue; }
                case 15:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i0;
                    if (i4 != 0) { block = 18; continue; }
                case 16:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).matchConstraintDefaultHeight;
                    if (i0 != i1) { block = 18; continue; }
                case 17:
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).height = i3;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).constrainedHeight = i1;
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guidePercent);
                    i2 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 21; continue; }
                case 19:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideBegin;
                    if (i0 != i5) { block = 21; continue; }
                case 20:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).guideEnd;
                    if (i0 == i5) { block = 24; continue; }
                case 21:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).isGuideline = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).horizontalDimensionFixed = i1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).verticalDimensionFixed = i1;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget;
                    i0 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    o0 = api.androidx.constraintlayout.core.widgets.Guideline.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o0).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget = o0;
                case 23:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).widget;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) self).orientation;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o0).setOrientation(i1);
                case 24:
                    return;
            }
        }
    }
}
