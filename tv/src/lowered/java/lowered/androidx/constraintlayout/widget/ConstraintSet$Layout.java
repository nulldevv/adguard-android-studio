package lowered.androidx.constraintlayout.widget;

/** ConstraintSet.java (androidx.constraintlayout.widget.ConstraintSet$Layout) */
public final class ConstraintSet$Layout {
    public static final int BARRIER_ALLOWS_GONE_WIDGETS = 75;
    public static final int BARRIER_DIRECTION = 72;
    public static final int BARRIER_MARGIN = 73;
    public static final int BASELINE_TO_BASELINE = 1;
    public static final int BOTTOM_MARGIN = 2;
    public static final int BOTTOM_TO_BOTTOM = 3;
    public static final int BOTTOM_TO_TOP = 4;
    public static final int CHAIN_USE_RTL = 71;
    public static final int CIRCLE = 61;
    public static final int CIRCLE_ANGLE = 63;
    public static final int CIRCLE_RADIUS = 62;
    public static final int CONSTRAINT_REFERENCED_IDS = 74;
    public static final int DIMENSION_RATIO = 5;
    public static final int EDITOR_ABSOLUTE_X = 6;
    public static final int EDITOR_ABSOLUTE_Y = 7;
    public static final int END_MARGIN = 8;
    public static final int END_TO_END = 9;
    public static final int END_TO_START = 10;
    public static final int GONE_BOTTOM_MARGIN = 11;
    public static final int GONE_END_MARGIN = 12;
    public static final int GONE_LEFT_MARGIN = 13;
    public static final int GONE_RIGHT_MARGIN = 14;
    public static final int GONE_START_MARGIN = 15;
    public static final int GONE_TOP_MARGIN = 16;
    public static final int GUIDE_BEGIN = 17;
    public static final int GUIDE_END = 18;
    public static final int GUIDE_PERCENT = 19;
    public static final int HEIGHT_PERCENT = 70;
    public static final int HORIZONTAL_BIAS = 20;
    public static final int HORIZONTAL_STYLE = 39;
    public static final int HORIZONTAL_WEIGHT = 37;
    public static final int LAYOUT_CONSTRAINT_HEIGHT = 42;
    public static final int LAYOUT_CONSTRAINT_WIDTH = 41;
    public static final int LAYOUT_HEIGHT = 21;
    public static final int LAYOUT_WIDTH = 22;
    public static final int LEFT_MARGIN = 23;
    public static final int LEFT_TO_LEFT = 24;
    public static final int LEFT_TO_RIGHT = 25;
    public static final int ORIENTATION = 26;
    public static final int RIGHT_MARGIN = 27;
    public static final int RIGHT_TO_LEFT = 28;
    public static final int RIGHT_TO_RIGHT = 29;
    public static final int START_MARGIN = 30;
    public static final int START_TO_END = 31;
    public static final int START_TO_START = 32;
    public static final int TOP_MARGIN = 33;
    public static final int TOP_TO_BOTTOM = 34;
    public static final int TOP_TO_TOP = 35;
    public static final int UNSET = -1;
    public static final int UNSET_GONE_MARGIN = -2147483648;
    public static final int UNUSED = 76;
    public static final int VERTICAL_BIAS = 36;
    public static final int VERTICAL_STYLE = 40;
    public static final int VERTICAL_WEIGHT = 38;
    public static final int WIDTH_PERCENT = 69;
    /** Landroid/util/SparseIntArray; */
    public static Object mapToConstant;
    public int baselineMargin;
    public int baselineToBaseline;
    public int baselineToBottom;
    public int baselineToTop;
    public int bottomMargin;
    public int bottomToBottom;
    public int bottomToTop;
    public float circleAngle;
    public int circleConstraint;
    public int circleRadius;
    public boolean constrainedHeight;
    public boolean constrainedWidth;
    public String dimensionRatio;
    public int editorAbsoluteX;
    public int editorAbsoluteY;
    public int endMargin;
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
    public int heightDefault;
    public int heightMax;
    public int heightMin;
    public float heightPercent;
    public float horizontalBias;
    public int horizontalChainStyle;
    public float horizontalWeight;
    public int leftMargin;
    public int leftToLeft;
    public int leftToRight;
    public boolean mApply;
    public boolean mBarrierAllowsGoneWidgets;
    public int mBarrierDirection;
    public int mBarrierMargin;
    public String mConstraintTag;
    public int mHeight;
    public int mHelperType;
    public boolean mIsGuideline;
    public boolean mOverride;
    public String mReferenceIdString;
    /** [I */
    public int[] mReferenceIds;
    public int mWidth;
    public int mWrapBehavior;
    public int orientation;
    public int rightMargin;
    public int rightToLeft;
    public int rightToRight;
    public int startMargin;
    public int startToEnd;
    public int startToStart;
    public int topMargin;
    public int topToBottom;
    public int topToTop;
    public float verticalBias;
    public int verticalChainStyle;
    public float verticalWeight;
    public int widthDefault;
    public int widthMax;
    public int widthMin;
    public float widthPercent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant = o0;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintLeft_toLeftOf;
        i2 = 24;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintLeft_toRightOf;
        i2 = 25;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintRight_toLeftOf;
        i2 = 28;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintRight_toRightOf;
        i2 = 29;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintTop_toTopOf;
        i2 = 35;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintTop_toBottomOf;
        i2 = 34;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintBottom_toTopOf;
        i2 = 4;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintBottom_toBottomOf;
        i2 = 3;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintBaseline_toBaselineOf;
        i2 = 1;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_editor_absoluteX;
        i2 = 6;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_editor_absoluteY;
        i2 = 7;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintGuide_begin;
        i2 = 17;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintGuide_end;
        i2 = 18;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintGuide_percent;
        i2 = 19;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_orientation;
        i2 = 26;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintStart_toEndOf;
        i2 = 31;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintStart_toStartOf;
        i2 = 32;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintEnd_toStartOf;
        i2 = 10;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintEnd_toEndOf;
        i2 = 9;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_goneMarginLeft;
        i2 = 13;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_goneMarginTop;
        i2 = 16;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_goneMarginRight;
        i2 = 14;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_goneMarginBottom;
        i2 = 11;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_goneMarginStart;
        i2 = 15;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_goneMarginEnd;
        i2 = 12;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintVertical_weight;
        i2 = 38;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintHorizontal_weight;
        i2 = 37;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintHorizontal_chainStyle;
        i2 = 39;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintVertical_chainStyle;
        i2 = 40;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintHorizontal_bias;
        i2 = 20;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintVertical_bias;
        i2 = 36;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintDimensionRatio;
        i2 = 5;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintLeft_creator;
        i2 = 76;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintTop_creator;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintRight_creator;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintBottom_creator;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintBaseline_creator;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_layout_marginLeft;
        i2 = 23;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_layout_marginRight;
        i2 = 27;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_layout_marginStart;
        i2 = 30;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_layout_marginEnd;
        i2 = 8;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_layout_marginTop;
        i2 = 33;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_layout_marginBottom;
        i2 = 2;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_layout_width;
        i2 = 22;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_android_layout_height;
        i2 = 21;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintWidth;
        i2 = 41;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintHeight;
        i3 = 42;
        ((api.android.util.SparseIntArray) o0).append(i1, i3);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constrainedWidth;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constrainedHeight;
        ((api.android.util.SparseIntArray) o0).append(i1, i3);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_wrapBehaviorInParent;
        i2 = 97;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintCircle;
        i2 = 61;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintCircleRadius;
        i2 = 62;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintCircleAngle;
        i2 = 63;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintWidth_percent;
        i2 = 69;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_layout_constraintHeight_percent;
        i2 = 70;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_chainUseRtl;
        i2 = 71;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_barrierDirection;
        i2 = 72;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_barrierMargin;
        i2 = 73;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_constraint_referenced_ids;
        i2 = 74;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Layout_barrierAllowsGoneWidgets;
        i2 = 75;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mIsGuideline = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mApply = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mOverride = i0;
        i1 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guideBegin = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guideEnd = i1;
        i2 = -1082130432;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guidePercent = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftToLeft = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftToRight = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightToLeft = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightToRight = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topToTop = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topToBottom = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomToTop = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomToBottom = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToBaseline = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToTop = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToBottom = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startToEnd = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startToStart = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endToStart = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endToEnd = i1;
        i3 = 0x3f000000;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalBias = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalBias = Float.intBitsToFloat(i3);
        i3 = 0;
        o3 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).dimensionRatio = o3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleConstraint = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleRadius = i0;
        i3 = 0;
        o3 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleAngle = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).editorAbsoluteX = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).editorAbsoluteY = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).orientation = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftMargin = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightMargin = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topMargin = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomMargin = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endMargin = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startMargin = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineMargin = i0;
        i3 = -2147483648;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneLeftMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneTopMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneRightMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneBottomMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneEndMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneStartMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneBaselineMargin = i3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalWeight = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalWeight = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalChainStyle = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalChainStyle = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthDefault = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightDefault = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthMax = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightMax = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthMin = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightMin = i1;
        i2 = 0x3f800000;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthPercent = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightPercent = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierDirection = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierMargin = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mHelperType = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).constrainedWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).constrainedHeight = i0;
        i1 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierAllowsGoneWidgets = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mWrapBehavior = i0;
        return;
    }

    /** copyFrom(Landroidx/constraintlayout/widget/ConstraintSet$Layout;)V */
    public static void copyFrom(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mIsGuideline;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mIsGuideline = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mWidth;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mWidth = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mApply;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mApply = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mHeight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mHeight = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).guideBegin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guideBegin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).guideEnd;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guideEnd = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).guidePercent);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guidePercent = Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).leftToLeft;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftToLeft = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).leftToRight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftToRight = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).rightToLeft;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightToLeft = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).rightToRight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightToRight = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).topToTop;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topToTop = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).topToBottom;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topToBottom = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).bottomToTop;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomToTop = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).bottomToBottom;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomToBottom = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).baselineToBaseline;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToBaseline = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).baselineToTop;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToTop = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).baselineToBottom;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToBottom = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).startToEnd;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startToEnd = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).startToStart;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startToStart = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).endToStart;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endToStart = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).endToEnd;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endToEnd = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).horizontalBias);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalBias = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).verticalBias);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalBias = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).dimensionRatio;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).dimensionRatio = o0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).circleConstraint;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleConstraint = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).circleRadius;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleRadius = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).circleAngle);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleAngle = Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).editorAbsoluteX;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).editorAbsoluteX = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).editorAbsoluteY;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).editorAbsoluteY = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).orientation;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).orientation = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).leftMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).rightMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).topMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).bottomMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).endMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).startMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).baselineMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).goneLeftMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneLeftMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).goneTopMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneTopMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).goneRightMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneRightMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).goneBottomMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneBottomMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).goneEndMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneEndMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).goneStartMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneStartMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).goneBaselineMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneBaselineMargin = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).verticalWeight);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalWeight = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).horizontalWeight);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalWeight = Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).horizontalChainStyle;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalChainStyle = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).verticalChainStyle;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalChainStyle = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).widthDefault;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthDefault = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).heightDefault;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightDefault = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).widthMax;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthMax = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).heightMax;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightMax = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).widthMin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthMin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).heightMin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightMin = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).widthPercent);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthPercent = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).heightPercent);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightPercent = Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mBarrierDirection;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierDirection = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mBarrierMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierMargin = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mHelperType;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mHelperType = i0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mConstraintTag;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mConstraintTag = o0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mReferenceIds;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mReferenceIds = o0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mReferenceIds = o0;
                case 3:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mReferenceIdString;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mReferenceIdString = o0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).constrainedWidth;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).constrainedWidth = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).constrainedHeight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).constrainedHeight = i0;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mBarrierAllowsGoneWidgets;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierAllowsGoneWidgets = i0;
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mWrapBehavior;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mWrapBehavior = iA1;
                    return;
            }
        }
    }

    /** dump(Landroidx/constraintlayout/motion/widget/MotionScene;Ljava/lang/StringBuilder;)V */
    public static void dump(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o0 = ((api.java.lang.Class) o0).getDeclaredFields();
                    o1 = "\n";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 18; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i1];
                    o3 = ((api.java.lang.reflect.Field) o2).getName();
                    i4 = ((api.java.lang.reflect.Field) o2).getModifiers();
                    i4 = api.java.lang.reflect.Modifier.isStatic(i4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 17; continue;
                case 4:
                    try {
                        o4 = ((api.java.lang.reflect.Field) o2).get(self);
                        o2 = ((api.java.lang.reflect.Field) o2).getType();
                        o5 = api.java.lang.Integer.TYPE;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    o6 = "\"\n";
                    o7 = " = \"";
                    o8 = "    ";
                    if (o2 != o5) { block = 12; continue; }
                case 6:
                    try {
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                        i2 = ((api.java.lang.Integer) o4).intValue();
                        i5 = -1;
                        if (i2 == i5) { block = 17; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.java.lang.Integer) o4).intValue();
                        o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).lookUpConstraintName(i2);
                        ((api.java.lang.StringBuilder) arg2).append(o8);
                        ((api.java.lang.StringBuilder) arg2).append(o3);
                        ((api.java.lang.StringBuilder) arg2).append(o7);
                        if (o2 != null) { block = 9; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        o4 = o2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        ((api.java.lang.StringBuilder) arg2).append$2(o4);
                        ((api.java.lang.StringBuilder) arg2).append(o6);
                        block = 17; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o2 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o5 = api.java.lang.Float.TYPE;
                        if (o2 != o5) { block = 17; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Float.class);
                        i2 = Float.floatToRawIntBits(((api.java.lang.Float) o4).floatValue());
                        i5 = -1082130432;
                        i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5));
                        if (i2 == 0) { block = 17; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        ((api.java.lang.StringBuilder) arg2).append(o8);
                        ((api.java.lang.StringBuilder) arg2).append(o3);
                        ((api.java.lang.StringBuilder) arg2).append(o7);
                        ((api.java.lang.StringBuilder) arg2).append$2(o4);
                        ((api.java.lang.StringBuilder) arg2).append(o6);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.java.lang.Throwable) o2).printStackTrace();
                case 17:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 18:
                    return;
            }
        }
    }

    /** fillFromAttributeList(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void fillFromAttributeList(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.R$styleable.Layout;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mApply = iA2;
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 79; continue; }
                case 2:
                    i3 = ((api.android.content.res.TypedArray) arg1).getIndex(i2);
                    o4 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
                    i4 = ((api.android.util.SparseIntArray) o4).get(i3);
                    i5 = 80;
                    if (i4 == i5) { block = 77; continue; }
                case 3:
                    i5 = 81;
                    if (i4 == i5) { block = 76; continue; }
                case 4:
                    i5 = 97;
                    if (i4 == i5) { block = 75; continue; }
                case 5:
                    switch (i4) {
                        case 1: block = 74; continue;
                        case 2: block = 73; continue;
                        case 3: block = 72; continue;
                        case 4: block = 71; continue;
                        case 5: block = 70; continue;
                        case 6: block = 69; continue;
                        case 7: block = 68; continue;
                        case 8: block = 67; continue;
                        case 9: block = 66; continue;
                        case 10: block = 65; continue;
                        case 11: block = 64; continue;
                        case 12: block = 63; continue;
                        case 13: block = 62; continue;
                        case 14: block = 61; continue;
                        case 15: block = 60; continue;
                        case 16: block = 59; continue;
                        case 17: block = 58; continue;
                        case 18: block = 57; continue;
                        case 19: block = 56; continue;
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
                        case 31: block = 44; continue;
                        case 32: block = 43; continue;
                        case 33: block = 42; continue;
                        case 34: block = 41; continue;
                        case 35: block = 40; continue;
                        case 36: block = 39; continue;
                        case 37: block = 38; continue;
                        case 38: block = 37; continue;
                        case 39: block = 36; continue;
                        case 40: block = 35; continue;
                        case 41: block = 34; continue;
                        case 42: block = 33; continue;
                    }
                case 6:
                    switch (i4) {
                        case 54: block = 32; continue;
                        case 55: block = 31; continue;
                        case 56: block = 30; continue;
                        case 57: block = 29; continue;
                        case 58: block = 28; continue;
                        case 59: block = 27; continue;
                    }
                case 7:
                    switch (i4) {
                        case 61: block = 26; continue;
                        case 62: block = 25; continue;
                        case 63: block = 24; continue;
                    }
                case 8:
                    i5 = 0x3f800000;
                    o6 = "   ";
                    o7 = "ConstraintSet";
                    switch (i4) {
                        case 69: block = 23; continue;
                        case 70: block = 22; continue;
                        case 71: block = 21; continue;
                        case 72: block = 20; continue;
                        case 73: block = 19; continue;
                        case 74: block = 18; continue;
                        case 75: block = 17; continue;
                        case 76: block = 16; continue;
                        case 77: block = 15; continue;
                    }
                case 9:
                    switch (i4) {
                        case 91: block = 14; continue;
                        case 92: block = 13; continue;
                        case 93: block = 12; continue;
                        case 94: block = 11; continue;
                    }
                case 10:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Unknown attribute 0x";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = api.java.lang.Integer.toHexString(i3);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    o5 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
                    i3 = ((api.android.util.SparseIntArray) o5).get(i3);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o7, o3);
                    block = 78; continue;
                case 11:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneBaselineMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneBaselineMargin = i3;
                    block = 78; continue;
                case 12:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineMargin = i3;
                    block = 78; continue;
                case 13:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToBottom;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToBottom = i3;
                    block = 78; continue;
                case 14:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToTop;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToTop = i3;
                    block = 78; continue;
                case 15:
                    o3 = ((api.android.content.res.TypedArray) arg1).getString(i3);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mConstraintTag = o3;
                    block = 78; continue;
                case 16:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "unused attribute 0x";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = api.java.lang.Integer.toHexString(i3);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    o5 = api.androidx.constraintlayout.widget.ConstraintSet$Layout.mapToConstant;
                    i3 = ((api.android.util.SparseIntArray) o5).get(i3);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o7, o3);
                    block = 78; continue;
                case 17:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierAllowsGoneWidgets;
                    i3 = ((api.android.content.res.TypedArray) arg1).getBoolean(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierAllowsGoneWidgets = i3;
                    block = 78; continue;
                case 18:
                    o3 = ((api.android.content.res.TypedArray) arg1).getString(i3);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mReferenceIdString = o3;
                    block = 78; continue;
                case 19:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierMargin = i3;
                    block = 78; continue;
                case 20:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierDirection;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mBarrierDirection = i3;
                    block = 78; continue;
                case 21:
                    o3 = "CURRENTLY UNSUPPORTED";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o7, o3);
                    block = 78; continue;
                case 22:
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i5)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightPercent = Float.intBitsToFloat(i3);
                    block = 78; continue;
                case 23:
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i5)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthPercent = Float.intBitsToFloat(i3);
                    block = 78; continue;
                case 24:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleAngle);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleAngle = Float.intBitsToFloat(i3);
                    block = 78; continue;
                case 25:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleRadius;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleRadius = i3;
                    block = 78; continue;
                case 26:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleConstraint;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).circleConstraint = i3;
                    block = 78; continue;
                case 27:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightMin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightMin = i3;
                    block = 78; continue;
                case 28:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthMin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthMin = i3;
                    block = 78; continue;
                case 29:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightMax;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightMax = i3;
                    block = 78; continue;
                case 30:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthMax;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthMax = i3;
                    block = 78; continue;
                case 31:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightDefault;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).heightDefault = i3;
                    block = 78; continue;
                case 32:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthDefault;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).widthDefault = i3;
                    block = 78; continue;
                case 33:
                    api.androidx.constraintlayout.widget.ConstraintSet.parseDimensionConstraints(self, arg1, i3, iA2);
                    block = 78; continue;
                case 34:
                    api.androidx.constraintlayout.widget.ConstraintSet.parseDimensionConstraints(self, arg1, i3, i1);
                    block = 78; continue;
                case 35:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalChainStyle;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalChainStyle = i3;
                    block = 78; continue;
                case 36:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalChainStyle;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalChainStyle = i3;
                    block = 78; continue;
                case 37:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalWeight);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalWeight = Float.intBitsToFloat(i3);
                    block = 78; continue;
                case 38:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalWeight);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalWeight = Float.intBitsToFloat(i3);
                    block = 78; continue;
                case 39:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalBias);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).verticalBias = Float.intBitsToFloat(i3);
                    block = 78; continue;
                case 40:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topToTop;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topToTop = i3;
                    block = 78; continue;
                case 41:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topToBottom;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topToBottom = i3;
                    block = 78; continue;
                case 42:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).topMargin = i3;
                    block = 78; continue;
                case 43:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startToStart;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startToStart = i3;
                    block = 78; continue;
                case 44:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startToEnd;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startToEnd = i3;
                    block = 78; continue;
                case 45:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).startMargin = i3;
                    block = 78; continue;
                case 46:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightToRight;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightToRight = i3;
                    block = 78; continue;
                case 47:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightToLeft;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightToLeft = i3;
                    block = 78; continue;
                case 48:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).rightMargin = i3;
                    block = 78; continue;
                case 49:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).orientation;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).orientation = i3;
                    block = 78; continue;
                case 50:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftToRight;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftToRight = i3;
                    block = 78; continue;
                case 51:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftToLeft;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftToLeft = i3;
                    block = 78; continue;
                case 52:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).leftMargin = i3;
                    block = 78; continue;
                case 53:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mWidth;
                    i3 = ((api.android.content.res.TypedArray) arg1).getLayoutDimension(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mWidth = i3;
                    block = 78; continue;
                case 54:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mHeight;
                    i3 = ((api.android.content.res.TypedArray) arg1).getLayoutDimension(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mHeight = i3;
                    block = 78; continue;
                case 55:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalBias);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).horizontalBias = Float.intBitsToFloat(i3);
                    block = 78; continue;
                case 56:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guidePercent);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guidePercent = Float.intBitsToFloat(i3);
                    block = 78; continue;
                case 57:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guideEnd;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guideEnd = i3;
                    block = 78; continue;
                case 58:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guideBegin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).guideBegin = i3;
                    block = 78; continue;
                case 59:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneTopMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneTopMargin = i3;
                    block = 78; continue;
                case 60:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneStartMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneStartMargin = i3;
                    block = 78; continue;
                case 61:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneRightMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneRightMargin = i3;
                    block = 78; continue;
                case 62:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneLeftMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneLeftMargin = i3;
                    block = 78; continue;
                case 63:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneEndMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneEndMargin = i3;
                    block = 78; continue;
                case 64:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneBottomMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).goneBottomMargin = i3;
                    block = 78; continue;
                case 65:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endToStart;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endToStart = i3;
                    block = 78; continue;
                case 66:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endToEnd;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endToEnd = i3;
                    block = 78; continue;
                case 67:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).endMargin = i3;
                    block = 78; continue;
                case 68:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).editorAbsoluteY;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).editorAbsoluteY = i3;
                    block = 78; continue;
                case 69:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).editorAbsoluteX;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).editorAbsoluteX = i3;
                    block = 78; continue;
                case 70:
                    o3 = ((api.android.content.res.TypedArray) arg1).getString(i3);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).dimensionRatio = o3;
                    block = 78; continue;
                case 71:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomToTop;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomToTop = i3;
                    block = 78; continue;
                case 72:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomToBottom;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomToBottom = i3;
                    block = 78; continue;
                case 73:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomMargin;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).bottomMargin = i3;
                    block = 78; continue;
                case 74:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToBaseline;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).baselineToBaseline = i3;
                    block = 78; continue;
                case 75:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mWrapBehavior;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).mWrapBehavior = i3;
                    block = 78; continue;
                case 76:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).constrainedHeight;
                    i3 = ((api.android.content.res.TypedArray) arg1).getBoolean(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).constrainedHeight = i3;
                    block = 78; continue;
                case 77:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).constrainedWidth;
                    i3 = ((api.android.content.res.TypedArray) arg1).getBoolean(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) self).constrainedWidth = i3;
                case 78:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 79:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }
}
