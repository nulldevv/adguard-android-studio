package lowered.androidx.constraintlayout.core.widgets;

/** ConstraintWidgetContainer.java (androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) */
public final class ConstraintWidgetContainer {
    public static final boolean DEBUG = false;
    public static final boolean DEBUG_GRAPH = false;
    public static final boolean DEBUG_LAYOUT = false;
    public static final int MAX_ITERATIONS = 8;
    public static int myCounter;
    /** Ljava/lang/ref/WeakReference; */
    public Object horizontalWrapMax;
    /** Ljava/lang/ref/WeakReference; */
    public Object horizontalWrapMin;
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure; */
    public Object mBasicMeasureSolver;
    public int mDebugSolverPassCount;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyGraph; */
    public Object mDependencyGraph;
    public boolean mGroupsWrapOptimized;
    public boolean mHeightMeasuredTooSmall;
    /** [Landroidx/constraintlayout/core/widgets/ChainHead; */
    public Object[] mHorizontalChainsArray;
    public int mHorizontalChainsSize;
    public boolean mHorizontalWrapOptimized;
    public boolean mIsRtl;
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure; */
    public Object mMeasure;
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer; */
    public Object mMeasurer;
    /** Landroidx/constraintlayout/core/Metrics; */
    public Object mMetrics;
    public int mOptimizationLevel;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public boolean mSkipSolver;
    /** Landroidx/constraintlayout/core/LinearSystem; */
    public Object mSystem;
    /** [Landroidx/constraintlayout/core/widgets/ChainHead; */
    public Object[] mVerticalChainsArray;
    public int mVerticalChainsSize;
    public boolean mVerticalWrapOptimized;
    public boolean mWidthMeasuredTooSmall;
    public int mWrapFixedHeight;
    public int mWrapFixedWidth;
    public int pass;
    /** Ljava/lang/ref/WeakReference; */
    public Object verticalWrapMax;
    /** Ljava/lang/ref/WeakReference; */
    public Object verticalWrapMin;
    /** Ljava/util/HashSet; */
    public Object widgetsToAdd;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).$init();
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mBasicMeasureSolver = o0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasurer = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mIsRtl = i1;
        o2 = api.androidx.constraintlayout.core.LinearSystem.$allocate();
        ((api.androidx.constraintlayout.core.LinearSystem) o2).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize = i1;
        i2 = 4;
        o3 = new api.androidx.constraintlayout.core.widgets.ChainHead[i2];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsArray = o3;
        o2 = new api.androidx.constraintlayout.core.widgets.ChainHead[i2];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsArray = o2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mGroupsWrapOptimized = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalWrapOptimized = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalWrapOptimized = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWrapFixedWidth = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWrapFixedHeight = i1;
        i2 = 257;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mOptimizationLevel = i2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSkipSolver = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWidthMeasuredTooSmall = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHeightMeasuredTooSmall = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDebugSolverPassCount = i1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMin = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMin = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMax = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMax = o0;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd = o0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasure = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).$init(arg1, arg2);
        oA1 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) oA1).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mBasicMeasureSolver = oA1;
        oA1 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) oA1).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph = oA1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasurer = oA1;
        arg2 = 0;
        oA2 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mIsRtl = arg2;
        o0 = api.androidx.constraintlayout.core.LinearSystem.$allocate();
        ((api.androidx.constraintlayout.core.LinearSystem) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize = arg2;
        i0 = 4;
        o1 = new api.androidx.constraintlayout.core.widgets.ChainHead[i0];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsArray = o1;
        o0 = new api.androidx.constraintlayout.core.widgets.ChainHead[i0];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsArray = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mGroupsWrapOptimized = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalWrapOptimized = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalWrapOptimized = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWrapFixedWidth = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWrapFixedHeight = arg2;
        i0 = 257;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mOptimizationLevel = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSkipSolver = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWidthMeasuredTooSmall = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHeightMeasuredTooSmall = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDebugSolverPassCount = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMin = oA1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMin = oA1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMax = oA1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMax = oA1;
        oA1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) oA1).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd = oA1;
        oA1 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) oA1).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasure = oA1;
        return;
    }

    /** <init>(IIII)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null, oA4 = null;
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).$init(arg1, arg2, arg3, arg4);
        oA1 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) oA1).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mBasicMeasureSolver = oA1;
        oA1 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) oA1).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph = oA1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasurer = oA1;
        arg2 = 0;
        oA2 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mIsRtl = arg2;
        oA3 = api.androidx.constraintlayout.core.LinearSystem.$allocate();
        ((api.androidx.constraintlayout.core.LinearSystem) oA3).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem = oA3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize = arg2;
        arg3 = 4;
        oA4 = new api.androidx.constraintlayout.core.widgets.ChainHead[arg3];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsArray = oA4;
        oA3 = new api.androidx.constraintlayout.core.widgets.ChainHead[arg3];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsArray = oA3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mGroupsWrapOptimized = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalWrapOptimized = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalWrapOptimized = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWrapFixedWidth = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWrapFixedHeight = arg2;
        arg3 = 257;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mOptimizationLevel = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSkipSolver = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWidthMeasuredTooSmall = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHeightMeasuredTooSmall = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDebugSolverPassCount = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMin = oA1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMin = oA1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMax = oA1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMax = oA1;
        oA1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) oA1).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd = oA1;
        oA1 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) oA1).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasure = oA1;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).$init(arg2, arg3);
        oA2 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) oA2).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mBasicMeasureSolver = oA2;
        oA2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) oA2).$init(self);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph = oA2;
        arg2 = 0;
        oA2 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasurer = oA2;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mIsRtl = arg3;
        o0 = api.androidx.constraintlayout.core.LinearSystem.$allocate();
        ((api.androidx.constraintlayout.core.LinearSystem) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize = arg3;
        i0 = 4;
        o1 = new api.androidx.constraintlayout.core.widgets.ChainHead[i0];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsArray = o1;
        o0 = new api.androidx.constraintlayout.core.widgets.ChainHead[i0];
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsArray = o0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mGroupsWrapOptimized = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalWrapOptimized = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalWrapOptimized = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWrapFixedWidth = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWrapFixedHeight = arg3;
        i0 = 257;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mOptimizationLevel = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSkipSolver = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWidthMeasuredTooSmall = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHeightMeasuredTooSmall = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDebugSolverPassCount = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMin = oA2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMin = oA2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMax = oA2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMax = oA2;
        oA2 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) oA2).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd = oA2;
        oA2 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) oA2).$init();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasure = oA2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setDebugName(arg1);
        return;
    }

    /** addHorizontalChain(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void addHorizontalChain(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize;
                    i0 = i0 + 1;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsArray;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o1, i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ChainHead[].class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsArray = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsArray;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize;
                    o2 = api.androidx.constraintlayout.core.widgets.ChainHead.$allocate();
                    i3 = 0;
                    o3 = null;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).isRtl();
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) o2).$init(arg1, i3, i4);
                    ((Object[]) o0)[i1] = o2;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize;
                    iA1 = iA1 + 1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize = iA1;
                    return;
            }
        }
    }

    /** addMaxWrap(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void addMaxWrap(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem;
        arg1 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem;
        i1 = 0;
        o1 = null;
        i2 = 5;
        ((api.androidx.constraintlayout.core.LinearSystem) o0).addGreaterThan(arg2, arg1, i1, i2);
        return;
    }

    /** addMinWrap(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void addMinWrap(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem;
        arg1 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem;
        i1 = 0;
        o1 = null;
        i2 = 5;
        ((api.androidx.constraintlayout.core.LinearSystem) o0).addGreaterThan(arg1, arg2, i1, i2);
        return;
    }

    /** addVerticalChain(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void addVerticalChain(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize;
                    i1 = 1;
                    i0 = i0 + i1;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsArray;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 < i3) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o2);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o2, i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ChainHead[].class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsArray = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsArray;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize;
                    o3 = api.androidx.constraintlayout.core.widgets.ChainHead.$allocate();
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).isRtl();
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) o3).$init(arg1, i1, i4);
                    ((Object[]) o0)[i2] = o3;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize;
                    iA1 = iA1 + i1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize = iA1;
                    return;
            }
        }
    }

    /** measure(ILandroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure;I)Z */
    public static int measure(int arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA0 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = 0;
                    oA0 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getVisibility();
                    i1 = 8;
                    if (i0 == i1) { block = 59; continue; }
                case 3:
                    i0 = (arg2 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i0 != 0) { block = 59; continue; }
                case 4:
                    i0 = (arg2 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 59; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHorizontalDimensionBehaviour();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior = o0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getVerticalDimensionBehaviour();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior = o0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalDimension = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalDimension = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredNeedsSolverPass = arg1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measureStrategy = arg5;
                    oA4 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior;
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    i1 = 1;
                    if (oA4 != o0) { block = 8; continue; }
                case 7:
                    arg5 = i1;
                    block = 9; continue;
                case 8:
                    arg5 = arg1;
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior;
                    if (o2 != o0) { block = 11; continue; }
                case 10:
                    i0 = i1;
                    block = 12; continue;
                case 11:
                    i0 = arg1;
                case 12:
                    i2 = 0;
                    o2 = null;
                    if (arg5 == 0) { block = 15; continue; }
                case 13:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mDimensionRatio);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    if (i3 <= 0) { block = 15; continue; }
                case 14:
                    i3 = i1;
                    block = 16; continue;
                case 15:
                    i3 = arg1;
                case 16:
                    if (i0 == 0) { block = 19; continue; }
                case 17:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mDimensionRatio);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i2));
                    if (i2 <= 0) { block = 19; continue; }
                case 18:
                    i2 = i1;
                    block = 20; continue;
                case 19:
                    i2 = arg1;
                case 20:
                    if (arg5 == 0) { block = 28; continue; }
                case 21:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).hasDanglingDimension(arg1);
                    if (i4 == 0) { block = 28; continue; }
                case 22:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mMatchConstraintDefaultWidth;
                    if (i4 != 0) { block = 28; continue; }
                case 23:
                    if (i3 != 0) { block = 28; continue; }
                case 24:
                    oA4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior = oA4;
                    if (i0 == 0) { block = 27; continue; }
                case 25:
                    arg5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mMatchConstraintDefaultHeight;
                    if (arg5 != 0) { block = 27; continue; }
                case 26:
                    oA4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior = oA4;
                case 27:
                    arg5 = arg1;
                case 28:
                    if (i0 == 0) { block = 36; continue; }
                case 29:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).hasDanglingDimension(i1);
                    if (i4 == 0) { block = 36; continue; }
                case 30:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mMatchConstraintDefaultHeight;
                    if (i4 != 0) { block = 36; continue; }
                case 31:
                    if (i2 != 0) { block = 36; continue; }
                case 32:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior = o0;
                    if (arg5 == 0) { block = 35; continue; }
                case 33:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mMatchConstraintDefaultWidth;
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior = o0;
                case 35:
                    i0 = arg1;
                case 36:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).isResolvedHorizontally();
                    if (i4 == 0) { block = 38; continue; }
                case 37:
                    oA4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior = oA4;
                    arg5 = arg1;
                case 38:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).isResolvedVertically();
                    if (i4 == 0) { block = 40; continue; }
                case 39:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior = o0;
                    i0 = arg1;
                case 40:
                    i4 = 4;
                    if (i3 == 0) { block = 48; continue; }
                case 41:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mResolvedMatchConstraintDefault;
                    arg1 = ((int[]) o3)[arg1];
                    if (arg1 != i4) { block = 43; continue; }
                case 42:
                    oA0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior = oA0;
                    block = 48; continue;
                case 43:
                    if (i0 != 0) { block = 48; continue; }
                case 44:
                    oA0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior;
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (oA0 != o0) { block = 46; continue; }
                case 45:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalDimension;
                    block = 47; continue;
                case 46:
                    oA0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior = oA0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer) arg3).measure(arg2, arg4);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredHeight;
                case 47:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior = o0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getDimensionRatio());
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(arg1));
                    arg1 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalDimension = arg1;
                case 48:
                    if (i2 == 0) { block = 58; continue; }
                case 49:
                    oA0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mResolvedMatchConstraintDefault;
                    arg1 = ((int[]) oA0)[i1];
                    if (arg1 != i4) { block = 51; continue; }
                case 50:
                    oA0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior = oA0;
                    block = 58; continue;
                case 51:
                    if (arg5 != 0) { block = 58; continue; }
                case 52:
                    oA0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalBehavior;
                    oA4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (oA0 != oA4) { block = 54; continue; }
                case 53:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).horizontalDimension;
                    block = 55; continue;
                case 54:
                    oA0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior = oA0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer) arg3).measure(arg2, arg4);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredWidth;
                case 55:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalBehavior = oA4;
                    arg5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getDimensionRatioSide();
                    i0 = -1;
                    if (arg5 != i0) { block = 57; continue; }
                case 56:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getDimensionRatio());
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(arg5));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalDimension = arg1;
                    block = 58; continue;
                case 57:
                    arg5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getDimensionRatio());
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg5 = Float.floatToRawIntBits(Float.intBitsToFloat(arg5) * Float.intBitsToFloat(arg1));
                    arg1 = (int) Float.intBitsToFloat(arg5);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).verticalDimension = arg1;
                case 58:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer) arg3).measure(arg2, arg4);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setWidth(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHeight(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredHasBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHasBaseline(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setBaselineDistance(arg1);
                    arg1 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measureStrategy = arg1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredNeedsSolverPass;
                    return arg1;
                case 59:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredWidth = arg1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg4).measuredHeight = arg1;
                    return arg1;
            }
        }
    }

    /** resetChains()V */
    public static void resetChains(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize = i0;
        return;
    }

    /** addChain(Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)V */
    public static void addChain(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).addHorizontalChain(arg1);
                    block = 4; continue;
                case 2:
                    i0 = 1;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).addVerticalChain(arg1);
                case 4:
                    return;
            }
        }
    }

    /** addChildrenToSolver(Landroidx/constraintlayout/core/LinearSystem;)Z */
    public static int addChildrenToSolver(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).optimizeFor(i0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).addToSolver(arg1, i0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    i5 = 1;
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    o6 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o6 = ((api.java.util.ArrayList) o6).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setInBarrier(i2, i2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setInBarrier(i5, i2);
                    i6 = (o6 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i6 == 0) { block = 4; continue; }
                case 3:
                    i4 = i5;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    if (i4 == 0) { block = 11; continue; }
                case 6:
                    i3 = i2;
                case 7:
                    if (i3 >= i1) { block = 11; continue; }
                case 8:
                    o4 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i6 = (o4 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i6 == 0) { block = 10; continue; }
                case 9:
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    ((api.androidx.constraintlayout.core.widgets.Barrier) o4).markWidgets();
                case 10:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 11:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    ((api.java.util.HashSet) o3).clear();
                    i3 = i2;
                case 12:
                    if (i3 >= i1) { block = 18; continue; }
                case 13:
                    o4 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).addFirst();
                    if (i6 == 0) { block = 17; continue; }
                case 14:
                    i6 = (o4 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    ((api.java.util.HashSet) o6).add(o4);
                    block = 17; continue;
                case 16:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).addToSolver(arg1, i0);
                case 17:
                    i3 = i3 + 1;
                    block = 12; continue;
                case 18:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    i3 = ((api.java.util.HashSet) o3).size();
                    if (i3 <= 0) { block = 28; continue; }
                case 19:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    i3 = ((api.java.util.HashSet) o3).size();
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 20:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 23; continue; }
                case 21:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.VirtualLayout.class);
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    i7 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o6).contains(o7);
                    if (i7 == 0) { block = 20; continue; }
                case 22:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).addToSolver(arg1, i0);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    ((api.java.util.HashSet) o4).remove(o6);
                case 23:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    i4 = ((api.java.util.HashSet) o4).size();
                    if (i3 != i4) { block = 18; continue; }
                case 24:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    o3 = ((api.java.util.HashSet) o3).iterator();
                case 25:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 27; continue; }
                case 26:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).addToSolver(arg1, i0);
                    block = 25; continue;
                case 27:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).widgetsToAdd;
                    ((api.java.util.HashSet) o3).clear();
                    block = 18; continue;
                case 28:
                    i3 = api.androidx.constraintlayout.core.LinearSystem.USE_DEPENDENCY_ORDERING;
                    if (i3 == 0) { block = 40; continue; }
                case 29:
                    o3 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o3).$init();
                    i4 = i2;
                case 30:
                    if (i4 >= i1) { block = 34; continue; }
                case 31:
                    o6 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o6 = ((api.java.util.ArrayList) o6).get(i4);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).addFirst();
                    if (i7 != 0) { block = 33; continue; }
                case 32:
                    ((api.java.util.HashSet) o3).add(o6);
                case 33:
                    i4 = i4 + 1;
                    block = 30; continue;
                case 34:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHorizontalDimensionBehaviour();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o1 != o4) { block = 36; continue; }
                case 35:
                    i10 = i2;
                    block = 37; continue;
                case 36:
                    i10 = i5;
                case 37:
                    i11 = 0;
                    o11 = null;
                    o6 = self;
                    o7 = self;
                    o8 = arg1;
                    o9 = o3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).addChildrenToSolverByDependency(o7, o8, o9, i10, i11);
                    o1 = ((api.java.util.HashSet) o3).iterator();
                case 38:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 54; continue; }
                case 39:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    api.androidx.constraintlayout.core.widgets.Optimizer.checkMatchParent(self, arg1, o3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).addToSolver(arg1, i0);
                    block = 38; continue;
                case 40:
                    i3 = i2;
                case 41:
                    if (i3 >= i1) { block = 54; continue; }
                case 42:
                    o4 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i6 = (o4 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i6 == 0) { block = 51; continue; }
                case 43:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mListDimensionBehaviors;
                    o7 = ((Object[]) o6)[i2];
                    o6 = ((Object[]) o6)[i5];
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o7 != o8) { block = 45; continue; }
                case 44:
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setHorizontalDimensionBehaviour(o9);
                case 45:
                    if (o6 != o8) { block = 47; continue; }
                case 46:
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setVerticalDimensionBehaviour(o9);
                case 47:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).addToSolver(arg1, i0);
                    if (o7 != o8) { block = 49; continue; }
                case 48:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setHorizontalDimensionBehaviour(o7);
                case 49:
                    if (o6 != o8) { block = 53; continue; }
                case 50:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setVerticalDimensionBehaviour(o6);
                    block = 53; continue;
                case 51:
                    api.androidx.constraintlayout.core.widgets.Optimizer.checkMatchParent(self, arg1, o4);
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).addFirst();
                    if (i6 != 0) { block = 53; continue; }
                case 52:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).addToSolver(arg1, i0);
                case 53:
                    i3 = i3 + 1;
                    block = 41; continue;
                case 54:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHorizontalChainsSize;
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 56; continue; }
                case 55:
                    api.androidx.constraintlayout.core.widgets.Chain.applyChainConstraints(self, arg1, o1, i2);
                case 56:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mVerticalChainsSize;
                    if (i0 <= 0) { block = 58; continue; }
                case 57:
                    api.androidx.constraintlayout.core.widgets.Chain.applyChainConstraints(self, arg1, o1, i5);
                case 58:
                    return i5;
            }
        }
    }

    /** addHorizontalWrapMaxVariable(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)V */
    public static void addHorizontalWrapMaxVariable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMax;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getFinalValue();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMax;
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getFinalValue();
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMax = o0;
                case 4:
                    return;
            }
        }
    }

    /** addHorizontalWrapMinVariable(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)V */
    public static void addHorizontalWrapMinVariable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMin;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getFinalValue();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMin;
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getFinalValue();
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).horizontalWrapMin = o0;
                case 4:
                    return;
            }
        }
    }

    /** addVerticalWrapMaxVariable(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)V */
    public static void addVerticalWrapMaxVariable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMax;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getFinalValue();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMax;
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getFinalValue();
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMax = o0;
                case 4:
                    return;
            }
        }
    }

    /** addVerticalWrapMinVariable(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)V */
    public static void addVerticalWrapMinVariable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMin;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getFinalValue();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMin;
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getFinalValue();
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).verticalWrapMin = o0;
                case 4:
                    return;
            }
        }
    }

    /** defineTerminalWidgets()V */
    public static void defineTerminalWidgets(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHorizontalDimensionBehaviour();
        o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getVerticalDimensionBehaviour();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).defineTerminalWidgets(o1, o2);
        return;
    }

    /** directMeasure(Z)Z */
    public static int directMeasure(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph;
        arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).directMeasure(arg1);
        return arg1;
    }

    /** directMeasureSetup(Z)Z */
    public static int directMeasureSetup(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph;
        arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).directMeasureSetup(arg1);
        return arg1;
    }

    /** directMeasureWithOrientation(ZI)Z */
    public static int directMeasureWithOrientation(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph;
        arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).directMeasureWithOrientation(arg1, arg2);
        return arg1;
    }

    /** fillMetrics(Landroidx/constraintlayout/core/Metrics;)V */
    public static void fillMetrics(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMetrics = arg1;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem;
        ((api.androidx.constraintlayout.core.LinearSystem) o0).fillMetrics(arg1);
        return;
    }

    /** getHorizontalGuidelines()Ljava/util/ArrayList; */
    public static Object getHorizontalGuidelines(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i4 = (o3 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i4 = ((api.androidx.constraintlayout.core.widgets.Guideline) o3).getOrientation();
                    if (i4 != 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.ArrayList) o0).add(o3);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** getMeasurer()Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer; */
    public static Object getMeasurer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasurer;
        return o0;
    }

    /** getOptimizationLevel()I */
    public static int getOptimizationLevel(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mOptimizationLevel;
        return i0;
    }

    /** getSystem()Landroidx/constraintlayout/core/LinearSystem; */
    public static Object getSystem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem;
        return o0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = "ConstraintLayout";
        return o0;
    }

    /** getVerticalGuidelines()Ljava/util/ArrayList; */
    public static Object getVerticalGuidelines(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i4 = (o3 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i4 = ((api.androidx.constraintlayout.core.widgets.Guideline) o3).getOrientation();
                    i5 = 1;
                    if (i4 != i5) { block = 5; continue; }
                case 4:
                    ((api.java.util.ArrayList) o0).add(o3);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** handlesInternalConstraints()Z */
    public static int handlesInternalConstraints(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** invalidateGraph()V */
    public static void invalidateGraph(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).invalidateGraph();
        return;
    }

    /** invalidateMeasures()V */
    public static void invalidateMeasures(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).invalidateMeasures();
        return;
    }

    /** isHeightMeasuredTooSmall()Z */
    public static int isHeightMeasuredTooSmall(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mHeightMeasuredTooSmall;
        return i0;
    }

    /** isRtl()Z */
    public static int isRtl(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mIsRtl;
        return i0;
    }

    /** isWidthMeasuredTooSmall()Z */
    public static int isWidthMeasuredTooSmall(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mWidthMeasuredTooSmall;
        return i0;
    }

    /** layout()V */
    public static void layout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l9 = 0L, l11 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mX = i2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mY = i2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mWidthMeasuredTooSmall = i2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mHeightMeasuredTooSmall = i2;
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    i3 = ((api.java.util.ArrayList) o0).size();
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getWidth();
                    i0 = api.java.lang.Math.max(i2, i0);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHeight();
                    i4 = api.java.lang.Math.max(i2, i4);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    i6 = 1;
                    o7 = ((Object[]) o5)[i6];
                    o5 = ((Object[]) o5)[i2];
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mMetrics;
                    if (o8 == null) { block = 2; continue; }
                case 1:
                    l9 = ((api.androidx.constraintlayout.core.Metrics) o8).layouts;
                    l11 = 1L;
                    l9 = l9 + l11;
                    ((api.androidx.constraintlayout.core.Metrics) o8).layouts = l9;
                case 2:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).pass;
                    if (i8 != 0) { block = 18; continue; }
                case 3:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mOptimizationLevel;
                    i8 = api.androidx.constraintlayout.core.widgets.Optimizer.enabled(i8, i6);
                    if (i8 == 0) { block = 18; continue; }
                case 4:
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).getMeasurer();
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solvingPass(o1, o8);
                    i8 = i2;
                case 5:
                    if (i8 >= i3) { block = 18; continue; }
                case 6:
                    o9 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    o9 = ((api.java.util.ArrayList) o9).get(i8);
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).isMeasureRequested();
                    if (i10 == 0) { block = 17; continue; }
                case 7:
                    i10 = (o9 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i10 != 0) { block = 17; continue; }
                case 8:
                    i10 = (o9 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i10 != 0) { block = 17; continue; }
                case 9:
                    i10 = (o9 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i10 != 0) { block = 17; continue; }
                case 10:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).isInVirtualLayout();
                    if (i10 != 0) { block = 17; continue; }
                case 11:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).getDimensionBehaviour(i2);
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).getDimensionBehaviour(i6);
                    o12 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o10 != o12) { block = 16; continue; }
                case 12:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mMatchConstraintDefaultWidth;
                    if (i10 == i6) { block = 16; continue; }
                case 13:
                    if (o11 != o12) { block = 16; continue; }
                case 14:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).mMatchConstraintDefaultHeight;
                    if (i10 == i6) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o10 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o10).$init();
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mMeasurer;
                    i12 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i2, o9, o11, o10, i12);
                case 17:
                    i8 = i8 + 1;
                    block = 5; continue;
                case 18:
                    i8 = 2;
                    if (i3 <= i8) { block = 34; continue; }
                case 19:
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o5 == o9) { block = 21; continue; }
                case 20:
                    if (o7 != o9) { block = 34; continue; }
                case 21:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mOptimizationLevel;
                    i11 = 1024;
                    i10 = api.androidx.constraintlayout.core.widgets.Optimizer.enabled(i10, i11);
                    if (i10 == 0) { block = 34; continue; }
                case 22:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).getMeasurer();
                    i10 = api.androidx.constraintlayout.core.widgets.analyzer.Grouping.simpleSolvingPass(o1, o10);
                    if (i10 == 0) { block = 34; continue; }
                case 23:
                    if (o5 != o9) { block = 28; continue; }
                case 24:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getWidth();
                    if (i0 >= i10) { block = 27; continue; }
                case 25:
                    if (i0 <= 0) { block = 27; continue; }
                case 26:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setWidth(i0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mWidthMeasuredTooSmall = i6;
                    block = 28; continue;
                case 27:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getWidth();
                case 28:
                    if (o7 != o9) { block = 33; continue; }
                case 29:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHeight();
                    if (i4 >= i9) { block = 32; continue; }
                case 30:
                    if (i4 <= 0) { block = 32; continue; }
                case 31:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setHeight(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mHeightMeasuredTooSmall = i6;
                    block = 33; continue;
                case 32:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHeight();
                case 33:
                    i9 = i4;
                    i4 = i0;
                    i0 = i6;
                    block = 35; continue;
                case 34:
                    i9 = i4;
                    i4 = i0;
                    i0 = i2;
                case 35:
                    i10 = 64;
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).optimizeFor(i10);
                    if (i11 != 0) { block = 39; continue; }
                case 36:
                    i11 = 128;
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).optimizeFor(i11);
                    if (i11 == 0) { block = 38; continue; }
                case 37:
                    block = 39; continue;
                case 38:
                    i11 = i2;
                    block = 40; continue;
                case 39:
                    i11 = i6;
                case 40:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                    ((api.androidx.constraintlayout.core.LinearSystem) o12).graphOptimizer = i2;
                    ((api.androidx.constraintlayout.core.LinearSystem) o12).newgraphOptimizer = i2;
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mOptimizationLevel;
                    if (i13 == 0) { block = 43; continue; }
                case 41:
                    if (i11 == 0) { block = 43; continue; }
                case 42:
                    ((api.androidx.constraintlayout.core.LinearSystem) o12).newgraphOptimizer = i6;
                case 43:
                    o11 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHorizontalDimensionBehaviour();
                    o13 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o12 == o13) { block = 47; continue; }
                case 44:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getVerticalDimensionBehaviour();
                    if (o12 != o13) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    i12 = i2;
                    block = 48; continue;
                case 47:
                    i12 = i6;
                case 48:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).resetChains();
                    i13 = i2;
                case 49:
                    if (i13 >= i3) { block = 53; continue; }
                case 50:
                    o14 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    o14 = ((api.java.util.ArrayList) o14).get(i13);
                    o14 = bridge.Runtime.cast(o14, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i15 = (o14 instanceof api.androidx.constraintlayout.core.widgets.WidgetContainer ? 1 : 0);
                    if (i15 == 0) { block = 52; continue; }
                case 51:
                    o14 = bridge.Runtime.cast(o14, api.androidx.constraintlayout.core.widgets.WidgetContainer.class);
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o14).layout();
                case 52:
                    i13 = i13 + 1;
                    block = 49; continue;
                case 53:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).optimizeFor(i10);
                    i13 = i0;
                    i0 = i2;
                    i14 = i6;
                case 54:
                    if (i14 == 0) { block = 114; continue; }
                case 55:
                    i15 = i0 + 1;
                case 56:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        ((api.androidx.constraintlayout.core.LinearSystem) o0).reset();
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).resetChains();
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).createObjectVariables(o0);
                        i0 = i2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 57:
                    try {
                        if (i0 >= i3) { block = 60; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 58:
                    try {
                        o6 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                        o6 = ((api.java.util.ArrayList) o6).get(i0);
                        o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                        o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).createObjectVariables(o2);
                        i0 = i0 + 1;
                        i2 = 0;
                        o2 = null;
                        i6 = 1;
                        block = 57; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 59:
                    try {
                        o0 = caughtError;
                        block = 75; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 60:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).addChildrenToSolver(o0);
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).verticalWrapMin;
                        i2 = 0;
                        o2 = null;
                        if (o0 == null) { block = 63; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 61:
                    try {
                        o0 = ((api.java.lang.ref.Reference) o0).get();
                        if (o0 == null) { block = 63; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 62:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).verticalWrapMin;
                        o0 = ((api.java.lang.ref.Reference) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                        o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mTop;
                        o6 = ((api.androidx.constraintlayout.core.LinearSystem) o6).createObjectVariable(o8);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).addMinWrap(o0, o6);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).verticalWrapMin = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 63:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).verticalWrapMax;
                        if (o0 == null) { block = 66; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 64:
                    try {
                        o0 = ((api.java.lang.ref.Reference) o0).get();
                        if (o0 == null) { block = 66; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 65:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).verticalWrapMax;
                        o0 = ((api.java.lang.ref.Reference) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                        o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mBottom;
                        o6 = ((api.androidx.constraintlayout.core.LinearSystem) o6).createObjectVariable(o8);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).addMaxWrap(o0, o6);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).verticalWrapMax = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 66:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).horizontalWrapMin;
                        if (o0 == null) { block = 69; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 67:
                    try {
                        o0 = ((api.java.lang.ref.Reference) o0).get();
                        if (o0 == null) { block = 69; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 68:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).horizontalWrapMin;
                        o0 = ((api.java.lang.ref.Reference) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                        o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mLeft;
                        o6 = ((api.androidx.constraintlayout.core.LinearSystem) o6).createObjectVariable(o8);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).addMinWrap(o0, o6);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).horizontalWrapMin = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 69:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).horizontalWrapMax;
                        if (o0 == null) { block = 72; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 70:
                    try {
                        o0 = ((api.java.lang.ref.Reference) o0).get();
                        if (o0 == null) { block = 72; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 71:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).horizontalWrapMax;
                        o0 = ((api.java.lang.ref.Reference) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                        o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mRight;
                        o6 = ((api.androidx.constraintlayout.core.LinearSystem) o6).createObjectVariable(o8);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).addMaxWrap(o0, o6);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).horizontalWrapMax = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 72:
                    try {
                        if (i14 == 0) { block = 76; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 73:
                    try {
                        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                        ((api.androidx.constraintlayout.core.LinearSystem) o0).minimize();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 74:
                    block = 76; continue;
                case 75:
                    ((api.java.lang.Throwable) o0).printStackTrace();
                    o2 = api.java.lang.System.out;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "EXCEPTION : ";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.io.PrintStream) o2).println(o0);
                case 76:
                    if (i14 == 0) { block = 78; continue; }
                case 77:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                    o2 = api.androidx.constraintlayout.core.widgets.Optimizer.flags;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).updateChildrenFromSolver(o0, o2);
                    block = 82; continue;
                case 78:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).updateFromSolver(o0, i10);
                    i0 = 0;
                    o0 = null;
                case 79:
                    if (i0 >= i3) { block = 81; continue; }
                case 80:
                    o2 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).updateFromSolver(o6, i10);
                    i0 = i0 + 1;
                    block = 79; continue;
                case 81:
                    i0 = 0;
                    o0 = null;
                case 82:
                    i2 = 8;
                    if (i12 == 0) { block = 94; continue; }
                case 83:
                    if (i15 >= i2) { block = 94; continue; }
                case 84:
                    o6 = api.androidx.constraintlayout.core.widgets.Optimizer.flags;
                    i8 = 2;
                    i6 = ((byte[]) o6)[i8];
                    if (i6 == 0) { block = 94; continue; }
                case 85:
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    i14 = 0;
                    o14 = null;
                case 86:
                    if (i6 >= i3) { block = 88; continue; }
                case 87:
                    o2 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    o2 = ((api.java.util.ArrayList) o2).get(i6);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i16 = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mX;
                    i17 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    i0 = i0 + i17;
                    i14 = api.java.lang.Math.max(i14, i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mY;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    i0 = i0 + i2;
                    i8 = api.java.lang.Math.max(i8, i0);
                    i6 = i6 + 1;
                    i0 = i16;
                    i2 = 8;
                    block = 86; continue;
                case 88:
                    i16 = i0;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMinWidth;
                    i0 = api.java.lang.Math.max(i0, i14);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMinHeight;
                    i2 = api.java.lang.Math.max(i2, i8);
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o5 != o6) { block = 91; continue; }
                case 89:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getWidth();
                    if (i8 >= i0) { block = 91; continue; }
                case 90:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setWidth(i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    i8 = 0;
                    o8 = null;
                    ((Object[]) o0)[i8] = o6;
                    i13 = 1;
                    i16 = 1;
                case 91:
                    if (o7 != o6) { block = 95; continue; }
                case 92:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHeight();
                    if (i0 >= i2) { block = 95; continue; }
                case 93:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setHeight(i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    i2 = 1;
                    ((Object[]) o0)[i2] = o6;
                    i13 = 1;
                    i16 = 1;
                    block = 95; continue;
                case 94:
                    i16 = i0;
                case 95:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMinWidth;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getWidth();
                    i0 = api.java.lang.Math.max(i0, i2);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getWidth();
                    if (i0 <= i2) { block = 97; continue; }
                case 96:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setWidth(i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i6 = 0;
                    o6 = null;
                    ((Object[]) o0)[i6] = o2;
                    i13 = 1;
                    i16 = 1;
                case 97:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMinHeight;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHeight();
                    i0 = api.java.lang.Math.max(i0, i2);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHeight();
                    if (i0 <= i2) { block = 99; continue; }
                case 98:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setHeight(i0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i6 = 1;
                    ((Object[]) o0)[i6] = o2;
                    i2 = i6;
                    i16 = i2;
                    block = 100; continue;
                case 99:
                    i6 = 1;
                    i2 = i13;
                case 100:
                    if (i2 != 0) { block = 109; continue; }
                case 101:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    i8 = 0;
                    o8 = null;
                    o0 = ((Object[]) o0)[i8];
                    o13 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o0 != o13) { block = 105; continue; }
                case 102:
                    if (i4 <= 0) { block = 105; continue; }
                case 103:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getWidth();
                    if (i0 <= i4) { block = 105; continue; }
                case 104:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mWidthMeasuredTooSmall = i6;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((Object[]) o0)[i8] = o2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setWidth(i4);
                    i2 = i6;
                    i16 = i2;
                case 105:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    o0 = ((Object[]) o0)[i6];
                    if (o0 != o13) { block = 109; continue; }
                case 106:
                    if (i9 <= 0) { block = 109; continue; }
                case 107:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getHeight();
                    if (i0 <= i9) { block = 109; continue; }
                case 108:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mHeightMeasuredTooSmall = i6;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((Object[]) o0)[i6] = o2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setHeight(i9);
                    i0 = 8;
                    i2 = 1;
                    i13 = 1;
                    block = 110; continue;
                case 109:
                    i13 = i2;
                    i2 = i16;
                    i0 = 8;
                case 110:
                    if (i15 <= i0) { block = 112; continue; }
                case 111:
                    i14 = 0;
                    o14 = null;
                    block = 113; continue;
                case 112:
                    i14 = i2;
                case 113:
                    i0 = i15;
                    i2 = 0;
                    o2 = null;
                    i6 = 1;
                    i8 = 2;
                    block = 54; continue;
                case 114:
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren = o11;
                    if (i13 == 0) { block = 116; continue; }
                case 115:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o5;
                    i2 = 1;
                    ((Object[]) o0)[i2] = o7;
                case 116:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mSystem;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) o0).getCache();
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).resetSolverVariables(o0);
                    return;
            }
        }
    }

    /** measure(IIIIIIIII)J */
    public static long measure$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null, o1 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L;
        o11 = self;
        i3 = arg8;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o11).mPaddingLeft = i3;
        i4 = arg9;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o11).mPaddingTop = i4;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o11).mBasicMeasureSolver;
        o1 = self;
        i2 = arg1;
        i5 = arg2;
        i6 = arg3;
        i7 = arg4;
        i8 = arg5;
        i9 = arg6;
        i10 = arg7;
        l0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).solverMeasure(o1, i2, i3, i4, i5, i6, i7, i8, i9, i10);
        return l0;
    }

    /** optimizeFor(I)Z */
    public static int optimizeFor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mOptimizationLevel;
                    i0 = i0 & arg1;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSystem;
        ((api.androidx.constraintlayout.core.LinearSystem) o0).reset();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mPaddingLeft = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mPaddingRight = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mPaddingTop = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mPaddingBottom = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mSkipSolver = i0;
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).$parent$reset();
        return;
    }

    /** setMeasurer(Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;)V */
    public static void setMeasurer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mMeasurer = arg1;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mDependencyGraph;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).setMeasurer(arg1);
        return;
    }

    /** setOptimizationLevel(I)V */
    public static void setOptimizationLevel(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mOptimizationLevel = arg1;
        arg1 = 512;
        arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).optimizeFor(arg1);
        api.androidx.constraintlayout.core.LinearSystem.USE_DEPENDENCY_ORDERING = arg1;
        return;
    }

    /** setPadding(IIII)V */
    public static void setPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mPaddingLeft = arg1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mPaddingTop = arg2;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mPaddingRight = arg3;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mPaddingBottom = arg4;
        return;
    }

    /** setPass(I)V */
    public static void setPass(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).pass = arg1;
        return;
    }

    /** setRtl(Z)V */
    public static void setRtl(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mIsRtl = arg1;
        return;
    }

    /** updateChildrenFromSolver(Landroidx/constraintlayout/core/LinearSystem;[Z)Z */
    public static int updateChildrenFromSolver(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    ((byte[]) arg2)[i0] = (byte) i1;
                    iA2 = 64;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).optimizeFor(iA2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).updateFromSolver(arg1, iA2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o3 = ((api.java.util.ArrayList) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).updateFromSolver(arg1, iA2);
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).hasDimensionOverride();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i2 = 1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** updateFromRuns(ZZ)V */
    public static void updateFromRuns(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$parent$updateFromRuns(arg1, arg2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).updateFromRuns(arg1, arg2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** updateHierarchy()V */
    public static void updateHierarchy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) self).mBasicMeasureSolver;
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).updateHierarchy(self);
        return;
    }
}
