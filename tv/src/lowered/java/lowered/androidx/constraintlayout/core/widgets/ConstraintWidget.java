package lowered.androidx.constraintlayout.core.widgets;

/** ConstraintWidget.java (androidx.constraintlayout.core.widgets.ConstraintWidget) */
public final class ConstraintWidget {
    public static final int ANCHOR_BASELINE = 4;
    public static final int ANCHOR_BOTTOM = 3;
    public static final int ANCHOR_LEFT = 0;
    public static final int ANCHOR_RIGHT = 1;
    public static final int ANCHOR_TOP = 2;
    public static final boolean AUTOTAG_CENTER = false;
    public static final int BOTH = 2;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static float DEFAULT_BIAS;
    public static final int DIMENSION_HORIZONTAL = 0;
    public static final int DIMENSION_VERTICAL = 1;
    public static final int DIRECT = 2;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int INVISIBLE = 4;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_RATIO = 3;
    public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int SOLVER = 1;
    public static final int UNKNOWN = -1;
    public static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    public static final int WRAP = -2;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    public boolean OPTIMIZE_WRAP;
    public boolean OPTIMIZE_WRAP_ON_RESOLVED;
    /** Landroidx/constraintlayout/core/state/WidgetFrame; */
    public Object frame;
    public boolean hasBaseline;
    /** Landroidx/constraintlayout/core/widgets/analyzer/ChainRun; */
    public Object horizontalChainRun;
    public int horizontalGroup;
    /** Landroidx/constraintlayout/core/widgets/analyzer/HorizontalWidgetRun; */
    public Object horizontalRun;
    public boolean horizontalSolvingPass;
    public boolean inPlaceholder;
    /** [Z */
    public boolean[] isTerminalWidget;
    /** Ljava/util/ArrayList; */
    public Object mAnchors;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mBaseline;
    public int mBaselineDistance;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mBottom;
    public boolean mBottomHasCentered;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mCenter;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mCenterX;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mCenterY;
    public float mCircleConstraintAngle;
    /** Ljava/lang/Object; */
    public Object mCompanionWidget;
    public int mContainerItemSkip;
    public String mDebugName;
    public float mDimensionRatio;
    public int mDimensionRatioSide;
    public int mDistToBottom;
    public int mDistToLeft;
    public int mDistToRight;
    public int mDistToTop;
    public boolean mGroupsToSolver;
    public int mHeight;
    public int mHeightOverride;
    public float mHorizontalBiasPercent;
    public boolean mHorizontalChainFixedPosition;
    public int mHorizontalChainStyle;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mHorizontalNextWidget;
    public int mHorizontalResolution;
    public boolean mHorizontalWrapVisited;
    public boolean mInVirtualLayout;
    public boolean mIsHeightWrapContent;
    /** [Z */
    public boolean[] mIsInBarrier;
    public boolean mIsWidthWrapContent;
    public int mLastHorizontalMeasureSpec;
    public int mLastVerticalMeasureSpec;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mLeft;
    public boolean mLeftHasCentered;
    /** [Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object[] mListAnchors;
    /** [Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public Object[] mListDimensionBehaviors;
    /** [Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    /** [I */
    public int[] mMaxDimension;
    public boolean mMeasureRequested;
    public int mMinHeight;
    public int mMinWidth;
    /** [Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object[] mNextChainWidget;
    public int mOffsetX;
    public int mOffsetY;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mParent;
    public int mRelX;
    public int mRelY;
    public float mResolvedDimensionRatio;
    public int mResolvedDimensionRatioSide;
    public boolean mResolvedHasRatio;
    /** [I */
    public int[] mResolvedMatchConstraintDefault;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mRight;
    public boolean mRightHasCentered;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mTop;
    public boolean mTopHasCentered;
    public String mType;
    public float mVerticalBiasPercent;
    public boolean mVerticalChainFixedPosition;
    public int mVerticalChainStyle;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mVerticalNextWidget;
    public int mVerticalResolution;
    public boolean mVerticalWrapVisited;
    public int mVisibility;
    /** [F */
    public float[] mWeight;
    public int mWidth;
    public int mWidthOverride;
    public int mWrapBehaviorInParent;
    public int mX;
    public int mY;
    public boolean measured;
    public boolean resolvedHorizontal;
    public boolean resolvedVertical;
    /** [Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun; */
    public Object[] run;
    public String stringId;
    /** Landroidx/constraintlayout/core/widgets/analyzer/ChainRun; */
    public Object verticalChainRun;
    public int verticalGroup;
    /** Landroidx/constraintlayout/core/widgets/analyzer/VerticalWidgetRun; */
    public Object verticalRun;
    public boolean verticalSolvingPass;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).measured = i0;
        i1 = 2;
        o2 = new api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun[i1];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).run = o2;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalRun = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalRun = o2;
        i3 = 1;
        o4 = new boolean[i1];
        ((boolean[]) o4)[0] = true;
        ((boolean[]) o4)[1] = true;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isTerminalWidget = o4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedHasRatio = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMeasureRequested = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).OPTIMIZE_WRAP = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).OPTIMIZE_WRAP_ON_RESOLVED = i3;
        i3 = -1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidthOverride = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeightOverride = i3;
        o4 = api.androidx.constraintlayout.core.state.WidgetFrame.$allocate();
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o4).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).frame = o4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalSolvingPass = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalSolvingPass = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalResolution = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalResolution = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWrapBehaviorInParent = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight = i0;
        o4 = new int[i1];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedMatchConstraintDefault = o4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxWidth = i0;
        i4 = 0x3f800000;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentWidth = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxHeight = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentHeight = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio = Float.intBitsToFloat(i4);
        i4 = 0x7fffffff;
        o4 = new int[] {i4, i4};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension = o4;
        i4 = 0;
        o4 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCircleConstraintAngle = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mInVirtualLayout = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLastHorizontalMeasureSpec = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLastVerticalMeasureSpec = i0;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterX = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterY = o5;
        o12 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12).$init(self, o5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenter = o12;
        o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
        o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
        o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
        o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
        o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
        o5 = new api.androidx.constraintlayout.core.widgets.ConstraintAnchor[] {(api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors = o5;
        o5 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o5).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors = o5;
        o5 = new boolean[i1];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsInBarrier = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
        o5 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o5, (api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o5};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors = o5;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelX = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelY = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetX = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetY = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance = i0;
        i4 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.ConstraintWidget.DEFAULT_BIAS);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mContainerItemSkip = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDebugName = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mType = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mGroupsToSolver = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalChainStyle = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalChainStyle = i0;
        o0 = new float[i1];
        ((float[]) o0)[0] = Float.intBitsToFloat(-1082130432);
        ((float[]) o0)[1] = Float.intBitsToFloat(-1082130432);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWeight = o0;
        o0 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2, (api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListNextMatchConstraintsWidget = o0;
        o0 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2, (api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mNextChainWidget = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalNextWidget = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalNextWidget = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalGroup = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalGroup = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).addAnchors();
        return;
    }

    /** <init>(II)V */
    public static void initialize$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$init(i0, i0, arg1, arg2);
        return;
    }

    /** <init>(IIII)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).measured = i1;
        i2 = 2;
        o3 = new api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun[i2];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).run = o3;
        i3 = 0;
        o3 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun = o3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun = o3;
        i4 = 1;
        o5 = new boolean[i2];
        ((boolean[]) o5)[0] = true;
        ((boolean[]) o5)[1] = true;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).isTerminalWidget = o5;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mResolvedHasRatio = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMeasureRequested = i4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).OPTIMIZE_WRAP = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).OPTIMIZE_WRAP_ON_RESOLVED = i4;
        i4 = -1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mWidthOverride = i4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mHeightOverride = i4;
        o5 = api.androidx.constraintlayout.core.state.WidgetFrame.$allocate();
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o5).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).frame = o5;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).resolvedHorizontal = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).resolvedVertical = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalSolvingPass = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalSolvingPass = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mHorizontalResolution = i4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mVerticalResolution = i4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mWrapBehaviorInParent = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultWidth = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultHeight = i1;
        o5 = new int[i2];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mResolvedMatchConstraintDefault = o5;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintMinWidth = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintMaxWidth = i1;
        i5 = 0x3f800000;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintPercentWidth = Float.intBitsToFloat(i5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintMinHeight = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintMaxHeight = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintPercentHeight = Float.intBitsToFloat(i5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mResolvedDimensionRatioSide = i4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mResolvedDimensionRatio = Float.intBitsToFloat(i5);
        i5 = 0x7fffffff;
        o5 = new int[] {i5, i5};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMaxDimension = o5;
        i5 = 0;
        o5 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mCircleConstraintAngle = Float.intBitsToFloat(i5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mInVirtualLayout = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLastHorizontalMeasureSpec = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLastVerticalMeasureSpec = i1;
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).$init(self, o7);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLeft = o6;
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).$init(self, o7);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mTop = o6;
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).$init(self, o7);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight = o6;
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).$init(self, o7);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom = o6;
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).$init(self, o7);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBaseline = o6;
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).$init(self, o7);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mCenterX = o6;
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).$init(self, o7);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mCenterY = o6;
        o13 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mCenter = o13;
        o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLeft;
        o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
        o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mTop;
        o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
        o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBaseline;
        o6 = new api.androidx.constraintlayout.core.widgets.ConstraintAnchor[] {(api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors = o6;
        o6 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o6).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mAnchors = o6;
        o6 = new boolean[i2];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mIsInBarrier = o6;
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
        o6 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o6, (api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o6};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListDimensionBehaviors = o6;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent = o3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mDimensionRatio = Float.intBitsToFloat(i5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mDimensionRatioSide = i4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRelX = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRelY = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mOffsetX = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mOffsetY = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBaselineDistance = i1;
        i5 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.ConstraintWidget.DEFAULT_BIAS);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mHorizontalBiasPercent = Float.intBitsToFloat(i5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mVerticalBiasPercent = Float.intBitsToFloat(i5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mContainerItemSkip = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mVisibility = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mDebugName = o3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mType = o3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mGroupsToSolver = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mHorizontalChainStyle = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mVerticalChainStyle = i1;
        o1 = new float[i2];
        ((float[]) o1)[0] = Float.intBitsToFloat(-1082130432);
        ((float[]) o1)[1] = Float.intBitsToFloat(-1082130432);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mWeight = o1;
        o1 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3, (api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListNextMatchConstraintsWidget = o1;
        o1 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3, (api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mNextChainWidget = o1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mHorizontalNextWidget = o3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mVerticalNextWidget = o3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalGroup = i4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalGroup = i4;
        i1 = arg1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mX = i1;
        i1 = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mY = i1;
        i1 = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mWidth = i1;
        i1 = arg4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mHeight = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).addAnchors();
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).measured = i0;
        i1 = 2;
        o2 = new api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun[i1];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).run = o2;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalRun = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalRun = o2;
        i3 = 1;
        o4 = new boolean[i1];
        ((boolean[]) o4)[0] = true;
        ((boolean[]) o4)[1] = true;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isTerminalWidget = o4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedHasRatio = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMeasureRequested = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).OPTIMIZE_WRAP = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).OPTIMIZE_WRAP_ON_RESOLVED = i3;
        i3 = -1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidthOverride = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeightOverride = i3;
        o4 = api.androidx.constraintlayout.core.state.WidgetFrame.$allocate();
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o4).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).frame = o4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalSolvingPass = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalSolvingPass = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalResolution = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalResolution = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWrapBehaviorInParent = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight = i0;
        o4 = new int[i1];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedMatchConstraintDefault = o4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxWidth = i0;
        i4 = 0x3f800000;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentWidth = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxHeight = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentHeight = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio = Float.intBitsToFloat(i4);
        i4 = 0x7fffffff;
        o4 = new int[] {i4, i4};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension = o4;
        i4 = 0;
        o4 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCircleConstraintAngle = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mInVirtualLayout = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLastHorizontalMeasureSpec = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLastVerticalMeasureSpec = i0;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterX = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).$init(self, o6);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterY = o5;
        o12 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor.$allocate();
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12).$init(self, o5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenter = o12;
        o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
        o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
        o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
        o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
        o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
        o5 = new api.androidx.constraintlayout.core.widgets.ConstraintAnchor[] {(api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11, (api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors = o5;
        o5 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o5).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors = o5;
        o5 = new boolean[i1];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsInBarrier = o5;
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
        o5 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o5, (api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) o5};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors = o5;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelX = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelY = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetX = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetY = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance = i0;
        i4 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.ConstraintWidget.DEFAULT_BIAS);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent = Float.intBitsToFloat(i4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mContainerItemSkip = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDebugName = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mType = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mGroupsToSolver = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalChainStyle = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalChainStyle = i0;
        o0 = new float[i1];
        ((float[]) o0)[0] = Float.intBitsToFloat(-1082130432);
        ((float[]) o0)[1] = Float.intBitsToFloat(-1082130432);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWeight = o0;
        o0 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2, (api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListNextMatchConstraintsWidget = o0;
        o0 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[] {(api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2, (api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2};
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mNextChainWidget = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalNextWidget = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalNextWidget = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalGroup = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalGroup = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).addAnchors();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setDebugName(arg1);
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$init(arg2, arg3);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setDebugName(arg1);
        return;
    }

    /** <init>(Ljava/lang/String;IIII)V */
    public static void initialize$6(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$init(arg2, arg3, arg4, arg5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setDebugName(arg1);
        return;
    }

    /** addAnchors()V */
    public static void addAnchors(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterX;
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterY;
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenter;
        ((api.java.util.ArrayList) o0).add(o1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** applyConstraints(Landroidx/constraintlayout/core/LinearSystem;ZZZZLandroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;ZLandroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;IIIIFZZZZZIIIIFZ)V */
    public static void applyConstraints(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7, Object arg8, int arg9, Object arg10, Object arg11, int arg12, int arg13, int arg14, int arg15, float arg16, int arg17, int arg18, int arg19, int arg20, int arg21, int arg22, int arg23, int arg24, int arg25, float arg26, int arg27) throws Throwable {
        int bits16 = Float.floatToRawIntBits(arg16);
        int bits26 = Float.floatToRawIntBits(arg26);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o28 = null, o29 = null, oA17 = null, oA18 = null, oA19 = null, oA22 = null, oA23 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, iA8 = 0;
        long l11 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o10 = arg1;
                    o11 = arg6;
                    o12 = arg7;
                    o13 = arg10;
                    o14 = arg11;
                    i15 = arg14;
                    i1 = arg15;
                    i2 = arg23;
                    i3 = arg24;
                    i4 = arg25;
                    o9 = ((api.androidx.constraintlayout.core.LinearSystem) o10).createObjectVariable(o13);
                    o8 = ((api.androidx.constraintlayout.core.LinearSystem) o10).createObjectVariable(o14);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getTarget();
                    o7 = ((api.androidx.constraintlayout.core.LinearSystem) o10).createObjectVariable(o5);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getTarget();
                    o6 = ((api.androidx.constraintlayout.core.LinearSystem) o10).createObjectVariable(o5);
                    o5 = api.androidx.constraintlayout.core.LinearSystem.getMetrics();
                    if (o5 == null) { block = 2; continue; }
                case 1:
                    o5 = api.androidx.constraintlayout.core.LinearSystem.getMetrics();
                    l11 = ((api.androidx.constraintlayout.core.Metrics) o5).nonresolvedWidgets;
                    l16 = 1L;
                    l11 = l11 + l16;
                    ((api.androidx.constraintlayout.core.Metrics) o5).nonresolvedWidgets = l11;
                case 2:
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).isConnected();
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).isConnected();
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mCenter;
                    i16 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).isConnected();
                    if (i12 == 0) { block = 4; continue; }
                case 3:
                    i5 = i11 + 1;
                    block = 5; continue;
                case 4:
                    i5 = i11;
                case 5:
                    if (i16 == 0) { block = 7; continue; }
                case 6:
                    i5 = i5 + 1;
                case 7:
                    if (arg17 == 0) { block = 9; continue; }
                case 8:
                    i18 = 3;
                    block = 10; continue;
                case 9:
                    i18 = arg22;
                case 10:
                    o17 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;
                    i19 = ((api.java.lang.Enum) arg8).ordinal();
                    i2 = ((int[]) o17)[i19];
                    i14 = 1;
                    if (i2 == i14) { block = 14; continue; }
                case 11:
                    i14 = 2;
                    if (i2 == i14) { block = 14; continue; }
                case 12:
                    i14 = 3;
                    if (i2 == i14) { block = 14; continue; }
                case 13:
                    i14 = 4;
                    if (i2 == i14) { block = 16; continue; }
                case 14:
                    i2 = i18;
                case 15:
                    i18 = 0;
                    o18 = null;
                    block = 18; continue;
                case 16:
                    i2 = i18;
                    if (i2 == i14) { block = 15; continue; }
                case 17:
                    i18 = 1;
                case 18:
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mWidthOverride;
                    i13 = -1;
                    if (i14 == i13) { block = 21; continue; }
                case 19:
                    if (arg2 == 0) { block = 21; continue; }
                case 20:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mWidthOverride = i13;
                    o21 = o6;
                    i18 = 0;
                    o18 = null;
                    block = 22; continue;
                case 21:
                    i14 = arg13;
                    o21 = o6;
                case 22:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mHeightOverride;
                    if (i6 == i13) { block = 25; continue; }
                case 23:
                    if (arg2 != 0) { block = 25; continue; }
                case 24:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mHeightOverride = i13;
                    i14 = i6;
                    i18 = 0;
                    o18 = null;
                case 25:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mVisibility;
                    i13 = 8;
                    if (i6 != i13) { block = 27; continue; }
                case 26:
                    i14 = 0;
                    o14 = null;
                    i18 = 0;
                    o18 = null;
                case 27:
                    if (arg27 == 0) { block = 35; continue; }
                case 28:
                    if (i11 != 0) { block = 32; continue; }
                case 29:
                    if (i12 != 0) { block = 32; continue; }
                case 30:
                    if (i16 != 0) { block = 32; continue; }
                case 31:
                    i6 = arg12;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o9, i6);
                    block = 35; continue;
                case 32:
                    if (i11 == 0) { block = 35; continue; }
                case 33:
                    if (i12 != 0) { block = 35; continue; }
                case 34:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getMargin();
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o9, o7, i6, i13);
                case 35:
                    if (i18 != 0) { block = 43; continue; }
                case 36:
                    if (arg9 == 0) { block = 41; continue; }
                case 37:
                    i6 = 3;
                    i13 = 0;
                    o13 = null;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o8, o9, i13, i6);
                    i6 = 8;
                    if (i15 <= 0) { block = 39; continue; }
                case 38:
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o8, o9, i15, i6);
                case 39:
                    i14 = 0x7fffffff;
                    if (i1 >= i14) { block = 42; continue; }
                case 40:
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addLowerThan(o8, o9, i1, i6);
                    block = 42; continue;
                case 41:
                    i6 = i13;
                    i13 = 0;
                    o13 = null;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o8, o9, i14, i6);
                case 42:
                    i1 = i4;
                    arg9 = i5;
                    o13 = o7;
                    o15 = o8;
                    i23 = i18;
                    o14 = o21;
                    i18 = arg5;
                    i21 = i3;
                    block = 85; continue;
                case 43:
                    i1 = 2;
                    i13 = 0;
                    o13 = null;
                    if (i5 == i1) { block = 50; continue; }
                case 44:
                    if (arg17 != 0) { block = 50; continue; }
                case 45:
                    i1 = 1;
                    if (i2 == i1) { block = 47; continue; }
                case 46:
                    if (i2 != 0) { block = 50; continue; }
                case 47:
                    i1 = api.java.lang.Math.max(i3, i14);
                    if (i4 <= 0) { block = 49; continue; }
                case 48:
                    i1 = api.java.lang.Math.min(i4, i1);
                case 49:
                    i6 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o8, o9, i1, i6);
                    i18 = arg5;
                    i1 = i4;
                    arg9 = i5;
                    o15 = o8;
                    i23 = i13;
                    o14 = o21;
                    i21 = i3;
                    o13 = o7;
                    block = 85; continue;
                case 50:
                    i1 = -2;
                    if (i3 != i1) { block = 52; continue; }
                case 51:
                    i6 = i14;
                    block = 53; continue;
                case 52:
                    i6 = i3;
                case 53:
                    if (i4 != i1) { block = 55; continue; }
                case 54:
                    i1 = i14;
                    block = 56; continue;
                case 55:
                    i1 = i4;
                case 56:
                    if (i14 <= 0) { block = 59; continue; }
                case 57:
                    i3 = 1;
                    if (i2 == i3) { block = 59; continue; }
                case 58:
                    i14 = i13;
                case 59:
                    i3 = 8;
                    if (i6 <= 0) { block = 61; continue; }
                case 60:
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o8, o9, i6, i3);
                    i14 = api.java.lang.Math.max(i14, i6);
                case 61:
                    i4 = 1;
                    if (i1 <= 0) { block = 67; continue; }
                case 62:
                    if (arg3 == 0) { block = 65; continue; }
                case 63:
                    if (i2 != i4) { block = 65; continue; }
                case 64:
                    block = 66; continue;
                case 65:
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addLowerThan(o8, o9, i1, i3);
                case 66:
                    i14 = api.java.lang.Math.min(i14, i1);
                case 67:
                    if (i2 != i4) { block = 74; continue; }
                case 68:
                    if (arg3 == 0) { block = 70; continue; }
                case 69:
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o8, o9, i14, i3);
                    i4 = 5;
                    block = 73; continue;
                case 70:
                    if (arg19 == 0) { block = 72; continue; }
                case 71:
                    i4 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o8, o9, i14, i4);
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addLowerThan(o8, o9, i14, i3);
                    block = 73; continue;
                case 72:
                    i4 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o8, o9, i14, i4);
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addLowerThan(o8, o9, i14, i3);
                case 73:
                    arg9 = i5;
                    o13 = o7;
                    o15 = o8;
                    i23 = i18;
                    o14 = o21;
                    i18 = arg5;
                    i21 = i6;
                    block = 85; continue;
                case 74:
                    i4 = 5;
                    i14 = 2;
                    if (i2 != i14) { block = 84; continue; }
                case 75:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getType();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    if (o3 == o4) { block = 80; continue; }
                case 76:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getType();
                    o13 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    if (o3 != o13) { block = 78; continue; }
                case 77:
                    block = 80; continue;
                case 78:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getAnchor(o4);
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) o10).createObjectVariable(o3);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o13 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o13);
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) o10).createObjectVariable(o4);
                case 79:
                    o23 = o3;
                    o13 = o4;
                    block = 81; continue;
                case 80:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getAnchor(o4);
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) o10).createObjectVariable(o3);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o13 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o13);
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) o10).createObjectVariable(o4);
                    block = 79; continue;
                case 81:
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createRow();
                    i24 = 5;
                    o4 = o8;
                    i14 = i5;
                    o5 = o9;
                    arg9 = i14;
                    o14 = o21;
                    i21 = i6;
                    o6 = o13;
                    o13 = o7;
                    o7 = o23;
                    o15 = o8;
                    i8 = bits26;
                    o3 = ((api.androidx.constraintlayout.core.ArrayRow) o3).createRowDimensionRatio(o4, o5, o6, o7, Float.intBitsToFloat(i8));
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addConstraint(o3);
                    if (arg3 == 0) { block = 83; continue; }
                case 82:
                    i18 = 0;
                    o18 = null;
                case 83:
                    i23 = i18;
                    i18 = arg5;
                    block = 85; continue;
                case 84:
                    arg9 = i5;
                    o13 = o7;
                    o15 = o8;
                    o14 = o21;
                    i21 = i6;
                    i23 = i18;
                    i18 = 1;
                case 85:
                    if (arg27 == 0) { block = 272; continue; }
                case 86:
                    if (arg19 == 0) { block = 88; continue; }
                case 87:
                    o1 = arg6;
                    o4 = arg7;
                    i5 = arg9;
                    o2 = o15;
                    i3 = 0;
                    o3 = null;
                    i6 = 2;
                    o15 = o9;
                    block = 273; continue;
                case 88:
                    if (i11 != 0) { block = 92; continue; }
                case 89:
                    if (i12 != 0) { block = 92; continue; }
                case 90:
                    if (i16 != 0) { block = 92; continue; }
                case 91:
                    o2 = o15;
                    i1 = 5;
                    i3 = 0;
                    o3 = null;
                    block = 256; continue;
                case 92:
                    if (i11 == 0) { block = 99; continue; }
                case 93:
                    if (i12 != 0) { block = 99; continue; }
                case 94:
                    o7 = arg10;
                    i8 = 0;
                    o8 = null;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mOwner;
                    if (arg3 == 0) { block = 97; continue; }
                case 95:
                    i1 = (o1 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 == 0) { block = 97; continue; }
                case 96:
                    i13 = 8;
                    block = 98; continue;
                case 97:
                    i13 = 5;
                case 98:
                    i22 = arg3;
                    i3 = i8;
                    i6 = i13;
                    o2 = o15;
                    block = 257; continue;
                case 99:
                    o7 = arg10;
                    i8 = 0;
                    o8 = null;
                    if (i11 != 0) { block = 110; continue; }
                case 100:
                    if (i12 == 0) { block = 110; continue; }
                case 101:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getMargin();
                    i1 = -i1;
                    i2 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o15, o14, i1, i2);
                    if (arg3 == 0) { block = 108; continue; }
                case 102:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).OPTIMIZE_WRAP;
                    if (i1 == 0) { block = 109; continue; }
                case 103:
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) o9).isFinalValue;
                    if (i1 == 0) { block = 109; continue; }
                case 104:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    if (o1 == null) { block = 109; continue; }
                case 105:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    if (arg2 == 0) { block = 107; continue; }
                case 106:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).addHorizontalWrapMinVariable(o7);
                    block = 108; continue;
                case 107:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).addVerticalWrapMinVariable(o7);
                case 108:
                    i3 = i8;
                    o2 = o15;
                    i1 = 5;
                    block = 256; continue;
                case 109:
                    o6 = arg6;
                    i1 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o9, o6, i8, i1);
                    i3 = i8;
                    o2 = o15;
                    block = 256; continue;
                case 110:
                    o6 = arg6;
                    if (i11 == 0) { block = 108; continue; }
                case 111:
                    if (i12 == 0) { block = 108; continue; }
                case 112:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mOwner;
                    o12 = arg11;
                    i3 = 2;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12).mTarget;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mOwner;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    i16 = 6;
                    if (i23 == 0) { block = 169; continue; }
                case 113:
                    if (i2 != 0) { block = 127; continue; }
                case 114:
                    if (i1 != 0) { block = 120; continue; }
                case 115:
                    if (i21 != 0) { block = 120; continue; }
                case 116:
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) o13).isFinalValue;
                    if (i1 == 0) { block = 119; continue; }
                case 117:
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) o14).isFinalValue;
                    if (i1 == 0) { block = 119; continue; }
                case 118:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getMargin();
                    i2 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o9, o13, i1, i2);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getMargin();
                    i1 = -i1;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o15, o14, i1, i2);
                    return;
                case 119:
                    i19 = i8;
                    i24 = i19;
                    i1 = 8;
                    i3 = 8;
                    i22 = 1;
                    block = 121; continue;
                case 120:
                    i22 = i8;
                    i1 = 5;
                    i3 = 5;
                    i19 = 1;
                    i24 = 1;
                case 121:
                    i8 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i8 != 0) { block = 126; continue; }
                case 122:
                    i8 = (o5 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i8 == 0) { block = 124; continue; }
                case 123:
                    block = 126; continue;
                case 124:
                    o8 = arg7;
                    i25 = i22;
                    i22 = i19;
                    i19 = i3;
                case 125:
                    i3 = i1;
                    i1 = i16;
                    block = 179; continue;
                case 126:
                    o8 = arg7;
                    i3 = i1;
                    i1 = i16;
                    i25 = i22;
                    i22 = i19;
                    i19 = 4;
                    block = 179; continue;
                case 127:
                    if (i2 != i3) { block = 136; continue; }
                case 128:
                    i1 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 != 0) { block = 134; continue; }
                case 129:
                    i1 = (o5 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 == 0) { block = 131; continue; }
                case 130:
                    block = 134; continue;
                case 131:
                    o8 = arg7;
                    i1 = i16;
                    i3 = 5;
                    i19 = 5;
                case 132:
                    i22 = 1;
                    i24 = 1;
                case 133:
                    i25 = 0;
                    o25 = null;
                    block = 179; continue;
                case 134:
                    o8 = arg7;
                    i1 = i16;
                    i3 = 5;
                case 135:
                    i19 = 4;
                    block = 132; continue;
                case 136:
                    i8 = 1;
                    if (i2 != i8) { block = 138; continue; }
                case 137:
                    o8 = arg7;
                    i1 = i16;
                    i3 = 8;
                    block = 135; continue;
                case 138:
                    i8 = 3;
                    if (i2 != i8) { block = 168; continue; }
                case 139:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mResolvedDimensionRatioSide;
                    i3 = -1;
                    if (i8 != i3) { block = 148; continue; }
                case 140:
                    if (arg20 == 0) { block = 147; continue; }
                case 141:
                    o8 = arg7;
                    if (arg3 == 0) { block = 146; continue; }
                case 142:
                    i1 = 5;
                case 143:
                    i3 = 8;
                case 144:
                    i19 = 5;
                case 145:
                    i22 = 1;
                    i24 = 1;
                    i25 = 1;
                    block = 179; continue;
                case 146:
                    i1 = 4;
                    block = 143; continue;
                case 147:
                    o8 = arg7;
                    i1 = 8;
                    block = 143; continue;
                case 148:
                    if (arg17 == 0) { block = 155; continue; }
                case 149:
                    i3 = arg23;
                    i8 = 2;
                    if (i3 == i8) { block = 153; continue; }
                case 150:
                    i1 = 1;
                    if (i3 != i1) { block = 152; continue; }
                case 151:
                    block = 153; continue;
                case 152:
                    i1 = 8;
                    i3 = 5;
                    block = 154; continue;
                case 153:
                    i1 = 5;
                    i3 = 4;
                case 154:
                    o8 = arg7;
                    i19 = i3;
                    i22 = 1;
                    i24 = 1;
                    i25 = 1;
                    block = 125; continue;
                case 155:
                    if (i1 <= 0) { block = 157; continue; }
                case 156:
                    o8 = arg7;
                    i1 = i16;
                    i3 = 5;
                    block = 144; continue;
                case 157:
                    if (i1 != 0) { block = 167; continue; }
                case 158:
                    if (i21 != 0) { block = 167; continue; }
                case 159:
                    if (arg20 != 0) { block = 161; continue; }
                case 160:
                    o8 = arg7;
                    i1 = i16;
                    i3 = 5;
                    i19 = 8;
                    block = 145; continue;
                case 161:
                    if (o11 == o4) { block = 164; continue; }
                case 162:
                    if (o5 == o4) { block = 164; continue; }
                case 163:
                    i1 = 4;
                    block = 165; continue;
                case 164:
                    i1 = 5;
                case 165:
                    o8 = arg7;
                    i3 = i1;
                    i1 = i16;
                case 166:
                    i19 = 4;
                    block = 145; continue;
                case 167:
                    o8 = arg7;
                    i1 = i16;
                    i3 = 5;
                    block = 166; continue;
                case 168:
                    o8 = arg7;
                    i1 = i16;
                    i3 = 5;
                    i19 = 4;
                    i22 = 0;
                    o22 = null;
                    i24 = 0;
                    o24 = null;
                    block = 133; continue;
                case 169:
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) o13).isFinalValue;
                    if (i1 == 0) { block = 134; continue; }
                case 170:
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) o14).isFinalValue;
                    if (i1 == 0) { block = 134; continue; }
                case 171:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getMargin();
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getMargin();
                    i3 = 8;
                    oA17 = arg1;
                    oA18 = o9;
                    oA19 = o13;
                    arg20 = i1;
                    arg21 = bits16;
                    oA22 = o14;
                    oA23 = o15;
                    arg24 = i2;
                    arg25 = i3;
                    ((api.androidx.constraintlayout.core.LinearSystem) oA17).addCentering(oA18, oA19, arg20, Float.intBitsToFloat(arg21), oA22, oA23, arg24, arg25);
                    if (arg3 == 0) { block = 178; continue; }
                case 172:
                    if (i18 == 0) { block = 178; continue; }
                case 173:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12).mTarget;
                    if (o1 == null) { block = 175; continue; }
                case 174:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getMargin();
                    o8 = arg7;
                    block = 176; continue;
                case 175:
                    o8 = arg7;
                    i13 = 0;
                    o13 = null;
                case 176:
                    if (o14 == o8) { block = 178; continue; }
                case 177:
                    i1 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o8, o15, i13, i1);
                case 178:
                    return;
                case 179:
                    if (i24 == 0) { block = 183; continue; }
                case 180:
                    if (o13 != o14) { block = 183; continue; }
                case 181:
                    if (o11 == o4) { block = 183; continue; }
                case 182:
                    i24 = 0;
                    o24 = null;
                    i26 = 0;
                    o26 = null;
                    block = 184; continue;
                case 183:
                    i26 = 1;
                case 184:
                    if (i22 == 0) { block = 193; continue; }
                case 185:
                    if (i23 != 0) { block = 191; continue; }
                case 186:
                    if (arg18 != 0) { block = 191; continue; }
                case 187:
                    if (arg20 != 0) { block = 191; continue; }
                case 188:
                    if (o13 != o6) { block = 191; continue; }
                case 189:
                    if (o14 != o8) { block = 191; continue; }
                case 190:
                    i22 = 0;
                    o22 = null;
                    i26 = 8;
                    i27 = 8;
                    i28 = 0;
                    o28 = null;
                    block = 192; continue;
                case 191:
                    i22 = arg3;
                    i27 = i1;
                    i28 = i26;
                    i26 = i3;
                case 192:
                    i29 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getMargin();
                    i30 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getMargin();
                    o1 = arg1;
                    i3 = i2;
                    o2 = o9;
                    i12 = i3;
                    o3 = o13;
                    iA8 = i12;
                    o12 = o4;
                    i4 = i29;
                    o29 = o12;
                    o12 = o5;
                    i5 = bits16;
                    o6 = o14;
                    o7 = o15;
                    i8 = i30;
                    o20 = o15;
                    o15 = o9;
                    i9 = i27;
                    ((api.androidx.constraintlayout.core.LinearSystem) o1).addCentering(o2, o3, i4, Float.intBitsToFloat(i5), o6, o7, i8, i9);
                    i3 = i26;
                    i26 = i28;
                    block = 194; continue;
                case 193:
                    iA8 = i2;
                    o29 = o4;
                    o12 = o5;
                    o20 = o15;
                    o15 = o9;
                    i22 = arg3;
                case 194:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mVisibility;
                    i2 = 8;
                    if (i1 != i2) { block = 197; continue; }
                case 195:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).hasDependents();
                    if (i1 != 0) { block = 197; continue; }
                case 196:
                    return;
                case 197:
                    if (i24 == 0) { block = 205; continue; }
                case 198:
                    if (i22 == 0) { block = 204; continue; }
                case 199:
                    if (o13 == o14) { block = 204; continue; }
                case 200:
                    if (i23 != 0) { block = 204; continue; }
                case 201:
                    i1 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 != 0) { block = 203; continue; }
                case 202:
                    i1 = (o12 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 == 0) { block = 204; continue; }
                case 203:
                    i3 = i16;
                case 204:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getMargin();
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o15, o13, i1, i3);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getMargin();
                    i1 = -i1;
                    o2 = o20;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addLowerThan(o2, o14, i1, i3);
                    block = 206; continue;
                case 205:
                    o2 = o20;
                case 206:
                    if (i22 == 0) { block = 212; continue; }
                case 207:
                    if (arg21 == 0) { block = 212; continue; }
                case 208:
                    i1 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 != 0) { block = 212; continue; }
                case 209:
                    i1 = (o12 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 != 0) { block = 212; continue; }
                case 210:
                    o1 = o29;
                    if (o12 == o1) { block = 213; continue; }
                case 211:
                    i3 = i16;
                    i4 = i3;
                    i26 = 1;
                    block = 214; continue;
                case 212:
                    o1 = o29;
                case 213:
                    i4 = i19;
                case 214:
                    if (i26 == 0) { block = 240; continue; }
                case 215:
                    if (i25 == 0) { block = 232; continue; }
                case 216:
                    if (arg20 == 0) { block = 218; continue; }
                case 217:
                    if (arg4 == 0) { block = 232; continue; }
                case 218:
                    if (o11 == o1) { block = 222; continue; }
                case 219:
                    if (o12 != o1) { block = 221; continue; }
                case 220:
                    block = 222; continue;
                case 221:
                    i6 = i4;
                    block = 223; continue;
                case 222:
                    i6 = i16;
                case 223:
                    i5 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i5 != 0) { block = 225; continue; }
                case 224:
                    i5 = (o12 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i5 == 0) { block = 226; continue; }
                case 225:
                    i6 = 5;
                case 226:
                    i5 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i5 != 0) { block = 228; continue; }
                case 227:
                    i5 = (o12 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i5 == 0) { block = 229; continue; }
                case 228:
                    i6 = 5;
                case 229:
                    if (arg20 == 0) { block = 231; continue; }
                case 230:
                    i6 = 5;
                case 231:
                    i4 = api.java.lang.Math.max(i6, i4);
                case 232:
                    if (i22 == 0) { block = 239; continue; }
                case 233:
                    i3 = api.java.lang.Math.min(i3, i4);
                    if (arg17 == 0) { block = 238; continue; }
                case 234:
                    if (arg20 != 0) { block = 238; continue; }
                case 235:
                    if (o11 == o1) { block = 237; continue; }
                case 236:
                    if (o12 != o1) { block = 238; continue; }
                case 237:
                    i4 = 4;
                    block = 239; continue;
                case 238:
                    i4 = i3;
                case 239:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getMargin();
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o15, o13, i1, i4);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getMargin();
                    i1 = -i1;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addEquality(o2, o14, i1, i4);
                case 240:
                    if (i22 == 0) { block = 246; continue; }
                case 241:
                    o1 = arg6;
                    if (o1 != o13) { block = 243; continue; }
                case 242:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg10).getMargin();
                    block = 244; continue;
                case 243:
                    i3 = 0;
                    o3 = null;
                case 244:
                    if (o13 == o1) { block = 246; continue; }
                case 245:
                    i4 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o15, o1, i3, i4);
                case 246:
                    if (i22 == 0) { block = 254; continue; }
                case 247:
                    if (i23 == 0) { block = 254; continue; }
                case 248:
                    if (arg14 != 0) { block = 254; continue; }
                case 249:
                    if (i21 != 0) { block = 254; continue; }
                case 250:
                    if (i23 == 0) { block = 253; continue; }
                case 251:
                    i3 = iA8;
                    i1 = 3;
                    if (i3 != i1) { block = 253; continue; }
                case 252:
                    i1 = 8;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o2, o15, i3, i1);
                    i1 = 5;
                    block = 255; continue;
                case 253:
                    i3 = 0;
                    o3 = null;
                    i1 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o2, o15, i3, i1);
                    block = 255; continue;
                case 254:
                    i1 = 5;
                    i3 = 0;
                    o3 = null;
                case 255:
                    i6 = i1;
                    block = 257; continue;
                case 256:
                    i22 = arg3;
                    block = 255; continue;
                case 257:
                    if (i22 == 0) { block = 271; continue; }
                case 258:
                    if (i18 == 0) { block = 271; continue; }
                case 259:
                    o1 = arg11;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o4 == null) { block = 261; continue; }
                case 260:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg11).getMargin();
                    o4 = arg7;
                    block = 262; continue;
                case 261:
                    o4 = arg7;
                    i13 = i3;
                case 262:
                    if (o14 == o4) { block = 271; continue; }
                case 263:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).OPTIMIZE_WRAP;
                    if (i3 == 0) { block = 270; continue; }
                case 264:
                    i3 = ((api.androidx.constraintlayout.core.SolverVariable) o2).isFinalValue;
                    if (i3 == 0) { block = 270; continue; }
                case 265:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    if (o3 == null) { block = 270; continue; }
                case 266:
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    if (arg2 == 0) { block = 268; continue; }
                case 267:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o3).addHorizontalWrapMaxVariable(o1);
                    block = 269; continue;
                case 268:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o3).addVerticalWrapMaxVariable(o1);
                case 269:
                    return;
                case 270:
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o4, o2, i13, i6);
                case 271:
                    return;
                case 272:
                    o1 = arg6;
                    o4 = arg7;
                    o2 = o15;
                    i3 = 0;
                    o3 = null;
                    o15 = o9;
                    i5 = arg9;
                    i6 = 2;
                case 273:
                    if (i5 >= i6) { block = 290; continue; }
                case 274:
                    if (arg3 == 0) { block = 290; continue; }
                case 275:
                    if (i18 == 0) { block = 290; continue; }
                case 276:
                    i5 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o15, o1, i3, i5);
                    if (arg2 != 0) { block = 280; continue; }
                case 277:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBaseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 != null) { block = 279; continue; }
                case 278:
                    block = 280; continue;
                case 279:
                    i13 = i3;
                    block = 281; continue;
                case 280:
                    i13 = 1;
                case 281:
                    if (arg2 != 0) { block = 287; continue; }
                case 282:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBaseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 == null) { block = 287; continue; }
                case 283:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mOwner;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mDimensionRatio);
                    i6 = 0;
                    o6 = null;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    if (i5 == 0) { block = 290; continue; }
                case 284:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    o5 = ((Object[]) o1)[i3];
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o5 != o6) { block = 290; continue; }
                case 285:
                    i5 = 1;
                    o1 = ((Object[]) o1)[i5];
                    if (o1 != o6) { block = 290; continue; }
                case 286:
                    i1 = 8;
                    block = 289; continue;
                case 287:
                    if (i13 == 0) { block = 290; continue; }
                case 288:
                    block = 286; continue;
                case 289:
                    ((api.androidx.constraintlayout.core.LinearSystem) o10).addGreaterThan(o4, o2, i3, i1);
                case 290:
                    return;
            }
        }
    }

    /** isChainHead(I)Z */
    public static int isChainHead(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 * 2;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors;
                    o1 = ((Object[]) o0)[arg1];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o2 == null) { block = 5; continue; }
                case 1:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 == o1) { block = 5; continue; }
                case 2:
                    i1 = 1;
                    arg1 = arg1 + i1;
                    oA1 = ((Object[]) o0)[arg1];
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o0 != oA1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** serializeAnchor(Ljava/lang/StringBuilder;Ljava/lang/String;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)V */
    public static void serializeAnchor(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).mTarget;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " : [ \'";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).mTarget;
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = "\',";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).mMargin;
                    ((api.java.lang.StringBuilder) arg1).append(iA2);
                    arg2 = ",";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).mGoneMargin;
                    ((api.java.lang.StringBuilder) arg1).append(iA3);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " ] ,\n";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** serializeAttribute(Ljava/lang/StringBuilder;Ljava/lang/String;FF)V */
    public static void serializeAttribute(Object self, Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    if (bits3 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " :   ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(Float.intBitsToFloat(bits4));
                    arg2 = ",\n";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** serializeCircle(Ljava/lang/StringBuilder;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;F)V */
    public static void serializeCircle(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).mTarget;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "circle : [ \'";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).mTarget;
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    o0 = "\',";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    iA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).mMargin;
                    ((api.java.lang.StringBuilder) arg1).append(iA2);
                    arg2 = ",";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(Float.intBitsToFloat(bits3));
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " ] ,\n";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** serializeDimensionRatio(Ljava/lang/StringBuilder;Ljava/lang/String;FI)V */
    public static void serializeDimensionRatio(Object self, Object arg1, Object arg2, float arg3, int arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " :  [";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(Float.intBitsToFloat(bits3));
                    arg2 = ",";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg2 = "";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = "],\n";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** serializeSize(Ljava/lang/StringBuilder;Ljava/lang/String;IIIIIIFF)V */
    public static void serializeSize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, float arg9, float arg10) throws Throwable {
        int bits9 = Float.floatToRawIntBits(arg9);
        int bits10 = Float.floatToRawIntBits(arg10);
        Object oA3 = null, oA4 = null, oA5 = null, oA6 = null;
        int iA2 = 0;
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        arg2 = " :  {\n";
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        iA2 = Float.floatToRawIntBits((float) arg3);
        arg3 = -822083584;
        oA6 = "size";
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAttribute(arg1, oA6, Float.intBitsToFloat(iA2), Float.intBitsToFloat(arg3));
        iA2 = Float.floatToRawIntBits((float) arg4);
        oA3 = "min";
        arg4 = 0;
        oA4 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAttribute(arg1, oA3, Float.intBitsToFloat(iA2), Float.intBitsToFloat(arg4));
        iA2 = Float.floatToRawIntBits((float) arg5);
        arg3 = 0x4f000000;
        oA5 = "max";
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAttribute(arg1, oA5, Float.intBitsToFloat(iA2), Float.intBitsToFloat(arg3));
        arg2 = "matchMin";
        arg3 = Float.floatToRawIntBits((float) arg7);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAttribute(arg1, arg2, Float.intBitsToFloat(arg3), Float.intBitsToFloat(arg4));
        iA2 = Float.floatToRawIntBits((float) arg8);
        oA3 = "matchDef";
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAttribute(arg1, oA3, Float.intBitsToFloat(iA2), Float.intBitsToFloat(arg4));
        oA3 = "matchPercent";
        arg4 = 0x3f800000;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAttribute(arg1, oA3, Float.intBitsToFloat(iA2), Float.intBitsToFloat(arg4));
        arg2 = "},\n";
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        return;
    }

    /** addChildrenToSolverByDependency(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/core/LinearSystem;Ljava/util/HashSet;IZ)V */
    public static void addChildrenToSolverByDependency(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null;
        int i0 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == 0) { block = 4; continue; }
                case 1:
                    arg5 = ((api.java.util.HashSet) arg3).contains(self);
                    if (arg5 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    api.androidx.constraintlayout.core.widgets.Optimizer.checkMatchParent(arg1, arg2, self);
                    ((api.java.util.HashSet) arg3).remove(self);
                    arg5 = 64;
                    arg5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).optimizeFor(arg5);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).addToSolver(arg2, arg5);
                case 4:
                    if (arg4 != 0) { block = 13; continue; }
                case 5:
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA5).getDependents();
                    if (oA5 == null) { block = 9; continue; }
                case 6:
                    oA5 = ((api.java.util.HashSet) oA5).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) oA5).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) oA5).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    i6 = 1;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).addChildrenToSolverByDependency(o2, o3, o4, i5, i6);
                    block = 7; continue;
                case 9:
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA5).getDependents();
                    if (oA5 == null) { block = 25; continue; }
                case 10:
                    oA5 = ((api.java.util.HashSet) oA5).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) oA5).hasNext();
                    if (i0 == 0) { block = 25; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) oA5).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    i6 = 1;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).addChildrenToSolverByDependency(o2, o3, o4, i5, i6);
                    block = 11; continue;
                case 13:
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA5).getDependents();
                    if (oA5 == null) { block = 17; continue; }
                case 14:
                    oA5 = ((api.java.util.HashSet) oA5).iterator();
                case 15:
                    i0 = ((api.java.util.Iterator) oA5).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.java.util.Iterator) oA5).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    i6 = 1;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).addChildrenToSolverByDependency(o2, o3, o4, i5, i6);
                    block = 15; continue;
                case 17:
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA5).getDependents();
                    if (oA5 == null) { block = 21; continue; }
                case 18:
                    oA5 = ((api.java.util.HashSet) oA5).iterator();
                case 19:
                    i0 = ((api.java.util.Iterator) oA5).hasNext();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = ((api.java.util.Iterator) oA5).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    i6 = 1;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).addChildrenToSolverByDependency(o2, o3, o4, i5, i6);
                    block = 19; continue;
                case 21:
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
                    oA5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA5).getDependents();
                    if (oA5 == null) { block = 25; continue; }
                case 22:
                    oA5 = ((api.java.util.HashSet) oA5).iterator();
                case 23:
                    i0 = ((api.java.util.Iterator) oA5).hasNext();
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    o0 = ((api.java.util.Iterator) oA5).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    i6 = 1;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).addChildrenToSolverByDependency(o2, o3, o4, i5, i6);
                    block = 23; continue;
                case 25:
                    return;
            }
        }
    }

    /** addFirst()Z */
    public static int addFirst(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (self instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = (self instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** addToSolver(Landroidx/constraintlayout/core/LinearSystem;Z)V */
    public static void addToSolver(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null, o20 = null, o21 = null, o22 = null, o24 = null, o27 = null, o30 = null, o31 = null, o32 = null, o33 = null, o37 = null, o38 = null, o40 = null, o45 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i46 = 0, i47 = 0;
        long l1 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o15 = self;
                    o14 = arg1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mLeft;
                    o13 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mRight;
                    o12 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mTop;
                    o11 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBottom;
                    o10 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBaseline;
                    o9 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    i8 = 2;
                    i1 = 3;
                    i7 = 1;
                    i6 = 0;
                    o6 = null;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListDimensionBehaviors;
                    o2 = ((Object[]) o2)[i6];
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o2 != o3) { block = 4; continue; }
                case 3:
                    i2 = i7;
                    block = 5; continue;
                case 4:
                    i2 = i6;
                case 5:
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListDimensionBehaviors;
                    o0 = ((Object[]) o0)[i7];
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o0 != o3) { block = 8; continue; }
                case 7:
                    i0 = i7;
                    block = 9; continue;
                case 8:
                    i0 = i6;
                case 9:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mWrapBehaviorInParent;
                    if (i3 == i7) { block = 15; continue; }
                case 10:
                    if (i3 == i8) { block = 14; continue; }
                case 11:
                    if (i3 == i1) { block = 13; continue; }
                case 12:
                    i5 = i0;
                    i4 = i2;
                    block = 16; continue;
                case 13:
                    i4 = i6;
                    i5 = i4;
                    block = 16; continue;
                case 14:
                    i5 = i0;
                    i4 = i6;
                    block = 16; continue;
                case 15:
                    i4 = i2;
                    i5 = i6;
                case 16:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mVisibility;
                    i3 = 8;
                    if (i0 != i3) { block = 21; continue; }
                case 17:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasDependencies();
                    if (i0 != 0) { block = 21; continue; }
                case 18:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mIsInBarrier;
                    i2 = ((byte[]) o0)[i6];
                    if (i2 != 0) { block = 21; continue; }
                case 19:
                    i0 = ((byte[]) o0)[i7];
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    return;
                case 21:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedHorizontal;
                    i2 = 5;
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedVertical;
                    if (i8 == 0) { block = 40; continue; }
                case 23:
                    if (i0 == 0) { block = 29; continue; }
                case 24:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mX;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o13, i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mX;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mWidth;
                    i0 = i0 + i8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o12, i0);
                    if (i4 == 0) { block = 29; continue; }
                case 25:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 29; continue; }
                case 26:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).OPTIMIZE_WRAP_ON_RESOLVED;
                    if (i8 == 0) { block = 28; continue; }
                case 27:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).addHorizontalWrapMinVariable(o8);
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).addHorizontalWrapMaxVariable(o8);
                    block = 29; continue;
                case 28:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addGreaterThan(o0, o12, i6, i2);
                case 29:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedVertical;
                    if (i0 == 0) { block = 37; continue; }
                case 30:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mY;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o11, i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mY;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mHeight;
                    i0 = i0 + i8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o10, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBaseline;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).hasDependents();
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mY;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBaselineDistance;
                    i0 = i0 + i8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o9, i0);
                case 32:
                    if (i5 == 0) { block = 37; continue; }
                case 33:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 37; continue; }
                case 34:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).OPTIMIZE_WRAP_ON_RESOLVED;
                    if (i8 == 0) { block = 36; continue; }
                case 35:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).addVerticalWrapMinVariable(o8);
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).addVerticalWrapMaxVariable(o8);
                    block = 37; continue;
                case 36:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addGreaterThan(o0, o10, i6, i2);
                case 37:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedHorizontal;
                    if (i0 == 0) { block = 40; continue; }
                case 38:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedVertical;
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedHorizontal = i6;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedVertical = i6;
                    return;
                case 40:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    l17 = 1L;
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).widgets;
                    l1 = l1 + l17;
                    ((api.androidx.constraintlayout.core.Metrics) o0).widgets = l1;
                case 42:
                    if (arg2 == 0) { block = 61; continue; }
                case 43:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).horizontalRun;
                    if (o1 == null) { block = 61; continue; }
                case 44:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).verticalRun;
                    if (o2 == null) { block = 61; continue; }
                case 45:
                    o8 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o8).resolved;
                    if (i7 == 0) { block = 61; continue; }
                case 46:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i1 == 0) { block = 61; continue; }
                case 47:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i1 == 0) { block = 61; continue; }
                case 48:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i1 == 0) { block = 61; continue; }
                case 49:
                    if (o0 == null) { block = 51; continue; }
                case 50:
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).graphSolved;
                    l1 = l1 + l17;
                    ((api.androidx.constraintlayout.core.Metrics) o0).graphSolved = l1;
                case 51:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o8).value;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o13, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o12, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o11, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o10, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o0).baseline;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o9, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 60; continue; }
                case 52:
                    if (i4 == 0) { block = 56; continue; }
                case 53:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).isTerminalWidget;
                    i0 = ((byte[]) o0)[i6];
                    if (i0 == 0) { block = 56; continue; }
                case 54:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isInHorizontalChain();
                    if (i0 != 0) { block = 56; continue; }
                case 55:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addGreaterThan(o0, o12, i6, i3);
                case 56:
                    if (i5 == 0) { block = 60; continue; }
                case 57:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).isTerminalWidget;
                    i1 = 1;
                    i0 = ((byte[]) o0)[i1];
                    if (i0 == 0) { block = 60; continue; }
                case 58:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isInVerticalChain();
                    if (i0 != 0) { block = 60; continue; }
                case 59:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addGreaterThan(o0, o10, i6, i3);
                case 60:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedHorizontal = i6;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedVertical = i6;
                    return;
                case 61:
                    if (o0 == null) { block = 63; continue; }
                case 62:
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).linearSolved;
                    l1 = l1 + l17;
                    ((api.androidx.constraintlayout.core.Metrics) o0).linearSolved = l1;
                case 63:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 85; continue; }
                case 64:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).isChainHead(i6);
                    if (i0 == 0) { block = 67; continue; }
                case 65:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).addChain(o15, i6);
                    i0 = 1;
                case 66:
                    i1 = 1;
                    block = 68; continue;
                case 67:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isInHorizontalChain();
                    block = 66; continue;
                case 68:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).isChainHead(i1);
                    if (i2 == 0) { block = 70; continue; }
                case 69:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o2).addChain(o15, i1);
                    i1 = 1;
                    block = 71; continue;
                case 70:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isInVerticalChain();
                case 71:
                    if (i0 != 0) { block = 77; continue; }
                case 72:
                    if (i4 == 0) { block = 77; continue; }
                case 73:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mVisibility;
                    if (i2 == i3) { block = 77; continue; }
                case 74:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mLeft;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 != null) { block = 77; continue; }
                case 75:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mRight;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 != null) { block = 77; continue; }
                case 76:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mRight;
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o2);
                    i7 = 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addGreaterThan(o2, o12, i6, i7);
                case 77:
                    if (i1 != 0) { block = 84; continue; }
                case 78:
                    if (i5 == 0) { block = 84; continue; }
                case 79:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mVisibility;
                    if (i2 == i3) { block = 84; continue; }
                case 80:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mTop;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 != null) { block = 84; continue; }
                case 81:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBottom;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 != null) { block = 84; continue; }
                case 82:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBaseline;
                    if (o2 != null) { block = 84; continue; }
                case 83:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mBottom;
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o2);
                    i7 = 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addGreaterThan(o2, o10, i6, i7);
                case 84:
                    i29 = i0;
                    i28 = i1;
                    block = 86; continue;
                case 85:
                    i28 = i6;
                    i29 = i28;
                case 86:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mWidth;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMinWidth;
                    if (i0 >= i1) { block = 88; continue; }
                case 87:
                    block = 89; continue;
                case 88:
                    i1 = i0;
                case 89:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mHeight;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMinHeight;
                    if (i2 >= i7) { block = 91; continue; }
                case 90:
                    block = 92; continue;
                case 91:
                    i7 = i2;
                case 92:
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListDimensionBehaviors;
                    o3 = ((Object[]) o8)[i6];
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    i22 = i1;
                    if (o3 == o6) { block = 95; continue; }
                case 93:
                    i1 = 1;
                case 94:
                    i21 = 1;
                    block = 96; continue;
                case 95:
                    i1 = 0;
                    o1 = null;
                    block = 94; continue;
                case 96:
                    o8 = ((Object[]) o8)[i21];
                    i23 = i7;
                    o27 = o9;
                    if (o8 == o6) { block = 98; continue; }
                case 97:
                    i7 = 1;
                    block = 99; continue;
                case 98:
                    i7 = 0;
                    o7 = null;
                case 99:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mDimensionRatioSide;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedDimensionRatioSide = i9;
                    o30 = o10;
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mDimensionRatio);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedDimensionRatio = Float.intBitsToFloat(i10);
                    o31 = o11;
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMatchConstraintDefaultWidth;
                    o32 = o12;
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMatchConstraintDefaultHeight;
                    i24 = 0;
                    o24 = null;
                    i24 = bridge.Runtime.cmpl(Float.intBitsToFloat(i10), Float.intBitsToFloat(i24));
                    o33 = o13;
                    if (i24 <= 0) { block = 129; continue; }
                case 100:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mVisibility;
                    i14 = 8;
                    if (i13 == i14) { block = 129; continue; }
                case 101:
                    if (o3 != o6) { block = 104; continue; }
                case 102:
                    if (i11 != 0) { block = 104; continue; }
                case 103:
                    i11 = 3;
                case 104:
                    if (o8 != o6) { block = 107; continue; }
                case 105:
                    if (i12 != 0) { block = 107; continue; }
                case 106:
                    i12 = 3;
                case 107:
                    if (o3 != o6) { block = 112; continue; }
                case 108:
                    if (o8 != o6) { block = 112; continue; }
                case 109:
                    i13 = 3;
                    if (i11 != i13) { block = 113; continue; }
                case 110:
                    if (i12 != i13) { block = 113; continue; }
                case 111:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).setupDimensionRatio(i4, i5, i1, i7);
                    block = 128; continue;
                case 112:
                    i13 = 3;
                case 113:
                    i1 = 4;
                    if (o3 != o6) { block = 120; continue; }
                case 114:
                    if (i11 != i13) { block = 120; continue; }
                case 115:
                    i7 = 0;
                    o7 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedDimensionRatioSide = i7;
                    i0 = Float.floatToRawIntBits((float) i2);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i0));
                    i0 = (int) Float.intBitsToFloat(i10);
                    if (o8 == o6) { block = 117; continue; }
                case 116:
                    i36 = i1;
                    i35 = i12;
                    i34 = i23;
                    i14 = 0;
                    o14 = null;
                    i1 = i0;
                    block = 130; continue;
                case 117:
                    i1 = i0;
                    i36 = i11;
                    i35 = i12;
                case 118:
                    i34 = i23;
                case 119:
                    i14 = 1;
                    block = 130; continue;
                case 120:
                    if (o8 != o6) { block = 128; continue; }
                case 121:
                    if (i12 != i13) { block = 128; continue; }
                case 122:
                    i2 = 1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedDimensionRatioSide = i2;
                    i2 = -1;
                    if (i9 != i2) { block = 124; continue; }
                case 123:
                    i2 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i10));
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedDimensionRatio = Float.intBitsToFloat(i2);
                case 124:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedDimensionRatio);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i7 = (int) Float.intBitsToFloat(i2);
                    if (o3 == o6) { block = 127; continue; }
                case 125:
                    i35 = i1;
                    i34 = i7;
                    i36 = i11;
                    i1 = i22;
                case 126:
                    i14 = 0;
                    o14 = null;
                    block = 130; continue;
                case 127:
                    i34 = i7;
                    i36 = i11;
                    i35 = i12;
                    i1 = i22;
                    block = 119; continue;
                case 128:
                    i36 = i11;
                    i35 = i12;
                    i1 = i22;
                    block = 118; continue;
                case 129:
                    i36 = i11;
                    i35 = i12;
                    i1 = i22;
                    i34 = i23;
                    block = 126; continue;
                case 130:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedMatchConstraintDefault;
                    i2 = 0;
                    o2 = null;
                    ((int[]) o0)[i2] = i36;
                    i2 = 1;
                    ((int[]) o0)[i2] = i35;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedHasRatio = i14;
                    if (i14 == 0) { block = 134; continue; }
                case 131:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedDimensionRatioSide;
                    i2 = -1;
                    if (i0 == 0) { block = 133; continue; }
                case 132:
                    if (i0 != i2) { block = 135; continue; }
                case 133:
                    i20 = 1;
                    block = 136; continue;
                case 134:
                    i2 = -1;
                case 135:
                    i20 = 0;
                    o20 = null;
                case 136:
                    if (i14 == 0) { block = 140; continue; }
                case 137:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mResolvedDimensionRatioSide;
                    i3 = 1;
                    if (i0 == i3) { block = 139; continue; }
                case 138:
                    if (i0 != i2) { block = 140; continue; }
                case 139:
                    i37 = 1;
                    block = 141; continue;
                case 140:
                    i37 = 0;
                    o37 = null;
                case 141:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListDimensionBehaviors;
                    i2 = 0;
                    o2 = null;
                    o0 = ((Object[]) o0)[i2];
                    o13 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o0 != o13) { block = 144; continue; }
                case 142:
                    i0 = (o15 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i0 == 0) { block = 144; continue; }
                case 143:
                    i9 = 1;
                    block = 145; continue;
                case 144:
                    i9 = 0;
                    o9 = null;
                case 145:
                    if (i9 == 0) { block = 147; continue; }
                case 146:
                    i22 = 0;
                    o22 = null;
                    block = 148; continue;
                case 147:
                    i22 = i1;
                case 148:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mCenter;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).isConnected();
                    i1 = 1;
                    i38 = i0 ^ 1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mIsInBarrier;
                    i2 = 0;
                    o2 = null;
                    i23 = ((byte[]) o0)[i2];
                    i39 = ((byte[]) o0)[i1];
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mHorizontalResolution;
                    i40 = 0;
                    o40 = null;
                    i8 = 2;
                    if (i0 == i8) { block = 163; continue; }
                case 149:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedHorizontal;
                    if (i0 != 0) { block = 163; continue; }
                case 150:
                    if (arg2 == 0) { block = 154; continue; }
                case 151:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).horizontalRun;
                    if (o0 == null) { block = 154; continue; }
                case 152:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i2 == 0) { block = 154; continue; }
                case 153:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 != 0) { block = 155; continue; }
                case 154:
                    o12 = arg1;
                    o10 = o32;
                    o11 = o33;
                    i3 = 8;
                    block = 164; continue;
                case 155:
                    if (arg2 == 0) { block = 162; continue; }
                case 156:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    o12 = arg1;
                    o11 = o33;
                    ((api.androidx.constraintlayout.core.LinearSystem) o12).addEquality(o11, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o10 = o32;
                    ((api.androidx.constraintlayout.core.LinearSystem) o12).addEquality(o10, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 161; continue; }
                case 157:
                    if (i4 == 0) { block = 161; continue; }
                case 158:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).isTerminalWidget;
                    i1 = 0;
                    o1 = null;
                    i0 = ((byte[]) o0)[i1];
                    if (i0 == 0) { block = 161; continue; }
                case 159:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isInHorizontalChain();
                    if (i0 != 0) { block = 161; continue; }
                case 160:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o12).createObjectVariable(o0);
                    i3 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o12).addGreaterThan(o0, o10, i1, i3);
                case 161:
                    i46 = i4;
                    i47 = i5;
                    o48 = o6;
                    o52 = o13;
                    i32 = i14;
                    o49 = o27;
                    o50 = o30;
                    o51 = o31;
                    o30 = o10;
                    o31 = o11;
                    block = 174; continue;
                case 162:
                    o12 = arg1;
                case 163:
                    i46 = i4;
                    i47 = i5;
                    o48 = o6;
                    o52 = o13;
                    o49 = o27;
                    o50 = o30;
                    o51 = o31;
                    o30 = o32;
                    o31 = o33;
                    i32 = i14;
                    block = 174; continue;
                case 164:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 166; continue; }
                case 165:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o12).createObjectVariable(o0);
                    o7 = o0;
                    block = 167; continue;
                case 166:
                    o7 = o40;
                case 167:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 169; continue; }
                case 168:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLeft;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o12).createObjectVariable(o0);
                    o16 = o0;
                    block = 170; continue;
                case 169:
                    o16 = o40;
                case 170:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).isTerminalWidget;
                    i17 = 0;
                    o17 = null;
                    i18 = ((byte[]) o0)[i17];
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListDimensionBehaviors;
                    o32 = ((Object[]) o0)[i17];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mLeft;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mRight;
                    o33 = o2;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mX;
                    i41 = i2;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMinWidth;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMaxDimension;
                    i43 = ((int[]) o3)[i17];
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mHorizontalBiasPercent);
                    i21 = 1;
                    o0 = ((Object[]) o0)[i21];
                    if (o0 != o6) { block = 172; continue; }
                case 171:
                    i44 = i21;
                    block = 173; continue;
                case 172:
                    i44 = i17;
                case 173:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMatchConstraintMinWidth;
                    i24 = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMatchConstraintMaxWidth;
                    i25 = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMatchConstraintPercentWidth);
                    i26 = i0;
                    i0 = 1;
                    o19 = o33;
                    i33 = i41;
                    i41 = i2;
                    i2 = i0;
                    o0 = self;
                    o45 = o1;
                    o1 = arg1;
                    i42 = i3;
                    i3 = i4;
                    i46 = i4;
                    i4 = i5;
                    i47 = i5;
                    i5 = i18;
                    o48 = o6;
                    o6 = o16;
                    o8 = o32;
                    o49 = o27;
                    o16 = o10;
                    o50 = o30;
                    o10 = o45;
                    o17 = o11;
                    o51 = o31;
                    o11 = o19;
                    o30 = o16;
                    i12 = i33;
                    o52 = o13;
                    o31 = o17;
                    i13 = i22;
                    i32 = i14;
                    i14 = i41;
                    i15 = i43;
                    i16 = i42;
                    i17 = i20;
                    i18 = i44;
                    i19 = i29;
                    i20 = i28;
                    i21 = i23;
                    i22 = i36;
                    i23 = i35;
                    i27 = i38;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).applyConstraints(o1, i2, i3, i4, i5, o6, o7, o8, i9, o10, o11, i12, i13, i14, i15, Float.intBitsToFloat(i16), i17, i18, i19, i20, i21, i22, i23, i24, i25, Float.intBitsToFloat(i26), i27);
                case 174:
                    if (arg2 == 0) { block = 187; continue; }
                case 175:
                    o15 = self;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).verticalRun;
                    if (o0 == null) { block = 186; continue; }
                case 176:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i2 == 0) { block = 186; continue; }
                case 177:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 == 0) { block = 186; continue; }
                case 178:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    o14 = arg1;
                    o13 = o51;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o13, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o12 = o50;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o12, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o0).baseline;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o1 = o49;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o1, i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 184; continue; }
                case 179:
                    if (i28 != 0) { block = 184; continue; }
                case 180:
                    if (i47 == 0) { block = 184; continue; }
                case 181:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).isTerminalWidget;
                    i11 = 1;
                    i2 = ((byte[]) o2)[i11];
                    if (i2 == 0) { block = 183; continue; }
                case 182:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    i2 = 8;
                    i10 = 0;
                    o10 = null;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addGreaterThan(o0, o12, i10, i2);
                    block = 185; continue;
                case 183:
                    i2 = 8;
                    i10 = 0;
                    o10 = null;
                    block = 185; continue;
                case 184:
                    i2 = 8;
                    i10 = 0;
                    o10 = null;
                    i11 = 1;
                case 185:
                    i7 = i10;
                    block = 189; continue;
                case 186:
                    o14 = arg1;
                    o1 = o49;
                    o12 = o50;
                    o13 = o51;
                    i2 = 8;
                    i10 = 0;
                    o10 = null;
                    i11 = 1;
                    block = 188; continue;
                case 187:
                    i2 = 8;
                    i10 = 0;
                    o10 = null;
                    i11 = 1;
                    o15 = self;
                    o14 = arg1;
                    o1 = o49;
                    o12 = o50;
                    o13 = o51;
                case 188:
                    i7 = i11;
                case 189:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mVerticalResolution;
                    i3 = 2;
                    if (i0 != i3) { block = 191; continue; }
                case 190:
                    block = 219; continue;
                case 191:
                    if (i7 == 0) { block = 219; continue; }
                case 192:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).resolvedVertical;
                    if (i0 != 0) { block = 219; continue; }
                case 193:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListDimensionBehaviors;
                    o0 = ((Object[]) o0)[i11];
                    o3 = o52;
                    if (o0 != o3) { block = 196; continue; }
                case 194:
                    i0 = (o15 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i0 == 0) { block = 196; continue; }
                case 195:
                    i9 = i11;
                    block = 197; continue;
                case 196:
                    i9 = i10;
                case 197:
                    if (i9 == 0) { block = 199; continue; }
                case 198:
                    i34 = i10;
                case 199:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 201; continue; }
                case 200:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    o7 = o0;
                    block = 202; continue;
                case 201:
                    o7 = o40;
                case 202:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mParent;
                    if (o0 == null) { block = 204; continue; }
                case 203:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mTop;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    o6 = o0;
                    block = 205; continue;
                case 204:
                    o6 = o40;
                case 205:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBaselineDistance;
                    if (i0 > 0) { block = 207; continue; }
                case 206:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mVisibility;
                    if (i0 != i2) { block = 214; continue; }
                case 207:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBaseline;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o3 == null) { block = 211; continue; }
                case 208:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getBaselineDistance();
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o1, o13, i0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBaseline;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBaseline;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o1, o0, i3, i2);
                    if (i47 == 0) { block = 210; continue; }
                case 209:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o14).createObjectVariable(o0);
                    i1 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addGreaterThan(o7, o0, i10, i1);
                case 210:
                    i27 = i10;
                    block = 215; continue;
                case 211:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mVisibility;
                    if (i3 != i2) { block = 213; continue; }
                case 212:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o1, o13, i0, i2);
                    block = 214; continue;
                case 213:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getBaselineDistance();
                    ((api.androidx.constraintlayout.core.LinearSystem) o14).addEquality(o1, o13, i0, i2);
                case 214:
                    i27 = i38;
                case 215:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).isTerminalWidget;
                    i5 = ((byte[]) o0)[i11];
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListDimensionBehaviors;
                    o8 = ((Object[]) o0)[i11];
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mTop;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mBottom;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mY;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMinHeight;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMaxDimension;
                    i16 = ((int[]) o10)[i11];
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mVerticalBiasPercent);
                    i17 = 0;
                    o17 = null;
                    o0 = ((Object[]) o0)[i17];
                    o11 = o48;
                    if (o0 != o11) { block = 217; continue; }
                case 216:
                    i18 = 1;
                    block = 218; continue;
                case 217:
                    i18 = i17;
                case 218:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMatchConstraintMinHeight;
                    i24 = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMatchConstraintMaxHeight;
                    i25 = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mMatchConstraintPercentHeight);
                    i26 = i0;
                    i0 = 0;
                    o0 = null;
                    i19 = i2;
                    i2 = i0;
                    o0 = self;
                    i20 = i1;
                    o1 = arg1;
                    o11 = o3;
                    i3 = i47;
                    o21 = o4;
                    i4 = i46;
                    i17 = i10;
                    o10 = o21;
                    o33 = o12;
                    i12 = i20;
                    o38 = o13;
                    i13 = i34;
                    i14 = i19;
                    i15 = i16;
                    i16 = i17;
                    i17 = i37;
                    i19 = i28;
                    i20 = i29;
                    i21 = i39;
                    i22 = i35;
                    i23 = i36;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).applyConstraints(o1, i2, i3, i4, i5, o6, o7, o8, i9, o10, o11, i12, i13, i14, i15, Float.intBitsToFloat(i16), i17, i18, i19, i20, i21, i22, i23, i24, i25, Float.intBitsToFloat(i26), i27);
                    block = 220; continue;
                case 219:
                    o33 = o12;
                    o38 = o13;
                case 220:
                    o7 = self;
                    if (i32 == 0) { block = 224; continue; }
                case 221:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mResolvedDimensionRatioSide;
                    i6 = 8;
                    i1 = 1;
                    if (i0 != i1) { block = 223; continue; }
                case 222:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mResolvedDimensionRatio);
                    o0 = arg1;
                    o1 = o33;
                    o2 = o38;
                    o3 = o30;
                    o4 = o31;
                    ((api.androidx.constraintlayout.core.LinearSystem) o0).addRatio(o1, o2, o3, o4, Float.intBitsToFloat(i5), i6);
                    block = 224; continue;
                case 223:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mResolvedDimensionRatio);
                    o0 = arg1;
                    o1 = o30;
                    o2 = o31;
                    o3 = o33;
                    o4 = o38;
                    ((api.androidx.constraintlayout.core.LinearSystem) o0).addRatio(o1, o2, o3, o4, Float.intBitsToFloat(i5), i6);
                case 224:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mCenter;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).isConnected();
                    if (i0 == 0) { block = 226; continue; }
                case 225:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mCenter;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getTarget();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getOwner();
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mCircleConstraintAngle);
                    i2 = 0x42b40000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l1)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mCenter;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    o3 = arg1;
                    ((api.androidx.constraintlayout.core.LinearSystem) o3).addCenterPoint(o7, o0, Float.intBitsToFloat(i1), i2);
                case 226:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).resolvedHorizontal = i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).resolvedVertical = i0;
                    return;
            }
        }
    }

    /** allowedInBarrier()Z */
    public static int allowedInBarrier(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility;
                    i1 = 8;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** connect(Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;)V */
    public static void connect(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(arg1, arg2, arg3, i0);
        return;
    }

    /** connect(Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;I)V */
    public static void connect$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA4 = null;
        int i0 = 0, i1 = 0, i7 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != o0) { block = 28; continue; }
                case 1:
                    if (arg3 != o0) { block = 21; continue; }
                case 2:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    oA4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(oA4);
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o3);
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o5);
                    i7 = 1;
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    iA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).isConnected();
                    if (iA3 != 0) { block = 6; continue; }
                case 4:
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    iA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).isConnected();
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    iA1 = i1;
                    block = 8; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(arg1, arg2, arg1, i1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(oA4, arg2, oA4, i1);
                    iA1 = i7;
                case 8:
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    iA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).isConnected();
                    if (iA3 != 0) { block = 12; continue; }
                case 10:
                    if (o6 == null) { block = 13; continue; }
                case 11:
                    iA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).isConnected();
                    if (iA3 == 0) { block = 13; continue; }
                case 12:
                    i7 = i1;
                    block = 14; continue;
                case 13:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(o3, arg2, o3, i1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(o5, arg2, o5, i1);
                case 14:
                    if (iA1 == 0) { block = 17; continue; }
                case 15:
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o0);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(o0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i1);
                    block = 64; continue;
                case 17:
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).connect(arg1, i1);
                    block = 64; continue;
                case 19:
                    if (i7 == 0) { block = 64; continue; }
                case 20:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).connect(arg1, i1);
                    block = 64; continue;
                case 21:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    if (arg3 == arg1) { block = 27; continue; }
                case 22:
                    oA4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    if (arg3 != oA4) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    if (arg3 == arg1) { block = 26; continue; }
                case 25:
                    oA4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    if (arg3 != oA4) { block = 64; continue; }
                case 26:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(arg1, arg2, arg3, i1);
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(arg1, arg2, arg3, i1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o0);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i1);
                    block = 64; continue;
                case 27:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(arg1, arg2, arg3, i1);
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(arg1, arg2, arg3, i1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o0);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i1);
                    block = 64; continue;
                case 28:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
                    if (arg1 != o2) { block = 32; continue; }
                case 29:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    if (arg3 == o3) { block = 31; continue; }
                case 30:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    if (arg3 != o4) { block = 32; continue; }
                case 31:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o3);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg3);
                    arg3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).connect(arg2, i1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i1);
                    block = 64; continue;
                case 32:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
                    if (arg1 != o3) { block = 36; continue; }
                case 33:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    if (arg3 == o4) { block = 35; continue; }
                case 34:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    if (arg3 != o5) { block = 36; continue; }
                case 35:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg3);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).connect(arg1, i1);
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).connect(arg1, i1);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).connect(arg1, i1);
                    block = 64; continue;
                case 36:
                    if (arg1 != o2) { block = 39; continue; }
                case 37:
                    if (arg3 != o2) { block = 39; continue; }
                case 38:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    oA4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA4).connect(arg1, i1);
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    oA4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA4).connect(arg1, i1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i1);
                    block = 64; continue;
                case 39:
                    if (arg1 != o3) { block = 42; continue; }
                case 40:
                    if (arg3 != o3) { block = 42; continue; }
                case 41:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    oA4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA4).connect(arg1, i1);
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    oA4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA4).connect(arg1, i1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o3);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i1);
                    block = 64; continue;
                case 42:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg3);
                    iA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).isValidConnection(arg2);
                    if (iA3 == 0) { block = 64; continue; }
                case 43:
                    arg3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    if (arg1 != arg3) { block = 48; continue; }
                case 44:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg3);
                    if (arg1 == null) { block = 46; continue; }
                case 45:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).reset();
                case 46:
                    if (arg3 == null) { block = 63; continue; }
                case 47:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).reset();
                    block = 63; continue;
                case 48:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    if (arg1 == o4) { block = 57; continue; }
                case 49:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    if (arg1 != o4) { block = 51; continue; }
                case 50:
                    block = 57; continue;
                case 51:
                    arg3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    if (arg1 == arg3) { block = 53; continue; }
                case 52:
                    arg3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    if (arg1 != arg3) { block = 63; continue; }
                case 53:
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).getTarget();
                    if (o0 == arg2) { block = 55; continue; }
                case 54:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).reset();
                case 55:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getOpposite();
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o2);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).isConnected();
                    if (i0 == 0) { block = 63; continue; }
                case 56:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).reset();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).reset();
                    block = 63; continue;
                case 57:
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg3);
                    if (arg3 == null) { block = 59; continue; }
                case 58:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).reset();
                case 59:
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).getTarget();
                    if (o0 == arg2) { block = 61; continue; }
                case 60:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).reset();
                case 61:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getOpposite();
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o3);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).isConnected();
                    if (i0 == 0) { block = 63; continue; }
                case 62:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).reset();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).reset();
                case 63:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).connect(arg2, arg4);
                case 64:
                    return;
            }
        }
    }

    /** connect(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;I)V */
    public static void connect$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getOwner();
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getType();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).getOwner();
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).getType();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).connect(arg1, o0, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** connectCircularConstraint(Landroidx/constraintlayout/core/widgets/ConstraintWidget;FI)V */
    public static void connectCircularConstraint(Object self, Object arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0, i5 = 0;
        o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = o3;
        o2 = arg1;
        i4 = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCircleConstraintAngle = Float.intBitsToFloat(bits2);
        return;
    }

    /** copy(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Ljava/util/HashMap;)V */
    public static void copy(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mHorizontalResolution;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalResolution = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mVerticalResolution;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalResolution = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintDefaultWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintDefaultHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight = i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedMatchConstraintDefault;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mResolvedMatchConstraintDefault;
                    i2 = 0;
                    o2 = null;
                    i3 = ((int[]) o1)[i2];
                    ((int[]) o0)[i2] = i3;
                    i3 = 1;
                    i1 = ((int[]) o1)[i3];
                    ((int[]) o0)[i3] = i1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintMinWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintMaxWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxWidth = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintMinHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintMaxHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxHeight = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintPercentHeight);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentHeight = Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mIsWidthWrapContent;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsWidthWrapContent = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mIsHeightWrapContent;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsHeightWrapContent = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mResolvedDimensionRatioSide;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mResolvedDimensionRatio);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMaxDimension;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension = o0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mCircleConstraintAngle);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCircleConstraintAngle = Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).hasBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).inPlaceholder;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).inPlaceholder = i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterX;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterY;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenter;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    i1 = 2;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[].class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors = o0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = o1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mParent;
                    o0 = ((api.java.util.HashMap) arg2).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent = o0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDimensionRatio);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio = Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDimensionRatioSide;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mX;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mY;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mRelX;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelX = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mRelY;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelY = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mOffsetX;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetX = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mOffsetY;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetY = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mBaselineDistance;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMinWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMinHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mHorizontalBiasPercent);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mVerticalBiasPercent);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mCompanionWidget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCompanionWidget = o0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mContainerItemSkip;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mContainerItemSkip = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mVisibility;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility = i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDebugName;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDebugName = o0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mType;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mType = o0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDistToTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDistToTop = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDistToLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDistToLeft = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDistToRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDistToRight = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mDistToBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDistToBottom = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mLeftHasCentered;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeftHasCentered = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mRightHasCentered;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRightHasCentered = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mTopHasCentered;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTopHasCentered = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mBottomHasCentered;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottomHasCentered = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mHorizontalWrapVisited;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalWrapVisited = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mVerticalWrapVisited;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalWrapVisited = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mHorizontalChainStyle;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalChainStyle = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mVerticalChainStyle;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalChainStyle = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mHorizontalChainFixedPosition;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalChainFixedPosition = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mVerticalChainFixedPosition;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalChainFixedPosition = i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWeight;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mWeight;
                    i5 = Float.floatToRawIntBits(((float[]) o4)[i2]);
                    ((float[]) o0)[i2] = Float.intBitsToFloat(i5);
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i3]);
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i4);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListNextMatchConstraintsWidget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mListNextMatchConstraintsWidget;
                    o5 = ((Object[]) o4)[i2];
                    ((Object[]) o0)[i2] = o5;
                    o4 = ((Object[]) o4)[i3];
                    ((Object[]) o0)[i3] = o4;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mNextChainWidget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mNextChainWidget;
                    o5 = ((Object[]) o4)[i2];
                    ((Object[]) o0)[i2] = o5;
                    o2 = ((Object[]) o4)[i3];
                    ((Object[]) o0)[i3] = o2;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mHorizontalNextWidget;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = o1;
                    block = 6; continue;
                case 5:
                    o0 = ((api.java.util.HashMap) arg2).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalNextWidget = o0;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mVerticalNextWidget;
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = ((api.java.util.HashMap) arg2).get(arg1);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalNextWidget = o1;
                    return;
            }
        }
    }

    /** createObjectVariables(Landroidx/constraintlayout/core/LinearSystem;)V */
    public static void createObjectVariables(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                case 2:
                    return;
            }
        }
    }

    /** ensureMeasureRequested()V */
    public static void ensureMeasureRequested(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMeasureRequested = i0;
        return;
    }

    /** ensureWidgetRuns()V */
    public static void ensureWidgetRuns(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalRun;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o0).$init(self);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalRun = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalRun;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o0).$init(self);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalRun = o0;
                case 4:
                    return;
            }
        }
    }

    /** getAnchor(Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;)Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public static Object getAnchor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 10; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                        case 8: block = 3; continue;
                        case 9: block = 2; continue;
                    }
                case 1:
                    o0 = api.java.lang.AssertionError.$allocate();
                    arg1 = ((api.java.lang.Enum) arg1).name();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    throw (Throwable) o0;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterY;
                    return arg1;
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterX;
                    return arg1;
                case 5:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenter;
                    return arg1;
                case 6:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
                    return arg1;
                case 7:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    return arg1;
                case 8:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    return arg1;
                case 9:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    return arg1;
                case 10:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    return arg1;
            }
        }
    }

    /** getAnchors()Ljava/util/ArrayList; */
    public static Object getAnchors(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
        return o0;
    }

    /** getBaselineDistance()I */
    public static int getBaselineDistance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance;
        return i0;
    }

    /** getBiasPercent(I)F */
    public static float getBiasPercent(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent);
                    return Float.intBitsToFloat(arg1);
                case 2:
                    i0 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent);
                    return Float.intBitsToFloat(arg1);
                case 4:
                    arg1 = -1082130432;
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** getBottom()I */
    public static int getBottom(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getY();
        i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
        i0 = i0 + i1;
        return i0;
    }

    /** getCompanionWidget()Ljava/lang/Object; */
    public static Object getCompanionWidget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCompanionWidget;
        return o0;
    }

    /** getContainerItemSkip()I */
    public static int getContainerItemSkip(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mContainerItemSkip;
        return i0;
    }

    /** getDebugName()Ljava/lang/String; */
    public static Object getDebugName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDebugName;
        return o0;
    }

    /** getDimensionBehaviour(I)Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object getDimensionBehaviour(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHorizontalDimensionBehaviour();
                    return oA1;
                case 2:
                    i0 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getVerticalDimensionBehaviour();
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getDimensionRatio()F */
    public static float getDimensionRatio(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio);
        return Float.intBitsToFloat(i0);
    }

    /** getDimensionRatioSide()I */
    public static int getDimensionRatioSide(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide;
        return i0;
    }

    /** getHasBaseline()Z */
    public static int getHasBaseline(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline;
        return i0;
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility;
                    i1 = 8;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
                    return i0;
            }
        }
    }

    /** getHorizontalBiasPercent()F */
    public static float getHorizontalBiasPercent(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent);
        return Float.intBitsToFloat(i0);
    }

    /** getHorizontalChainControlWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getHorizontalChainControlWidget(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isInHorizontalChain();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 20; continue; }
                case 1:
                    o2 = self;
                    o0 = o1;
                case 2:
                    if (o0 != null) { block = 19; continue; }
                case 3:
                    if (o2 == null) { block = 19; continue; }
                case 4:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(o3);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = o1;
                    block = 7; continue;
                case 6:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getTarget();
                case 7:
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o3 = o1;
                    block = 10; continue;
                case 9:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getOwner();
                case 10:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    if (o3 != o4) { block = 12; continue; }
                case 11:
                    o1 = o2;
                    block = 20; continue;
                case 12:
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    o4 = o1;
                    block = 15; continue;
                case 14:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getAnchor(o4);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getTarget();
                case 15:
                    if (o4 == null) { block = 18; continue; }
                case 16:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getOwner();
                    if (o4 == o2) { block = 18; continue; }
                case 17:
                    o0 = o2;
                    block = 2; continue;
                case 18:
                    o2 = o3;
                    block = 2; continue;
                case 19:
                    o1 = o0;
                case 20:
                    return o1;
            }
        }
    }

    /** getHorizontalChainStyle()I */
    public static int getHorizontalChainStyle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalChainStyle;
        return i0;
    }

    /** getHorizontalDimensionBehaviour()Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object getHorizontalDimensionBehaviour(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
        i1 = 0;
        o1 = null;
        o0 = ((Object[]) o0)[i1];
        return o0;
    }

    /** getHorizontalMargin()I */
    public static int getHorizontalMargin(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mMargin;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mMargin;
                    i0 = i0 + i1;
                case 5:
                    return i0;
            }
        }
    }

    /** getLastHorizontalMeasureSpec()I */
    public static int getLastHorizontalMeasureSpec(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLastHorizontalMeasureSpec;
        return i0;
    }

    /** getLastVerticalMeasureSpec()I */
    public static int getLastVerticalMeasureSpec(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLastVerticalMeasureSpec;
        return i0;
    }

    /** getLeft()I */
    public static int getLeft(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getX();
        return i0;
    }

    /** getLength(I)I */
    public static int getLength(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getWidth();
                    return arg1;
                case 2:
                    i0 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHeight();
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** getMaxHeight()I */
    public static int getMaxHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension;
        i1 = 1;
        i0 = ((int[]) o0)[i1];
        return i0;
    }

    /** getMaxWidth()I */
    public static int getMaxWidth(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension;
        i1 = 0;
        o1 = null;
        i0 = ((int[]) o0)[i1];
        return i0;
    }

    /** getMinHeight()I */
    public static int getMinHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight;
        return i0;
    }

    /** getMinWidth()I */
    public static int getMinWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth;
        return i0;
    }

    /** getNextChainMember(I)Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getNextChainMember(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 != oA1) { block = 8; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    return oA1;
                case 4:
                    i0 = 1;
                    if (arg1 != i0) { block = 8; continue; }
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 != oA1) { block = 8; continue; }
                case 7:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    return oA1;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getOptimizerWrapHeight()I */
    public static int getOptimizerWrapHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    i2 = 1;
                    o1 = ((Object[]) o1)[i2];
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o1 != o3) { block = 9; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight;
                    i0 = api.java.lang.Math.max(i1, i0);
                    block = 6; continue;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight;
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i0;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxHeight;
                    if (i1 <= 0) { block = 9; continue; }
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
            }
        }
    }

    /** getOptimizerWrapWidth()I */
    public static int getOptimizerWrapWidth(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    i2 = 0;
                    o2 = null;
                    o1 = ((Object[]) o1)[i2];
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o1 != o3) { block = 9; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth;
                    i3 = 1;
                    if (i1 != i3) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth;
                    i0 = api.java.lang.Math.max(i1, i0);
                    block = 6; continue;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth;
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i0;
                    block = 6; continue;
                case 5:
                    i0 = i2;
                case 6:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxWidth;
                    if (i1 <= 0) { block = 9; continue; }
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
            }
        }
    }

    /** getParent()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
        return o0;
    }

    /** getPreviousChainMember(I)Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getPreviousChainMember(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 != oA1) { block = 8; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    return oA1;
                case 4:
                    i0 = 1;
                    if (arg1 != i0) { block = 8; continue; }
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 != oA1) { block = 8; continue; }
                case 7:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    return oA1;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getRelativePositioning(I)I */
    public static int getRelativePositioning(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelX;
                    return arg1;
                case 2:
                    i0 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelY;
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** getRight()I */
    public static int getRight(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getX();
        i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
        i0 = i0 + i1;
        return i0;
    }

    /** getRootX()I */
    public static int getRootX(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX;
        i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetX;
        i0 = i0 + i1;
        return i0;
    }

    /** getRootY()I */
    public static int getRootY(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY;
        i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetY;
        i0 = i0 + i1;
        return i0;
    }

    /** getRun(I)Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun; */
    public static Object getRun(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalRun;
                    return oA1;
                case 2:
                    i0 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalRun;
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getTop()I */
    public static int getTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getY();
        return i0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mType;
        return o0;
    }

    /** getVerticalBiasPercent()F */
    public static float getVerticalBiasPercent(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent);
        return Float.intBitsToFloat(i0);
    }

    /** getVerticalChainControlWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getVerticalChainControlWidget(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isInVerticalChain();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 20; continue; }
                case 1:
                    o2 = self;
                    o0 = o1;
                case 2:
                    if (o0 != null) { block = 19; continue; }
                case 3:
                    if (o2 == null) { block = 19; continue; }
                case 4:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(o3);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = o1;
                    block = 7; continue;
                case 6:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getTarget();
                case 7:
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o3 = o1;
                    block = 10; continue;
                case 9:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getOwner();
                case 10:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    if (o3 != o4) { block = 12; continue; }
                case 11:
                    o1 = o2;
                    block = 20; continue;
                case 12:
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    o4 = o1;
                    block = 15; continue;
                case 14:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getAnchor(o4);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getTarget();
                case 15:
                    if (o4 == null) { block = 18; continue; }
                case 16:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getOwner();
                    if (o4 == o2) { block = 18; continue; }
                case 17:
                    o0 = o2;
                    block = 2; continue;
                case 18:
                    o2 = o3;
                    block = 2; continue;
                case 19:
                    o1 = o0;
                case 20:
                    return o1;
            }
        }
    }

    /** getVerticalChainStyle()I */
    public static int getVerticalChainStyle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalChainStyle;
        return i0;
    }

    /** getVerticalDimensionBehaviour()Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public static Object getVerticalDimensionBehaviour(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
        i1 = 1;
        o0 = ((Object[]) o0)[i1];
        return o0;
    }

    /** getVerticalMargin()I */
    public static int getVerticalMargin(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mMargin;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mMargin;
                    i0 = i0 + i1;
                case 5:
                    return i0;
            }
        }
    }

    /** getVisibility()I */
    public static int getVisibility(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility;
        return i0;
    }

    /** getWidth()I */
    public static int getWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility;
                    i1 = 8;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
                    return i0;
            }
        }
    }

    /** getWrapBehaviorInParent()I */
    public static int getWrapBehaviorInParent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWrapBehaviorInParent;
        return i0;
    }

    /** getX()I */
    public static int getX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).mPaddingLeft;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX;
                    i0 = i0 + i1;
                    return i0;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX;
                    return i0;
            }
        }
    }

    /** getY()I */
    public static int getY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).mPaddingTop;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY;
                    i0 = i0 + i1;
                    return i0;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY;
                    return i0;
            }
        }
    }

    /** hasBaseline()Z */
    public static int hasBaseline(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline;
        return i0;
    }

    /** hasDanglingDimension(I)Z */
    public static int hasDanglingDimension(Object self, int arg1) throws Throwable {
        Object o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 != 0) { block = 10; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    arg1 = i2;
                    block = 4; continue;
                case 3:
                    arg1 = i1;
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    i3 = i2;
                    block = 7; continue;
                case 6:
                    i3 = i1;
                case 7:
                    arg1 = arg1 + i3;
                    if (arg1 >= i0) { block = 9; continue; }
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
                case 10:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (oA1 == null) { block = 12; continue; }
                case 11:
                    arg1 = i2;
                    block = 13; continue;
                case 12:
                    arg1 = i1;
                case 13:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    i3 = i2;
                    block = 16; continue;
                case 15:
                    i3 = i1;
                case 16:
                    arg1 = arg1 + i3;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o3 == null) { block = 18; continue; }
                case 17:
                    i3 = i2;
                    block = 19; continue;
                case 18:
                    i3 = i1;
                case 19:
                    arg1 = arg1 + i3;
                    if (arg1 >= i0) { block = 21; continue; }
                case 20:
                    i1 = i2;
                case 21:
                    return i1;
            }
        }
    }

    /** hasDependencies()Z */
    public static int hasDependencies(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).hasDependents();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** hasDimensionOverride()Z */
    public static int hasDimensionOverride(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidthOverride;
                    i1 = -1;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeightOverride;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** hasResolvedTargets(II)Z */
    public static int hasResolvedTargets(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != 0) { block = 9; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (oA1 == null) { block = 17; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).hasFinalValue();
                    if (arg1 == 0) { block = 17; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (oA1 == null) { block = 17; continue; }
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).hasFinalValue();
                    if (arg1 == 0) { block = 17; continue; }
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).getFinalValue();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    arg1 = arg1 - i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i2 = i2 + i3;
                    arg1 = arg1 - i2;
                    if (arg1 < arg2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i1;
                case 8:
                    return i0;
                case 9:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (oA1 == null) { block = 17; continue; }
                case 10:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).hasFinalValue();
                    if (arg1 == 0) { block = 17; continue; }
                case 11:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    if (oA1 == null) { block = 17; continue; }
                case 12:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).hasFinalValue();
                    if (arg1 == 0) { block = 17; continue; }
                case 13:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).mTarget;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).getFinalValue();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    arg1 = arg1 - i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i2 = i2 + i3;
                    arg1 = arg1 - i2;
                    if (arg1 < arg2) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i0 = i1;
                case 16:
                    return i0;
                case 17:
                    return i1;
            }
        }
    }

    /** immediateConnect(Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;II)V */
    public static void immediateConnect(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        int iA3 = 0;
        arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(arg1);
        arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(arg3);
        iA3 = 1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, arg4, arg5, iA3);
        return;
    }

    /** isHeightWrapContent()Z */
    public static int isHeightWrapContent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsHeightWrapContent;
        return i0;
    }

    /** isHorizontalSolvingPassDone()Z */
    public static int isHorizontalSolvingPassDone(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalSolvingPass;
        return i0;
    }

    /** isInBarrier(I)Z */
    public static int isInBarrier(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsInBarrier;
        arg1 = ((byte[]) o0)[arg1];
        return arg1;
    }

    /** isInHorizontalChain()Z */
    public static int isInHorizontalChain(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 == o0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 != o0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    return i0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isInPlaceholder()Z */
    public static int isInPlaceholder(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).inPlaceholder;
        return i0;
    }

    /** isInVerticalChain()Z */
    public static int isInVerticalChain(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 == o0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 != o0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    return i0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isInVirtualLayout()Z */
    public static int isInVirtualLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mInVirtualLayout;
        return i0;
    }

    /** isMeasureRequested()Z */
    public static int isMeasureRequested(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMeasureRequested;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility;
                    i1 = 8;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isResolvedHorizontally()Z */
    public static int isResolvedHorizontally(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).hasFinalValue();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).hasFinalValue();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isResolvedVertically()Z */
    public static int isResolvedVertically(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).hasFinalValue();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).hasFinalValue();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** isRoot()Z */
    public static int isRoot(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isSpreadHeight()Z */
    public static int isSpreadHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxHeight;
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    i1 = 1;
                    o0 = ((Object[]) o0)[i1];
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o2) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    return i1;
            }
        }
    }

    /** isSpreadWidth()Z */
    public static int isSpreadWidth(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio);
                    i2 = 0;
                    o2 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxWidth;
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    o0 = ((Object[]) o0)[i1];
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o2) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** isVerticalSolvingPassDone()Z */
    public static int isVerticalSolvingPassDone(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalSolvingPass;
        return i0;
    }

    /** isWidthWrapContent()Z */
    public static int isWidthWrapContent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsWidthWrapContent;
        return i0;
    }

    /** markHorizontalSolvingPassDone()V */
    public static void markHorizontalSolvingPassDone(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalSolvingPass = i0;
        return;
    }

    /** markVerticalSolvingPassDone()V */
    public static void markVerticalSolvingPassDone(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalSolvingPass = i0;
        return;
    }

    /** oppositeDimensionDependsOn(I)Z */
    public static int oppositeDimensionDependsOn(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    oA1 = ((Object[]) o3)[arg1];
                    o2 = ((Object[]) o3)[i2];
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (oA1 != o3) { block = 6; continue; }
                case 4:
                    if (o2 != o3) { block = 6; continue; }
                case 5:
                    i0 = i1;
                case 6:
                    return i0;
            }
        }
    }

    /** oppositeDimensionsTied()Z */
    public static int oppositeDimensionsTied(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    i1 = 0;
                    o1 = null;
                    o2 = ((Object[]) o0)[i1];
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o2 != o3) { block = 3; continue; }
                case 1:
                    i2 = 1;
                    o0 = ((Object[]) o0)[i2];
                    if (o0 != o3) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterX;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterY;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenter;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCircleConstraintAngle = Float.intBitsToFloat(i1);
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio = Float.intBitsToFloat(i1);
        i1 = -1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetX = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetY = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight = i2;
        i3 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.ConstraintWidget.DEFAULT_BIAS);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent = Float.intBitsToFloat(i3);
        o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
        o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
        ((Object[]) o3)[i2] = o4;
        i5 = 1;
        ((Object[]) o3)[i5] = o4;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCompanionWidget = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mContainerItemSkip = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mType = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalWrapVisited = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalWrapVisited = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalChainStyle = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalChainStyle = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalChainFixedPosition = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalChainFixedPosition = i2;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWeight;
        i3 = -1082130432;
        ((float[]) o0)[i2] = Float.intBitsToFloat(i3);
        ((float[]) o0)[i5] = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalResolution = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalResolution = i1;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension;
        i3 = 0x7fffffff;
        ((int[]) o0)[i2] = i3;
        ((int[]) o0)[i5] = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight = i2;
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentWidth = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentHeight = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxWidth = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxHeight = i3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedHasRatio = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mGroupsToSolver = i2;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).isTerminalWidget;
        ((byte[]) o0)[i2] = (byte) i5;
        ((byte[]) o0)[i5] = (byte) i5;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mInVirtualLayout = i2;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsInBarrier;
        ((byte[]) o0)[i2] = (byte) i2;
        ((byte[]) o0)[i5] = (byte) i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMeasureRequested = i5;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedMatchConstraintDefault;
        ((int[]) o0)[i2] = i2;
        ((int[]) o0)[i5] = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidthOverride = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeightOverride = i1;
        return;
    }

    /** resetAllConstraints()V */
    public static void resetAllConstraints(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resetAnchors();
        i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.ConstraintWidget.DEFAULT_BIAS);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setVerticalBiasPercent(Float.intBitsToFloat(i0));
        i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.ConstraintWidget.DEFAULT_BIAS);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setHorizontalBiasPercent(Float.intBitsToFloat(i0));
        return;
    }

    /** resetAnchor(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)V */
    public static void resetAnchor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    i0 = (o0 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).handlesInternalConstraints();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o0);
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o1);
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o2);
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o3);
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o4);
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o5);
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getAnchor(o6);
                    i7 = 0x3f000000;
                    if (arg1 != o4) { block = 14; continue; }
                case 5:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).isConnected();
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).isConnected();
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getTarget();
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getTarget();
                    if (o4 != o5) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).reset();
                case 9:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).isConnected();
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).isConnected();
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getTarget();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getTarget();
                    if (o0 != o1) { block = 13; continue; }
                case 12:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).reset();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).reset();
                case 13:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent = Float.intBitsToFloat(i7);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent = Float.intBitsToFloat(i7);
                    block = 37; continue;
                case 14:
                    if (arg1 != o5) { block = 20; continue; }
                case 15:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).isConnected();
                    if (i2 == 0) { block = 19; continue; }
                case 16:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).isConnected();
                    if (i2 == 0) { block = 19; continue; }
                case 17:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getTarget();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getOwner();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getTarget();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getOwner();
                    if (o2 != o3) { block = 19; continue; }
                case 18:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).reset();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).reset();
                case 19:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent = Float.intBitsToFloat(i7);
                    block = 37; continue;
                case 20:
                    if (arg1 != o6) { block = 26; continue; }
                case 21:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).isConnected();
                    if (i0 == 0) { block = 25; continue; }
                case 22:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).isConnected();
                    if (i0 == 0) { block = 25; continue; }
                case 23:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getTarget();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getOwner();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getTarget();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getOwner();
                    if (o0 != o1) { block = 25; continue; }
                case 24:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).reset();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).reset();
                case 25:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent = Float.intBitsToFloat(i7);
                    block = 37; continue;
                case 26:
                    if (arg1 == o0) { block = 34; continue; }
                case 27:
                    if (arg1 != o1) { block = 29; continue; }
                case 28:
                    block = 34; continue;
                case 29:
                    if (arg1 == o2) { block = 31; continue; }
                case 30:
                    if (arg1 != o3) { block = 37; continue; }
                case 31:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).isConnected();
                    if (i0 == 0) { block = 37; continue; }
                case 32:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getTarget();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getTarget();
                    if (o0 != o1) { block = 37; continue; }
                case 33:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).reset();
                    block = 37; continue;
                case 34:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).isConnected();
                    if (i2 == 0) { block = 37; continue; }
                case 35:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getTarget();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getTarget();
                    if (o0 != o1) { block = 37; continue; }
                case 36:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).reset();
                case 37:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).reset();
                    return;
            }
        }
    }

    /** resetAnchors()V */
    public static void resetAnchors(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = (o0 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).handlesInternalConstraints();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).reset();
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** resetFinalResolution()V */
    public static void resetFinalResolution(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal = i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalSolvingPass = i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalSolvingPass = i0;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    i1 = ((api.java.util.ArrayList) o1).size();
                case 1:
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mAnchors;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).resetFinalResolution();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** resetSolverVariables(Landroidx/constraintlayout/core/Cache;)V */
    public static void resetSolverVariables(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).resetSolverVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).resetSolverVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).resetSolverVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).resetSolverVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).resetSolverVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenter;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).resetSolverVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterX;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).resetSolverVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterY;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).resetSolverVariable(arg1);
        return;
    }

    /** resetSolvingPassFlag()V */
    public static void resetSolvingPassFlag(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalSolvingPass = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalSolvingPass = i0;
        return;
    }

    /** serialize(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "{\n";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = "left";
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAnchor(arg1, o0, o1);
        o0 = "top";
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAnchor(arg1, o0, o1);
        o0 = "right";
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAnchor(arg1, o0, o1);
        o0 = "bottom";
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAnchor(arg1, o0, o1);
        o0 = "baseline";
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAnchor(arg1, o0, o1);
        o0 = "centerX";
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterX;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAnchor(arg1, o0, o1);
        o0 = "centerY";
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenterY;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAnchor(arg1, o0, o1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCenter;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCircleConstraintAngle);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeCircle(arg1, o0, Float.intBitsToFloat(i1));
        i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
        i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension;
        i1 = 0;
        o1 = null;
        i5 = ((int[]) o0)[i1];
        i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidthOverride;
        i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth;
        i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth;
        i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentWidth);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWeight;
        i10 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        o2 = "width";
        o0 = self;
        o1 = arg1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).serializeSize(o1, o2, i3, i4, i5, i6, i7, i8, Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
        i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
        i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension;
        i1 = 1;
        i5 = ((int[]) o0)[i1];
        i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeightOverride;
        i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight;
        i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight;
        i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentHeight);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWeight;
        i10 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        o2 = "height";
        o0 = self;
        o1 = arg1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).serializeSize(o1, o2, i3, i4, i5, i6, i7, i8, Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio);
        i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide;
        o2 = "dimensionRatio";
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeDimensionRatio(arg1, o2, Float.intBitsToFloat(i0), i1);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent);
        i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.ConstraintWidget.DEFAULT_BIAS);
        o2 = "horizontalBias";
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAttribute(arg1, o2, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent);
        i1 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.widgets.ConstraintWidget.DEFAULT_BIAS);
        o2 = "verticalBias";
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).serializeAttribute(arg1, o2, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        o0 = "}\n";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return arg1;
    }

    /** setBaselineDistance(I)V */
    public static void setBaselineDistance(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance = arg1;
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline = arg1;
                    return;
            }
        }
    }

    /** setCompanionWidget(Ljava/lang/Object;)V */
    public static void setCompanionWidget(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mCompanionWidget = arg1;
        return;
    }

    /** setContainerItemSkip(I)V */
    public static void setContainerItemSkip(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mContainerItemSkip = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mContainerItemSkip = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setDebugName(Ljava/lang/String;)V */
    public static void setDebugName(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDebugName = arg1;
        return;
    }

    /** setDebugSolverName(Landroidx/constraintlayout/core/LinearSystem;Ljava/lang/String;)V */
    public static void setDebugSolverName(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDebugName = arg2;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
        o0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
        o1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o1);
        o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
        o2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o2);
        o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
        o3 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o3);
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        ((api.java.lang.StringBuilder) o4).append(arg2);
        o5 = ".left";
        ((api.java.lang.StringBuilder) o4).append(o5);
        o4 = ((api.java.lang.StringBuilder) o4).$toString();
        ((api.androidx.constraintlayout.core.SolverVariable) o0).setName(o4);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o4 = ".top";
        ((api.java.lang.StringBuilder) o0).append(o4);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.constraintlayout.core.SolverVariable) o1).setName(o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o1 = ".right";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.constraintlayout.core.SolverVariable) o2).setName(o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg2);
        o1 = ".bottom";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.constraintlayout.core.SolverVariable) o3).setName(o0);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
        arg1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = ".baseline";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.constraintlayout.core.SolverVariable) arg1).setName(arg2);
        return;
    }

    /** setDimension(II)V */
    public static void setDimension(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i0;
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg2;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight;
                    if (arg2 >= arg1) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg1;
                case 4:
                    return;
            }
        }
    }

    /** setDimensionRatio(FI)V */
    public static void setDimensionRatio(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide = arg2;
        return;
    }

    /** setDimensionRatio(Ljava/lang/String;)V */
    public static void setDimensionRatio$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 28; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 28; continue;
                case 3:
                    i1 = ((api.java.lang.String) arg1).length();
                    i2 = 44;
                    i2 = ((api.java.lang.String) arg1).indexOf(i2);
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i5 = -1;
                    if (i2 <= 0) { block = 11; continue; }
                case 4:
                    i6 = i1 + -1;
                    if (i2 >= i6) { block = 11; continue; }
                case 5:
                    o6 = ((api.java.lang.String) arg1).substring(i3, i2);
                    o7 = "W";
                    i7 = ((api.java.lang.String) o6).equalsIgnoreCase(o7);
                    if (i7 == 0) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    o3 = "H";
                    i3 = ((api.java.lang.String) o6).equalsIgnoreCase(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i3 = i4;
                    block = 10; continue;
                case 9:
                    i3 = i5;
                case 10:
                    i2 = i2 + i4;
                    i5 = i3;
                    i3 = i2;
                case 11:
                    i2 = 58;
                    i2 = ((api.java.lang.String) arg1).indexOf(i2);
                    if (i2 < 0) { block = 21; continue; }
                case 12:
                    i1 = i1 - i4;
                    if (i2 >= i1) { block = 21; continue; }
                case 13:
                    o1 = ((api.java.lang.String) arg1).substring(i3, i2);
                    i2 = i2 + i4;
                    arg1 = ((api.java.lang.String) arg1).substring(i2);
                    i2 = ((api.java.lang.String) o1).length();
                    if (i2 <= 0) { block = 24; continue; }
                case 14:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i2 <= 0) { block = 24; continue; }
                case 15:
                    try {
                        i1 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(o1));
                        iA1 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg1));
                        i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                        if (i2 <= 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 16:
                    try {
                        i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                        if (i2 <= 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 17:
                    try {
                        if (i5 != i4) { block = 19; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 18:
                    try {
                        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i1));
                        iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                        block = 25; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 19:
                    try {
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(iA1));
                        iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 20:
                    block = 25; continue;
                case 21:
                    arg1 = ((api.java.lang.String) arg1).substring(i3);
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i1 <= 0) { block = 24; continue; }
                case 22:
                    try {
                        iA1 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    block = 25; continue;
                case 24:
                    iA1 = i0;
                case 25:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 27; continue; }
                case 26:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio = Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide = i5;
                case 27:
                    return;
                case 28:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatio = Float.intBitsToFloat(i0);
                    return;
            }
        }
    }

    /** setFinalBaseline(I)V */
    public static void setFinalBaseline(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance;
                    i0 = arg1 - i0;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
                    i1 = i1 + i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = i0;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).setFinalValue(i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(arg1);
                    arg1 = 1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = arg1;
                    return;
            }
        }
    }

    /** setFinalFrame(IIIIII)V */
    public static void setFinalFrame(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setFrame(arg1, arg2, arg3, arg4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setBaselineDistance(arg5);
                    arg1 = 0;
                    oA1 = null;
                    arg2 = 1;
                    if (arg6 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal = arg2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = arg1;
                    block = 7; continue;
                case 2:
                    if (arg6 != arg2) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal = arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = arg2;
                    block = 7; continue;
                case 4:
                    arg3 = 2;
                    if (arg6 != arg3) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal = arg2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = arg2;
                    block = 7; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal = arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = arg1;
                case 7:
                    return;
            }
        }
    }

    /** setFinalHorizontal(II)V */
    public static void setFinalHorizontal(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(arg1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(arg2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = arg1;
                    arg2 = arg2 - arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg2;
                    arg1 = 1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedHorizontal = arg1;
                    return;
            }
        }
    }

    /** setFinalLeft(I)V */
    public static void setFinalLeft(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(arg1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = arg1;
        return;
    }

    /** setFinalTop(I)V */
    public static void setFinalTop(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(arg1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = arg1;
        return;
    }

    /** setFinalVertical(II)V */
    public static void setFinalVertical(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(arg1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).setFinalValue(arg2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = arg1;
                    arg2 = arg2 - arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg2;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline;
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaselineDistance;
                    arg1 = arg1 + i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).setFinalValue(arg1);
                case 4:
                    arg1 = 1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).resolvedVertical = arg1;
                    return;
            }
        }
    }

    /** setFrame(III)V */
    public static void setFrame(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setHorizontalDimension(arg1, arg2);
                    block = 4; continue;
                case 2:
                    i0 = 1;
                    if (arg3 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setVerticalDimension(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** setFrame(IIII)V */
    public static void setFrame$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 - arg1;
                    arg4 = arg4 - arg2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = arg2;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility;
                    arg2 = 8;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i0;
                    return;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    oA2 = ((Object[]) oA1)[i0];
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (oA2 != o0) { block = 5; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
                    if (arg3 >= i1) { block = 5; continue; }
                case 4:
                    arg3 = i1;
                case 5:
                    i1 = 1;
                    oA1 = ((Object[]) oA1)[i1];
                    if (oA1 != o0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
                    if (arg4 >= arg1) { block = 8; continue; }
                case 7:
                    arg4 = arg1;
                case 8:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg4;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight;
                    if (arg4 >= arg1) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg1;
                case 10:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth;
                    if (arg3 >= arg1) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg1;
                case 12:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxWidth;
                    if (arg1 <= 0) { block = 15; continue; }
                case 13:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (oA2 != o0) { block = 15; continue; }
                case 14:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
                    arg1 = api.java.lang.Math.min(arg2, arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg1;
                case 15:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxHeight;
                    if (arg1 <= 0) { block = 18; continue; }
                case 16:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    oA2 = ((Object[]) oA2)[i1];
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (oA2 != o0) { block = 18; continue; }
                case 17:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
                    arg1 = api.java.lang.Math.min(arg2, arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg1;
                case 18:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
                    if (arg3 == arg1) { block = 20; continue; }
                case 19:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidthOverride = arg1;
                case 20:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
                    if (arg4 == arg1) { block = 22; continue; }
                case 21:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeightOverride = arg1;
                case 22:
                    return;
            }
        }
    }

    /** setGoneMargin(Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;I)V */
    public static void setGoneMargin(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 == i0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mGoneMargin = arg2;
                    block = 11; continue;
                case 7:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mGoneMargin = arg2;
                    block = 11; continue;
                case 8:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mGoneMargin = arg2;
                    block = 11; continue;
                case 9:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mGoneMargin = arg2;
                    block = 11; continue;
                case 10:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mGoneMargin = arg2;
                case 11:
                    return;
            }
        }
    }

    /** setHasBaseline(Z)V */
    public static void setHasBaseline(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).hasBaseline = arg1;
        return;
    }

    /** setHeight(I)V */
    public static void setHeight(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i0;
                case 2:
                    return;
            }
        }
    }

    /** setHeightWrapContent(Z)V */
    public static void setHeightWrapContent(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsHeightWrapContent = arg1;
        return;
    }

    /** setHorizontalBiasPercent(F)V */
    public static void setHorizontalBiasPercent(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalBiasPercent = Float.intBitsToFloat(bits1);
        return;
    }

    /** setHorizontalChainStyle(I)V */
    public static void setHorizontalChainStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHorizontalChainStyle = arg1;
        return;
    }

    /** setHorizontalDimension(II)V */
    public static void setHorizontalDimension(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = arg1;
                    arg2 = arg2 - arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg2;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth;
                    if (arg2 >= arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setHorizontalDimensionBehaviour(Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;)V */
    public static void setHorizontalDimensionBehaviour(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
        i1 = 0;
        o1 = null;
        ((Object[]) o0)[i1] = arg1;
        return;
    }

    /** setHorizontalMatchStyle(IIIF)V */
    public static void setHorizontalMatchStyle(Object self, int arg1, int arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth = arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth = arg2;
                    arg2 = 0x7fffffff;
                    if (arg3 != arg2) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxWidth = arg3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentWidth = Float.intBitsToFloat(bits4);
                    arg2 = 0;
                    oA2 = null;
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg2));
                    if (arg2 <= 0) { block = 6; continue; }
                case 3:
                    arg2 = 0x3f800000;
                    arg2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg2));
                    if (arg2 >= 0) { block = 6; continue; }
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = 2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultWidth = arg1;
                case 6:
                    return;
            }
        }
    }

    /** setHorizontalWeight(F)V */
    public static void setHorizontalWeight(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWeight;
        i1 = 0;
        o1 = null;
        ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
        return;
    }

    /** setInBarrier(IZ)V */
    public static void setInBarrier(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsInBarrier;
        ((byte[]) o0)[arg1] = (byte) arg2;
        return;
    }

    /** setInPlaceholder(Z)V */
    public static void setInPlaceholder(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).inPlaceholder = arg1;
        return;
    }

    /** setInVirtualLayout(Z)V */
    public static void setInVirtualLayout(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mInVirtualLayout = arg1;
        return;
    }

    /** setLastMeasureSpec(II)V */
    public static void setLastMeasureSpec(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLastHorizontalMeasureSpec = arg1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLastVerticalMeasureSpec = arg2;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setMeasureRequested(arg1);
        return;
    }

    /** setLength(II)V */
    public static void setLength(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setWidth(arg1);
                    block = 4; continue;
                case 2:
                    i0 = 1;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setHeight(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setMaxHeight(I)V */
    public static void setMaxHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension;
        i1 = 1;
        ((int[]) o0)[i1] = arg1;
        return;
    }

    /** setMaxWidth(I)V */
    public static void setMaxWidth(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMaxDimension;
        i1 = 0;
        o1 = null;
        ((int[]) o0)[i1] = arg1;
        return;
    }

    /** setMeasureRequested(Z)V */
    public static void setMeasureRequested(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMeasureRequested = arg1;
        return;
    }

    /** setMinHeight(I)V */
    public static void setMinHeight(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight = arg1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setMinWidth(I)V */
    public static void setMinWidth(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth = arg1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setOffset(II)V */
    public static void setOffset(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetX = arg1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mOffsetY = arg2;
        return;
    }

    /** setOrigin(II)V */
    public static void setOrigin(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = arg1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = arg2;
        return;
    }

    /** setParent(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void setParent(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent = arg1;
        return;
    }

    /** setRelativePositioning(II)V */
    public static void setRelativePositioning(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelX = arg1;
                    block = 4; continue;
                case 2:
                    i0 = 1;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRelY = arg1;
                case 4:
                    return;
            }
        }
    }

    /** setType(Ljava/lang/String;)V */
    public static void setType(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mType = arg1;
        return;
    }

    /** setVerticalBiasPercent(F)V */
    public static void setVerticalBiasPercent(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalBiasPercent = Float.intBitsToFloat(bits1);
        return;
    }

    /** setVerticalChainStyle(I)V */
    public static void setVerticalChainStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVerticalChainStyle = arg1;
        return;
    }

    /** setVerticalDimension(II)V */
    public static void setVerticalDimension(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = arg1;
                    arg2 = arg2 - arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg2;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight;
                    if (arg2 >= arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setVerticalDimensionBehaviour(Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;)V */
    public static void setVerticalDimensionBehaviour(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
        i1 = 1;
        ((Object[]) o0)[i1] = arg1;
        return;
    }

    /** setVerticalMatchStyle(IIIF)V */
    public static void setVerticalMatchStyle(Object self, int arg1, int arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight = arg1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight = arg2;
                    arg2 = 0x7fffffff;
                    if (arg3 != arg2) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMaxHeight = arg3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintPercentHeight = Float.intBitsToFloat(bits4);
                    arg2 = 0;
                    oA2 = null;
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg2));
                    if (arg2 <= 0) { block = 6; continue; }
                case 3:
                    arg2 = 0x3f800000;
                    arg2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg2));
                    if (arg2 >= 0) { block = 6; continue; }
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = 2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintDefaultHeight = arg1;
                case 6:
                    return;
            }
        }
    }

    /** setVerticalWeight(F)V */
    public static void setVerticalWeight(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWeight;
        i1 = 1;
        ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility = arg1;
        return;
    }

    /** setWidth(I)V */
    public static void setWidth(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i0;
                case 2:
                    return;
            }
        }
    }

    /** setWidthWrapContent(Z)V */
    public static void setWidthWrapContent(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mIsWidthWrapContent = arg1;
        return;
    }

    /** setWrapBehaviorInParent(I)V */
    public static void setWrapBehaviorInParent(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = 3;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWrapBehaviorInParent = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setX(I)V */
    public static void setX(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = arg1;
        return;
    }

    /** setY(I)V */
    public static void setY(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = arg1;
        return;
    }

    /** setupDimensionRatio(ZZZZ)V */
    public static void setupDimensionRatio(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide;
                    arg2 = 0x3f800000;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = -1;
                    if (arg1 != i2) { block = 8; continue; }
                case 1:
                    if (arg3 == 0) { block = 4; continue; }
                case 2:
                    if (arg4 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i0;
                    block = 8; continue;
                case 4:
                    if (arg3 != 0) { block = 8; continue; }
                case 5:
                    if (arg4 == 0) { block = 8; continue; }
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDimensionRatioSide;
                    if (arg1 != i2) { block = 8; continue; }
                case 7:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg1));
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio = Float.intBitsToFloat(arg1);
                case 8:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide;
                    if (arg1 != 0) { block = 12; continue; }
                case 9:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 != 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i1;
                    block = 16; continue;
                case 12:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide;
                    if (arg1 != i1) { block = 16; continue; }
                case 13:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 != 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i0;
                case 16:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide;
                    if (arg1 != i2) { block = 27; continue; }
                case 17:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 21; continue; }
                case 18:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 21; continue; }
                case 19:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 21; continue; }
                case 20:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 != 0) { block = 27; continue; }
                case 21:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 24; continue; }
                case 22:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 24; continue; }
                case 23:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i0;
                    block = 27; continue;
                case 24:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 27; continue; }
                case 25:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA1).isConnected();
                    if (arg1 == 0) { block = 27; continue; }
                case 26:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg1));
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio = Float.intBitsToFloat(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i1;
                case 27:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide;
                    if (arg1 != i2) { block = 34; continue; }
                case 28:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinWidth;
                    if (arg1 <= 0) { block = 31; continue; }
                case 29:
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight;
                    if (arg3 != 0) { block = 31; continue; }
                case 30:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i0;
                    block = 34; continue;
                case 31:
                    if (arg1 != 0) { block = 34; continue; }
                case 32:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMatchConstraintMinHeight;
                    if (arg1 <= 0) { block = 34; continue; }
                case 33:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg1));
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatio = Float.intBitsToFloat(arg2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mResolvedDimensionRatioSide = i1;
                case 34:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mType;
                    o2 = "";
                    o3 = " ";
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = "type: ";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mType;
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDebugName;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "id: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mDebugName;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o1).$toString();
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = "(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ") - (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " x ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** updateFromRuns(ZZ)V */
    public static void updateFromRuns(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalRun;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).isResolved();
                    arg1 = arg1 & i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalRun;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).isResolved();
                    arg2 = arg2 & i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).start;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).value;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).end;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    i4 = i0 - i1;
                    i5 = i2 - i3;
                    i6 = 0;
                    o6 = null;
                    if (i4 < 0) { block = 10; continue; }
                case 1:
                    if (i5 < 0) { block = 10; continue; }
                case 2:
                    i4 = -2147483648;
                    if (i1 == i4) { block = 10; continue; }
                case 3:
                    i5 = 0x7fffffff;
                    if (i1 == i5) { block = 10; continue; }
                case 4:
                    if (i3 == i4) { block = 10; continue; }
                case 5:
                    if (i3 == i5) { block = 10; continue; }
                case 6:
                    if (i0 == i4) { block = 10; continue; }
                case 7:
                    if (i0 == i5) { block = 10; continue; }
                case 8:
                    if (i2 == i4) { block = 10; continue; }
                case 9:
                    if (i2 != i5) { block = 11; continue; }
                case 10:
                    i0 = i6;
                    i1 = i0;
                    i2 = i1;
                    i3 = i2;
                case 11:
                    i0 = i0 - i1;
                    i2 = i2 - i3;
                    if (arg1 == 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX = i1;
                case 13:
                    if (arg2 == 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY = i3;
                case 15:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mVisibility;
                    i3 = 8;
                    if (i1 != i3) { block = 17; continue; }
                case 16:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i6;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i6;
                    return;
                case 17:
                    if (arg1 == 0) { block = 23; continue; }
                case 18:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    oA1 = ((Object[]) oA1)[i6];
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (oA1 != o1) { block = 21; continue; }
                case 19:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth;
                    if (i0 >= arg1) { block = 21; continue; }
                case 20:
                    i0 = arg1;
                case 21:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = i0;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinWidth;
                    if (i0 >= arg1) { block = 23; continue; }
                case 22:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mWidth = arg1;
                case 23:
                    if (arg2 == 0) { block = 29; continue; }
                case 24:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListDimensionBehaviors;
                    arg2 = 1;
                    oA1 = ((Object[]) oA1)[arg2];
                    oA2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (oA1 != oA2) { block = 27; continue; }
                case 25:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight;
                    if (i2 >= arg1) { block = 27; continue; }
                case 26:
                    i2 = arg1;
                case 27:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = i2;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mMinHeight;
                    if (i2 >= arg1) { block = 29; continue; }
                case 28:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mHeight = arg1;
                case 29:
                    return;
            }
        }
    }

    /** updateFromSolver(Landroidx/constraintlayout/core/LinearSystem;Z)V */
    public static void updateFromSolver(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(o0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(o1);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(o2);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    iA1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(o3);
                    if (arg2 == 0) { block = 5; continue; }
                case 1:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).horizontalRun;
                    if (o3 == null) { block = 5; continue; }
                case 2:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).start;
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).resolved;
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).end;
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).resolved;
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).value;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).value;
                case 5:
                    if (arg2 == 0) { block = 10; continue; }
                case 6:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).verticalRun;
                    if (oA2 == null) { block = 10; continue; }
                case 7:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA2).start;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).resolved;
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA2).end;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA2).resolved;
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).value;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA2).value;
                case 10:
                    arg2 = i2 - i0;
                    i3 = iA1 - i1;
                    if (arg2 < 0) { block = 20; continue; }
                case 11:
                    if (i3 < 0) { block = 20; continue; }
                case 12:
                    arg2 = -2147483648;
                    if (i0 == arg2) { block = 20; continue; }
                case 13:
                    i3 = 0x7fffffff;
                    if (i0 == i3) { block = 20; continue; }
                case 14:
                    if (i1 == arg2) { block = 20; continue; }
                case 15:
                    if (i1 == i3) { block = 20; continue; }
                case 16:
                    if (i2 == arg2) { block = 20; continue; }
                case 17:
                    if (i2 == i3) { block = 20; continue; }
                case 18:
                    if (iA1 == arg2) { block = 20; continue; }
                case 19:
                    if (iA1 != i3) { block = 21; continue; }
                case 20:
                    i0 = 0;
                    o0 = null;
                    iA1 = i0;
                    i1 = iA1;
                    i2 = i1;
                case 21:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setFrame(i0, i1, i2, iA1);
                    return;
            }
        }
    }
}
