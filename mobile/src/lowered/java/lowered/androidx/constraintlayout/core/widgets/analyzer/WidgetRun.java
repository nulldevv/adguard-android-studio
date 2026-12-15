package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** WidgetRun.java (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) */
public abstract class WidgetRun {
    /** Landroidx/constraintlayout/core/widgets/analyzer/DimensionDependency; */
    public Object dimension;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour; */
    public Object dimensionBehavior;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode; */
    public Object end;
    /** Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun$RunType; */
    public Object mRunType;
    public int matchConstraintsType;
    public int orientation;
    public boolean resolved;
    /** Landroidx/constraintlayout/core/widgets/analyzer/RunGroup; */
    public Object runGroup;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode; */
    public Object start;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object widget;

    /** apply()V */
    public abstract void apply();

    /** applyToWidget()V */
    public abstract void applyToWidget();

    /** clear()V */
    public abstract void clear();

    /** reset()V */
    public abstract void reset();

    /** supportsWrapComputation()Z */
    public abstract boolean supportsWrapComputation();

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).$init(self);
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation = i0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).resolved = i0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).$init(self);
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start = o0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).$init(self);
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end = o0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.NONE;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).mRunType = o0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget = arg1;
        return;
    }

    /** resolveDimension(II)V */
    public static void resolveDimension(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).matchConstraintsType;
                    if (i0 == 0) { block = 27; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 26; continue; }
                case 2:
                    arg2 = 2;
                    i2 = 0x3f000000;
                    if (i0 == arg2) { block = 17; continue; }
                case 3:
                    arg2 = 3;
                    if (i0 == arg2) { block = 5; continue; }
                case 4:
                    block = 28; continue;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimensionBehavior;
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o4 != o5) { block = 10; continue; }
                case 6:
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).matchConstraintsType;
                    if (i4 != arg2) { block = 10; continue; }
                case 7:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).dimensionBehavior;
                    if (o6 != o5) { block = 10; continue; }
                case 8:
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).matchConstraintsType;
                    if (i4 != arg2) { block = 10; continue; }
                case 9:
                    block = 28; continue;
                case 10:
                    if (arg1 != 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                case 12:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA2).resolved;
                    if (arg2 == 0) { block = 28; continue; }
                case 13:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    if (arg1 != i1) { block = 15; continue; }
                case 14:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA1).value;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i2));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                    block = 16; continue;
                case 15:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA1).value;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(arg1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i2));
                    arg1 = (int) Float.intBitsToFloat(arg2);
                case 16:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) oA2).resolve(arg1);
                    block = 28; continue;
                case 17:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).getParent();
                    if (oA2 == null) { block = 28; continue; }
                case 18:
                    if (arg1 != 0) { block = 20; continue; }
                case 19:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).horizontalRun;
                    block = 21; continue;
                case 20:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).verticalRun;
                case 21:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA2).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA2).resolved;
                    if (i0 == 0) { block = 28; continue; }
                case 22:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    if (arg1 != 0) { block = 24; continue; }
                case 23:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintPercentWidth);
                    block = 25; continue;
                case 24:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintPercentHeight);
                case 25:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA2).value;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i0));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i2));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getLimitedDimension(arg2, arg1);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(arg1);
                    block = 28; continue;
                case 26:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).wrapValue;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getLimitedDimension(i0, arg1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    arg1 = api.java.lang.Math.min(arg1, arg2);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(arg1);
                    block = 28; continue;
                case 27:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getLimitedDimension(arg2, arg1);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(arg1);
                case 28:
                    return;
            }
        }
    }

    /** addTarget(Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;I)V */
    public static void addTarget(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
        ((api.java.util.List) o0).add(arg2);
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin = arg3;
        arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg2).dependencies;
        ((api.java.util.List) arg2).add(arg1);
        return;
    }

    /** addTarget(Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;ILandroidx/constraintlayout/core/widgets/analyzer/DimensionDependency;)V */
    public static void addTarget$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
        ((api.java.util.List) o0).add(arg2);
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
        ((api.java.util.List) o0).add(o1);
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).marginFactor = arg3;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).marginDependency = arg4;
        arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg2).dependencies;
        ((api.java.util.List) arg2).add(arg1);
        arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg4).dependencies;
        ((api.java.util.List) arg2).add(arg1);
        return;
    }

    /** getLimitedDimension(II)I */
    public static int getLimitedDimension(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 5; continue; }
                case 1:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).mMatchConstraintMaxWidth;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).mMatchConstraintMinWidth;
                    arg2 = api.java.lang.Math.max(arg2, arg1);
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    arg2 = api.java.lang.Math.min(i0, arg1);
                case 3:
                    if (arg2 == arg1) { block = 9; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).mMatchConstraintMaxHeight;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).mMatchConstraintMinHeight;
                    arg2 = api.java.lang.Math.max(arg2, arg1);
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    arg2 = api.java.lang.Math.min(i0, arg1);
                case 7:
                    if (arg2 == arg1) { block = 9; continue; }
                case 8:
                    arg1 = arg2;
                case 9:
                    return arg1;
            }
        }
    }

    /** getTarget(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode; */
    public static Object getTarget(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mTarget;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mOwner;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mType;
                    o2 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o2)[iA1];
                    i2 = 1;
                    if (iA1 == i2) { block = 12; continue; }
                case 3:
                    i2 = 2;
                    if (iA1 == i2) { block = 11; continue; }
                case 4:
                    i2 = 3;
                    if (iA1 == i2) { block = 10; continue; }
                case 5:
                    i2 = 4;
                    if (iA1 == i2) { block = 9; continue; }
                case 6:
                    i2 = 5;
                    if (iA1 == i2) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    block = 13; continue;
                case 9:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) arg1).baseline;
                    block = 13; continue;
                case 10:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    block = 13; continue;
                case 11:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    block = 13; continue;
                case 12:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                case 13:
                    return o0;
            }
        }
    }

    /** getTarget(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;I)Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode; */
    public static Object getTarget$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mTarget;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mOwner;
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    block = 5; continue;
                case 4:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                case 5:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mType;
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o1)[iA1];
                    i1 = 1;
                    if (iA1 == i1) { block = 11; continue; }
                case 6:
                    i1 = 2;
                    if (iA1 == i1) { block = 10; continue; }
                case 7:
                    i1 = 3;
                    if (iA1 == i1) { block = 11; continue; }
                case 8:
                    i1 = 5;
                    if (iA1 == i1) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA2).end;
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA2).start;
                case 12:
                    return o0;
            }
        }
    }

    /** getWrapDimension()J */
    public static long getWrapDimension(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    l0 = (long) i0;
                    return l0;
                case 2:
                    l0 = 0L;
                    return l0;
            }
        }
    }

    /** isCenterConnection()Z */
    public static int isCenterConnection(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).targets;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).run;
                    if (o4 == self) { block = 4; continue; }
                case 3:
                    i3 = i3 + 1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i0 = ((api.java.util.List) o0).size();
                    i2 = i1;
                case 6:
                    if (i2 >= i0) { block = 10; continue; }
                case 7:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).targets;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).run;
                    if (o4 == self) { block = 9; continue; }
                case 8:
                    i3 = i3 + 1;
                case 9:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 10:
                    i0 = 2;
                    if (i3 < i0) { block = 12; continue; }
                case 11:
                    i1 = 1;
                case 12:
                    return i1;
            }
        }
    }

    /** isDimensionResolved()Z */
    public static int isDimensionResolved(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
        i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
        return i0;
    }

    /** isResolved()Z */
    public static int isResolved(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).resolved;
        return i0;
    }

    /** update(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void update(Object self, Object arg1) throws Throwable {
        return;
    }

    /** updateRunCenter(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;I)V */
    public static void updateRunCenter(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(arg2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(arg3);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (i1 == 0) { block = 16; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).getMargin();
                    i1 = i1 + iA2;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    iA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg3).getMargin();
                    iA2 = iA2 - iA3;
                    iA3 = iA2 - i1;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolved;
                    if (i2 != 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o2 != o3) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).resolveDimension(arg4, iA3);
                case 6:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolved;
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    if (i2 != iA3) { block = 10; continue; }
                case 9:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolve(i1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolve(iA2);
                    return;
                case 10:
                    arg3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    if (arg4 != 0) { block = 12; continue; }
                case 11:
                    iA3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).getHorizontalBiasPercent());
                    block = 13; continue;
                case 12:
                    iA3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).getVerticalBiasPercent());
                case 13:
                    arg4 = 0x3f000000;
                    if (arg1 != o0) { block = 15; continue; }
                case 14:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    iA3 = arg4;
                case 15:
                    iA2 = iA2 - i1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    iA2 = iA2 - iA1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i0 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(arg4));
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(iA3));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(iA2));
                    iA2 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolve(iA2);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg2).value;
                    arg3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    iA3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg3).value;
                    iA2 = iA2 + iA3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolve(iA2);
                case 16:
                    return;
            }
        }
    }

    /** updateRunEnd(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void updateRunEnd(Object self, Object arg1) throws Throwable {
        return;
    }

    /** updateRunStart(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void updateRunStart(Object self, Object arg1) throws Throwable {
        return;
    }

    /** wrapSize(I)J */
    public static long wrapSize(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    l0 = (long) i0;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).isCenterConnection();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA1).margin;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    arg1 = arg1 - i2;
                case 3:
                    l2 = (long) arg1;
                    l0 = l0 + l2;
                    block = 7; continue;
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA1).margin;
                    block = 3; continue;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA1).margin;
                    l2 = (long) arg1;
                    l0 = l0 - l2;
                case 7:
                    return l0;
                case 8:
                    l0 = 0L;
                    return l0;
            }
        }
    }
}
