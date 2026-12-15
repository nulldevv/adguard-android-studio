package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** DependencyGraph.java (androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) */
public final class DependencyGraph {
    public static final boolean USE_GROUPS = true;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public Object container;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public Object mContainer;
    /** Ljava/util/ArrayList; */
    public Object mGroups;
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure; */
    public Object mMeasure;
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer; */
    public Object mMeasurer;
    public boolean mNeedBuildGraph;
    public boolean mNeedRedoMeasures;
    /** Ljava/util/ArrayList; */
    public Object mRuns;
    /** Ljava/util/ArrayList; */
    public Object runGroups;

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedBuildGraph = i0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedRedoMeasures = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).runGroups = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasurer = o0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasure = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mGroups = o0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container = arg1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer = arg1;
        return;
    }

    /** applyGroup(Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;IILandroidx/constraintlayout/core/widgets/analyzer/DependencyNode;Ljava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/RunGroup;)V */
    public static void applyGroup(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).run;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).runGroup;
                    if (o0 != null) { block = 35; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    if (arg1 == o1) { block = 35; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    block = 35; continue;
                case 4:
                    if (arg6 != null) { block = 6; continue; }
                case 5:
                    arg6 = api.androidx.constraintlayout.core.widgets.analyzer.RunGroup.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) arg6).$init(arg1, arg3);
                    ((api.java.util.ArrayList) arg5).add(arg6);
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).runGroup = arg6;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) arg6).add(arg1);
                    oA3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    oA3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA3).dependencies;
                    oA3 = ((api.java.util.List) oA3).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) oA3).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) oA3).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 9:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i2 = arg2;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).applyGroup(o1, i2, i3, o4, o5, o6);
                    block = 7; continue;
                case 10:
                    oA3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    oA3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA3).dependencies;
                    oA3 = ((api.java.util.List) oA3).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) oA3).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) oA3).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 13:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i3 = 1;
                    o0 = self;
                    i2 = arg2;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).applyGroup(o1, i2, i3, o4, o5, o6);
                    block = 11; continue;
                case 14:
                    arg3 = 1;
                    if (arg2 != arg3) { block = 20; continue; }
                case 15:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 16:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o0).baseline;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o7 = ((api.java.util.List) o0).iterator();
                case 17:
                    i0 = ((api.java.util.Iterator) o7).hasNext();
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    o0 = ((api.java.util.Iterator) o7).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 19:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i3 = 2;
                    o0 = self;
                    i2 = arg2;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).applyGroup(o1, i2, i3, o4, o5, o6);
                    block = 17; continue;
                case 20:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o7 = ((api.java.util.List) o0).iterator();
                case 21:
                    i0 = ((api.java.util.Iterator) o7).hasNext();
                    if (i0 == 0) { block = 25; continue; }
                case 22:
                    o0 = ((api.java.util.Iterator) o7).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    if (o1 != arg4) { block = 24; continue; }
                case 23:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) arg6).dual = arg3;
                case 24:
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    i2 = arg2;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).applyGroup(o1, i2, i3, o4, o5, o6);
                    block = 21; continue;
                case 25:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o7 = ((api.java.util.List) o0).iterator();
                case 26:
                    i0 = ((api.java.util.Iterator) o7).hasNext();
                    if (i0 == 0) { block = 30; continue; }
                case 27:
                    o0 = ((api.java.util.Iterator) o7).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    if (o1 != arg4) { block = 29; continue; }
                case 28:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) arg6).dual = arg3;
                case 29:
                    i3 = 1;
                    o0 = self;
                    i2 = arg2;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).applyGroup(o1, i2, i3, o4, o5, o6);
                    block = 26; continue;
                case 30:
                    if (arg2 != arg3) { block = 35; continue; }
                case 31:
                    arg3 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun ? 1 : 0);
                    if (arg3 == 0) { block = 35; continue; }
                case 32:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun.class);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) arg1).baseline;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 33:
                    arg3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg3 == 0) { block = 35; continue; }
                case 34:
                    oA3 = ((api.java.util.Iterator) arg1).next();
                    o1 = oA3;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i3 = 2;
                    o0 = self;
                    i2 = arg2;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o0).applyGroup(o1, i2, i3, o4, o5, o6);
                    block = 33; continue;
                case 35:
                    return;
            }
        }
    }

    /** basicMeasureWidgets(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)Z */
    public static int basicMeasureWidgets(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o0).mChildren;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 94; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListDimensionBehaviors;
                    o5 = ((Object[]) o4)[i3];
                    i10 = 1;
                    o4 = ((Object[]) o4)[i10];
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getVisibility();
                    i7 = 8;
                    if (i6 != i7) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 4:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintPercentWidth);
                    i11 = 0x3f800000;
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i11));
                    i7 = 2;
                    if (i6 >= 0) { block = 7; continue; }
                case 5:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o5 != o6) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultWidth = i7;
                case 7:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintPercentHeight);
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i11));
                    if (i6 >= 0) { block = 10; continue; }
                case 8:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o4 != o6) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultHeight = i7;
                case 10:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getDimensionRatio());
                    i8 = 0;
                    o8 = null;
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i8));
                    i8 = 3;
                    if (i6 <= 0) { block = 25; continue; }
                case 11:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o5 != o6) { block = 15; continue; }
                case 12:
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o4 == o9) { block = 14; continue; }
                case 13:
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o4 != o9) { block = 15; continue; }
                case 14:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultWidth = i8;
                    block = 25; continue;
                case 15:
                    if (o4 != o6) { block = 19; continue; }
                case 16:
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o5 == o9) { block = 18; continue; }
                case 17:
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o5 != o9) { block = 19; continue; }
                case 18:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultHeight = i8;
                    block = 25; continue;
                case 19:
                    if (o5 != o6) { block = 25; continue; }
                case 20:
                    if (o4 != o6) { block = 25; continue; }
                case 21:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultWidth;
                    if (i6 != 0) { block = 23; continue; }
                case 22:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultWidth = i8;
                case 23:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultHeight;
                    if (i6 != 0) { block = 25; continue; }
                case 24:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultHeight = i8;
                case 25:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o5 != o6) { block = 30; continue; }
                case 26:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultWidth;
                    if (i9 != i10) { block = 30; continue; }
                case 27:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mLeft;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).mTarget;
                    if (o9 == null) { block = 29; continue; }
                case 28:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mRight;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).mTarget;
                    if (o9 != null) { block = 30; continue; }
                case 29:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                case 30:
                    o9 = o5;
                    if (o4 != o6) { block = 35; continue; }
                case 31:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultHeight;
                    if (i5 != i10) { block = 35; continue; }
                case 32:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mTop;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    if (o5 == null) { block = 34; continue; }
                case 33:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mBottom;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    if (o5 != null) { block = 35; continue; }
                case 34:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                case 35:
                    o12 = o4;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).dimensionBehavior = o9;
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultWidth;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).matchConstraintsType = i5;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).dimensionBehavior = o12;
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultHeight;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).matchConstraintsType = i13;
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o9 == o4) { block = 38; continue; }
                case 36:
                    o14 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o9 == o14) { block = 38; continue; }
                case 37:
                    o14 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o9 != o14) { block = 42; continue; }
                case 38:
                    if (o12 == o4) { block = 87; continue; }
                case 39:
                    o14 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o12 == o14) { block = 87; continue; }
                case 40:
                    o14 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o12 != o14) { block = 42; continue; }
                case 41:
                    block = 87; continue;
                case 42:
                    i14 = 0x3f000000;
                    if (o9 != o6) { block = 58; continue; }
                case 43:
                    o15 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o12 == o15) { block = 45; continue; }
                case 44:
                    o11 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o12 != o11) { block = 58; continue; }
                case 45:
                    if (i5 != i8) { block = 49; continue; }
                case 46:
                    if (o12 != o15) { block = 48; continue; }
                case 47:
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = self;
                    o5 = o2;
                    o6 = o15;
                    o8 = o15;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                case 48:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    i3 = Float.floatToRawIntBits((float) i9);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mDimensionRatio);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i14));
                    i7 = (int) Float.intBitsToFloat(i3);
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    o4 = self;
                    o5 = o2;
                    o6 = o8;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 49:
                    if (i5 != i10) { block = 51; continue; }
                case 50:
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = self;
                    o5 = o2;
                    o6 = o15;
                    o8 = o12;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).wrapValue = i2;
                    block = 1; continue;
                case 51:
                    if (i5 != i7) { block = 55; continue; }
                case 52:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListDimensionBehaviors;
                    o11 = ((Object[]) o11)[i3];
                    o15 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o11 == o15) { block = 54; continue; }
                case 53:
                    if (o11 != o4) { block = 58; continue; }
                case 54:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintPercentWidth);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i14));
                    i7 = (int) Float.intBitsToFloat(i3);
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    o4 = self;
                    o5 = o2;
                    o6 = o15;
                    o8 = o12;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 55:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o7 = ((Object[]) o11)[i3];
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    if (o7 == null) { block = 57; continue; }
                case 56:
                    o7 = ((Object[]) o11)[i10];
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    if (o7 != null) { block = 58; continue; }
                case 57:
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = self;
                    o5 = o2;
                    o6 = o15;
                    o8 = o12;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 58:
                    if (o12 != o6) { block = 76; continue; }
                case 59:
                    o11 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o9 == o11) { block = 61; continue; }
                case 60:
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o9 != o7) { block = 76; continue; }
                case 61:
                    if (i13 != i8) { block = 67; continue; }
                case 62:
                    if (o9 != o11) { block = 64; continue; }
                case 63:
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = self;
                    o5 = o2;
                    o6 = o11;
                    o8 = o11;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                case 64:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mDimensionRatio);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getDimensionRatioSide();
                    i5 = -1;
                    if (i4 != i5) { block = 66; continue; }
                case 65:
                    i4 = 0x3f800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i3));
                case 66:
                    i4 = Float.floatToRawIntBits((float) i7);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i14));
                    i9 = (int) Float.intBitsToFloat(i4);
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    o4 = self;
                    o5 = o2;
                    o6 = o8;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 67:
                    if (i13 != i10) { block = 69; continue; }
                case 68:
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    o4 = self;
                    o5 = o2;
                    o6 = o9;
                    o8 = o11;
                    i9 = i3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).wrapValue = i2;
                    block = 1; continue;
                case 69:
                    i7 = 2;
                    if (i13 != i7) { block = 73; continue; }
                case 70:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListDimensionBehaviors;
                    o7 = ((Object[]) o7)[i10];
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o7 == o8) { block = 72; continue; }
                case 71:
                    if (o7 != o4) { block = 76; continue; }
                case 72:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintPercentHeight);
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i14));
                    i3 = (int) Float.intBitsToFloat(i3);
                    o4 = self;
                    o5 = o2;
                    o6 = o9;
                    i9 = i3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 73:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    i7 = 2;
                    o15 = ((Object[]) o4)[i7];
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o15).mTarget;
                    if (o7 == null) { block = 75; continue; }
                case 74:
                    o4 = ((Object[]) o4)[i8];
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mTarget;
                    if (o4 != null) { block = 76; continue; }
                case 75:
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = self;
                    o5 = o2;
                    o6 = o11;
                    o8 = o12;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 76:
                    if (o9 != o6) { block = 1; continue; }
                case 77:
                    if (o12 != o6) { block = 1; continue; }
                case 78:
                    if (i5 == i10) { block = 86; continue; }
                case 79:
                    if (i13 != i10) { block = 81; continue; }
                case 80:
                    block = 86; continue;
                case 81:
                    i4 = 2;
                    if (i13 != i4) { block = 1; continue; }
                case 82:
                    if (i5 != i4) { block = 1; continue; }
                case 83:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListDimensionBehaviors;
                    o3 = ((Object[]) o4)[i3];
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o3 != o8) { block = 1; continue; }
                case 84:
                    o3 = ((Object[]) o4)[i10];
                    if (o3 != o8) { block = 1; continue; }
                case 85:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintPercentWidth);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintPercentHeight);
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    i5 = Float.floatToRawIntBits((float) i5);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i14));
                    i7 = (int) Float.intBitsToFloat(i3);
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i14));
                    i9 = (int) Float.intBitsToFloat(i4);
                    o4 = self;
                    o5 = o2;
                    o6 = o8;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 86:
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = self;
                    o5 = o2;
                    o6 = o8;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).wrapValue = i4;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).wrapValue = i2;
                    block = 1; continue;
                case 87:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    if (o9 != o4) { block = 89; continue; }
                case 88:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mLeft;
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mMargin;
                    i3 = i3 - i5;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mRight;
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mMargin;
                    i3 = i3 - i5;
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i7 = i3;
                    o6 = o5;
                    block = 90; continue;
                case 89:
                    i7 = i3;
                    o6 = o9;
                case 90:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    if (o12 != o4) { block = 92; continue; }
                case 91:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mTop;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mMargin;
                    i3 = i3 - i4;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mBottom;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mMargin;
                    i3 = i3 - i4;
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i9 = i3;
                    o8 = o4;
                    block = 93; continue;
                case 92:
                    i9 = i3;
                    o8 = o12;
                case 93:
                    o4 = self;
                    o5 = o2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o4).measure(o5, o6, i7, o8, i9);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o3).resolve(i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).measured = i10;
                    block = 1; continue;
                case 94:
                    return i3;
            }
        }
    }

    /** computeWrap(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;I)I */
    public static int computeWrap(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        long l1 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mGroups;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mGroups;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.RunGroup.class);
                    l4 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) o4).computeWrapSize(arg1, arg2);
                    l1 = api.java.lang.Math.max(l1, l4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = (int) l1;
                    return iA1;
            }
        }
    }

    /** displayGraph()V */
    public static void displayGraph(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                    o1 = "digraph {\n";
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).generateDisplayGraph(o2, o1);
                    block = 1; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\n}\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "content:<<\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "\n>>";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(o0);
                    return;
            }
        }
    }

    /** findGroup(Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun;ILjava/util/ArrayList;)V */
    public static void findGroup(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i2 = (o1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = self;
                    i5 = arg2;
                    o8 = arg3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o3).applyGroup(o4, i5, i6, o7, o8, o9);
                    block = 1; continue;
                case 4:
                    i2 = (o1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    i4 = arg2;
                    o7 = arg3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o2).applyGroup(o3, i4, i5, o6, o7, o8);
                    block = 1; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o0 = ((api.java.util.List) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i2 = (o1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    i9 = 0;
                    o9 = null;
                    i6 = 1;
                    o3 = self;
                    i5 = arg2;
                    o8 = arg3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o3).applyGroup(o4, i5, i6, o7, o8, o9);
                    block = 7; continue;
                case 10:
                    i2 = (o1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    i8 = 0;
                    o8 = null;
                    i5 = 1;
                    o2 = self;
                    i4 = arg2;
                    o7 = arg3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o2).applyGroup(o3, i4, i5, o6, o7, o8);
                    block = 7; continue;
                case 12:
                    i0 = 1;
                    if (arg2 != i0) { block = 17; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun.class);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) arg1).baseline;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).dependencies;
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 16:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    i5 = 2;
                    o2 = self;
                    i4 = arg2;
                    o7 = arg3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o2).applyGroup(o3, i4, i5, o6, o7, o8);
                    block = 14; continue;
                case 17:
                    return;
            }
        }
    }

    /** generateChainDisplayGraph(Landroidx/constraintlayout/core/widgets/analyzer/ChainRun;Ljava/lang/String;)Ljava/lang/String; */
    public static Object generateChainDisplayGraph(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).orientation;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    o2 = "subgraph ";
                    ((api.java.lang.StringBuilder) o1).$init$2(o2);
                    o2 = "cluster_";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getDebugName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o2 = "_h";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    block = 3; continue;
                case 2:
                    o2 = "_v";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                case 3:
                    o2 = " {\n";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) arg1).widgets;
                    arg1 = ((api.java.util.ArrayList) arg1).iterator();
                    o2 = "";
                case 4:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).widget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getDebugName();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o4 = "_HORIZONTAL";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    block = 8; continue;
                case 7:
                    o4 = "_VERTICAL";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                case 8:
                    o4 = ";\n";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).generateDisplayGraph(o3, o2);
                    block = 4; continue;
                case 9:
                    arg1 = "}\n";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** generateDisplayGraph(Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun;Ljava/lang/String;)Ljava/lang/String; */
    public static Object generateDisplayGraph(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init$2(arg2);
                    i3 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences ? 1 : 0);
                    if (i3 != 0) { block = 5; continue; }
                case 1:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).dependencies;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i4 = ((api.java.util.List) o4).isEmpty();
                    i3 = i3 & i4;
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).nodeDefinition(arg1);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).isCenteredConnection(o0, o1);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).generateDisplayNode(o0, i3, arg2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).generateDisplayNode(o1, i3, arg2);
                    i4 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun ? 1 : 0);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o5 = arg1;
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o5).baseline;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).generateDisplayNode(o5, i3, arg2);
                case 7:
                    i3 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun ? 1 : 0);
                    i5 = 0;
                    o5 = null;
                    o6 = " -> ";
                    o7 = "\n";
                    if (i3 != 0) { block = 26; continue; }
                case 8:
                    i3 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.ChainRun ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o8 = arg1;
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.core.widgets.analyzer.ChainRun.class);
                    i8 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).orientation;
                    if (i8 != 0) { block = 11; continue; }
                case 10:
                    block = 26; continue;
                case 11:
                    if (i4 != 0) { block = 14; continue; }
                case 12:
                    if (i3 == 0) { block = 38; continue; }
                case 13:
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.ChainRun.class);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).orientation;
                    i4 = 1;
                    if (i3 != i4) { block = 38; continue; }
                case 14:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVerticalDimensionBehaviour();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o3 == o4) { block = 20; continue; }
                case 15:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o3 != o4) { block = 17; continue; }
                case 16:
                    block = 20; continue;
                case 17:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o3 != o0) { block = 38; continue; }
                case 18:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i5));
                    if (i0 <= 0) { block = 38; continue; }
                case 19:
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDebugName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "_VERTICAL -> ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDebugName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "_HORIZONTAL;\n";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    block = 38; continue;
                case 20:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 != 0) { block = 23; continue; }
                case 21:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).name();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).name();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    block = 38; continue;
                case 23:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 == 0) { block = 38; continue; }
                case 24:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 != 0) { block = 38; continue; }
                case 25:
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).name();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).name();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    block = 38; continue;
                case 26:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHorizontalDimensionBehaviour();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o3 == o4) { block = 32; continue; }
                case 27:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o3 != o4) { block = 29; continue; }
                case 28:
                    block = 32; continue;
                case 29:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o3 != o0) { block = 38; continue; }
                case 30:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i5));
                    if (i0 <= 0) { block = 38; continue; }
                case 31:
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDebugName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "_HORIZONTAL -> ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDebugName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "_VERTICAL;\n";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    block = 38; continue;
                case 32:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 != 0) { block = 35; continue; }
                case 33:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 == 0) { block = 35; continue; }
                case 34:
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).name();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).name();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    block = 38; continue;
                case 35:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 == 0) { block = 38; continue; }
                case 36:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 != 0) { block = 38; continue; }
                case 37:
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).name();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).name();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o7);
                case 38:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.ChainRun ? 1 : 0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.ChainRun.class);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).generateChainDisplayGraph(arg1, arg2);
                    return arg1;
                case 40:
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    return arg1;
            }
        }
    }

    /** generateDisplayNode(Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;ZLjava/lang/String;)Ljava/lang/String; */
    public static Object generateDisplayNode(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init$2(arg3);
                    arg3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg3).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).name();
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = " -> ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).name();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                    if (i2 > 0) { block = 5; continue; }
                case 3:
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).run;
                    i2 = (o2 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences ? 1 : 0);
                    if (i2 == 0) { block = 13; continue; }
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "[";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                    if (i2 <= 0) { block = 8; continue; }
                case 6:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "label=\"";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = "\"";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ",";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 8:
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = " style=dashed ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 10:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).run;
                    i2 = (o2 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = " style=bold,color=gray ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 12:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 13:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 14:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** isCenteredConnection(Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;)Z */
    public static int isCenteredConnection(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    if (o3 == arg2) { block = 1; continue; }
                case 3:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 4:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg2).targets;
                    arg2 = ((api.java.util.List) arg2).iterator();
                    i0 = i1;
                case 5:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    if (o3 == arg1) { block = 5; continue; }
                case 7:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 8:
                    if (i2 <= 0) { block = 11; continue; }
                case 9:
                    if (i0 <= 0) { block = 11; continue; }
                case 10:
                    i1 = 1;
                case 11:
                    return i1;
            }
        }
    }

    /** measure(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;ILandroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;I)V */
    public static void measure(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasure;
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).horizontalBehavior = arg2;
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).verticalBehavior = arg4;
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).horizontalDimension = arg3;
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).verticalDimension = arg5;
        arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasurer;
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer) arg2).measure(arg1, o0);
        arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasure;
        iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg2).measuredWidth;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setWidth(iA2);
        arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasure;
        iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg2).measuredHeight;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHeight(iA2);
        arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasure;
        iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg2).measuredHasBaseline;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHasBaseline(iA2);
        arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasure;
        iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg2).measuredBaseline;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setBaselineDistance(iA2);
        return;
    }

    /** nodeDefinition(Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun;)Ljava/lang/String; */
    public static Object nodeDefinition(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun ? 1 : 0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getDebugName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init$2(o1);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHorizontalDimensionBehaviour();
                    block = 3; continue;
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVerticalDimensionBehaviour();
                case 3:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).runGroup;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o5 = "_HORIZONTAL";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    block = 6; continue;
                case 5:
                    o5 = "_VERTICAL";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                case 6:
                    o5 = " [shape=none, label=<";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o5 = "<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o5 = "  <TR>";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o5 = " BGCOLOR=\"green\"";
                    o6 = "    <TD ";
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).resolved;
                    if (i7 == 0) { block = 9; continue; }
                case 8:
                    ((api.java.lang.StringBuilder) o2).append(o5);
                case 9:
                    o7 = " PORT=\"LEFT\" BORDER=\"1\">L</TD>";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    block = 13; continue;
                case 10:
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).resolved;
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) o2).append(o5);
                case 12:
                    o7 = " PORT=\"TOP\" BORDER=\"1\">T</TD>";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                case 13:
                    o7 = "    <TD BORDER=\"1\" ";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).dimension;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).resolved;
                    if (i7 == 0) { block = 16; continue; }
                case 14:
                    o8 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).measured;
                    if (i8 != 0) { block = 16; continue; }
                case 15:
                    o7 = " BGCOLOR=\"green\" ";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    block = 20; continue;
                case 16:
                    if (i7 == 0) { block = 18; continue; }
                case 17:
                    o7 = " BGCOLOR=\"lightgray\" ";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    block = 20; continue;
                case 18:
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).measured;
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    o7 = " BGCOLOR=\"yellow\" ";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                case 20:
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o3 != o7) { block = 22; continue; }
                case 21:
                    o3 = "style=\"dashed\"";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                case 22:
                    o3 = ">";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    if (o4 == null) { block = 24; continue; }
                case 23:
                    o1 = " [";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) o4).groupIndex;
                    i1 = i1 + 1;
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = "/";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    i1 = api.androidx.constraintlayout.core.widgets.analyzer.RunGroup.index;
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                case 24:
                    o1 = " </TD>";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    if (i0 != 0) { block = 28; continue; }
                case 25:
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (iA1 == 0) { block = 27; continue; }
                case 26:
                    ((api.java.lang.StringBuilder) o2).append(o5);
                case 27:
                    arg1 = " PORT=\"RIGHT\" BORDER=\"1\">R</TD>";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    block = 33; continue;
                case 28:
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o0).baseline;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    ((api.java.lang.StringBuilder) o2).append(o5);
                case 30:
                    o0 = " PORT=\"BASELINE\" BORDER=\"1\">b</TD>";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (iA1 == 0) { block = 32; continue; }
                case 31:
                    ((api.java.lang.StringBuilder) o2).append(o5);
                case 32:
                    arg1 = " PORT=\"BOTTOM\" BORDER=\"1\">B</TD>";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                case 33:
                    arg1 = "  </TR></TABLE>";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ">];\n";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    return arg1;
            }
        }
    }

    /** buildGraph()V */
    public static void buildGraph(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).buildGraph(o0);
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mGroups;
        ((api.java.util.ArrayList) o0).clear();
        i0 = 0;
        o0 = null;
        api.androidx.constraintlayout.core.widgets.analyzer.RunGroup.index = i0;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
        o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mGroups;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).findGroup(o1, i0, o2);
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
        i2 = 1;
        o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mGroups;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).findGroup(o1, i2, o3);
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedBuildGraph = i0;
        return;
    }

    /** buildGraph(Ljava/util/ArrayList;)V */
    public static void buildGraph$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.util.ArrayList) arg1).clear();
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o0).clear();
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o0).clear();
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    ((api.java.util.ArrayList) arg1).add(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    ((api.java.util.ArrayList) arg1).add(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer;
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o0).mChildren;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 20; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = api.androidx.constraintlayout.core.widgets.analyzer.GuidelineReference.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.GuidelineReference) o3).$init(o2);
                    ((api.java.util.ArrayList) arg1).add(o3);
                    block = 1; continue;
                case 4:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).isInHorizontalChain();
                    if (i3 == 0) { block = 10; continue; }
                case 5:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalChainRun;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = api.androidx.constraintlayout.core.widgets.analyzer.ChainRun.$allocate();
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o3).$init(o2, i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalChainRun = o3;
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                case 9:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalChainRun;
                    ((api.java.util.HashSet) o1).add(o3);
                    block = 11; continue;
                case 10:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    ((api.java.util.ArrayList) arg1).add(o3);
                case 11:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).isInVerticalChain();
                    if (i3 == 0) { block = 17; continue; }
                case 12:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalChainRun;
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    o3 = api.androidx.constraintlayout.core.widgets.analyzer.ChainRun.$allocate();
                    i4 = 1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o3).$init(o2, i4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalChainRun = o3;
                case 14:
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                case 16:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalChainRun;
                    ((api.java.util.HashSet) o1).add(o3);
                    block = 18; continue;
                case 17:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    ((api.java.util.ArrayList) arg1).add(o3);
                case 18:
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.HelperWidget ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 19:
                    o3 = api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) o3).$init(o2);
                    ((api.java.util.ArrayList) arg1).add(o3);
                    block = 1; continue;
                case 20:
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    ((api.java.util.ArrayList) arg1).addAll(o1);
                case 22:
                    o0 = ((api.java.util.ArrayList) arg1).iterator();
                case 23:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).clear();
                    block = 23; continue;
                case 25:
                    arg1 = ((api.java.util.ArrayList) arg1).iterator();
                case 26:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 30; continue; }
                case 27:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer;
                    if (o1 != o2) { block = 29; continue; }
                case 28:
                    block = 26; continue;
                case 29:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).apply();
                    block = 26; continue;
                case 30:
                    return;
            }
        }
    }

    /** defineTerminalWidgets(Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;)V */
    public static void defineTerminalWidgets(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedBuildGraph;
                    if (i0 == 0) { block = 15; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).buildGraph();
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o0).mChildren;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isTerminalWidget;
                    ((byte[]) o5)[i1] = (byte) i4;
                    ((byte[]) o5)[i4] = (byte) i4;
                    i3 = (o3 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i3 == 0) { block = 2; continue; }
                case 4:
                    i2 = i4;
                    block = 2; continue;
                case 5:
                    if (i2 != 0) { block = 15; continue; }
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mGroups;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.RunGroup.class);
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (arg1 != o3) { block = 10; continue; }
                case 9:
                    i5 = i4;
                    block = 11; continue;
                case 10:
                    i5 = i1;
                case 11:
                    if (arg2 != o3) { block = 13; continue; }
                case 12:
                    i3 = i4;
                    block = 14; continue;
                case 13:
                    i3 = i1;
                case 14:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) o2).defineTerminalWidgets(i5, i3);
                    block = 7; continue;
                case 15:
                    return;
            }
        }
    }

    /** directMeasure(Z)Z */
    public static int directMeasure(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = arg1 & i0;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedBuildGraph;
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedRedoMeasures;
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).ensureWidgetRuns();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).measured = i2;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).horizontalRun;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o4).reset();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).verticalRun;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o3).reset();
                    block = 3; continue;
                case 5:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).ensureWidgetRuns();
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).measured = i2;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o1).reset();
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o1).reset();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedRedoMeasures = i2;
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).basicMeasureWidgets(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setX(i2);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setY(i2);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getDimensionBehaviour(i2);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getDimensionBehaviour(i0);
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedBuildGraph;
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).buildGraph();
                case 10:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getX();
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getY();
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).horizontalRun;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o6).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolve(i4);
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).verticalRun;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o6).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolve(i5);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).measureWidgets();
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o1 == o6) { block = 12; continue; }
                case 11:
                    if (o3 != o6) { block = 23; continue; }
                case 12:
                    if (arg1 == 0) { block = 17; continue; }
                case 13:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns;
                    o6 = ((api.java.util.ArrayList) o6).iterator();
                case 14:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 17; continue; }
                case 15:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o7).supportsWrapComputation();
                    if (i7 != 0) { block = 14; continue; }
                case 16:
                    arg1 = i2;
                case 17:
                    if (arg1 == 0) { block = 20; continue; }
                case 18:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o1 != o6) { block = 20; continue; }
                case 19:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalDimensionBehaviour(o7);
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).computeWrap(o6, i2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setWidth(i7);
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).horizontalRun;
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o7).dimension;
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o7).resolve(i6);
                case 20:
                    if (arg1 == 0) { block = 23; continue; }
                case 21:
                    oA1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o3 != oA1) { block = 23; continue; }
                case 22:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setVerticalDimensionBehaviour(o6);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).computeWrap(oA1, i0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setHeight(i6);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).verticalRun;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o6).dimension;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o6).resolve(arg1);
                case 23:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).mListDimensionBehaviors;
                    o6 = ((Object[]) o6)[i2];
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o6 == o7) { block = 27; continue; }
                case 24:
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o6 != o8) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    arg1 = i2;
                    block = 31; continue;
                case 27:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).getWidth();
                    arg1 = arg1 + i4;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).horizontalRun;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o6).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolve(arg1);
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).horizontalRun;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o6).dimension;
                    arg1 = arg1 - i4;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o6).resolve(arg1);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).measureWidgets();
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).mListDimensionBehaviors;
                    o4 = ((Object[]) o4)[i0];
                    if (o4 == o7) { block = 29; continue; }
                case 28:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o4 != o6) { block = 30; continue; }
                case 29:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).getHeight();
                    arg1 = arg1 + i5;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).verticalRun;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).resolve(arg1);
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).verticalRun;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).dimension;
                    arg1 = arg1 - i5;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o4).resolve(arg1);
                case 30:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).measureWidgets();
                    arg1 = i0;
                case 31:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns;
                    o4 = ((api.java.util.ArrayList) o4).iterator();
                case 32:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 37; continue; }
                case 33:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).widget;
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    if (o6 != o7) { block = 36; continue; }
                case 34:
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).resolved;
                    if (i6 != 0) { block = 36; continue; }
                case 35:
                    block = 32; continue;
                case 36:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).applyToWidget();
                    block = 32; continue;
                case 37:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns;
                    o4 = ((api.java.util.ArrayList) o4).iterator();
                case 38:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 51; continue; }
                case 39:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    if (arg1 != 0) { block = 42; continue; }
                case 40:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).widget;
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    if (o6 != o7) { block = 42; continue; }
                case 41:
                    block = 38; continue;
                case 42:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).start;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolved;
                    if (i6 != 0) { block = 44; continue; }
                case 43:
                    i0 = i2;
                    block = 51; continue;
                case 44:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).end;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolved;
                    if (i6 != 0) { block = 47; continue; }
                case 45:
                    i6 = (o5 instanceof api.androidx.constraintlayout.core.widgets.analyzer.GuidelineReference ? 1 : 0);
                    if (i6 != 0) { block = 47; continue; }
                case 46:
                    block = 43; continue;
                case 47:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).dimension;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolved;
                    if (i6 != 0) { block = 38; continue; }
                case 48:
                    i6 = (o5 instanceof api.androidx.constraintlayout.core.widgets.analyzer.ChainRun ? 1 : 0);
                    if (i6 != 0) { block = 38; continue; }
                case 49:
                    i5 = (o5 instanceof api.androidx.constraintlayout.core.widgets.analyzer.GuidelineReference ? 1 : 0);
                    if (i5 != 0) { block = 38; continue; }
                case 50:
                    block = 43; continue;
                case 51:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setHorizontalDimensionBehaviour(o1);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setVerticalDimensionBehaviour(o3);
                    return i0;
            }
        }
    }

    /** directMeasureSetup(Z)Z */
    public static int directMeasureSetup(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedBuildGraph;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) oA1).mChildren;
                    oA1 = ((api.java.util.ArrayList) oA1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) oA1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).ensureWidgetRuns();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).measured = i0;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o2).reset();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o1).reset();
                    block = 2; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).ensureWidgetRuns();
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).measured = i0;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).horizontalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA1).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA1).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) oA1).reset();
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA1).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA1).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) oA1).reset();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).buildGraph();
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mContainer;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).basicMeasureWidgets(oA1);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setX(i0);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setY(i0);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).horizontalRun;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA1).resolve(i0);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).verticalRun;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) oA1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA1).resolve(i0);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** directMeasureWithOrientation(ZI)Z */
    public static int directMeasureWithOrientation(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = arg1 & i0;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getDimensionBehaviour(i2);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getDimensionBehaviour(i0);
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getX();
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getY();
                    if (arg1 == 0) { block = 15; continue; }
                case 1:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o1 == o6) { block = 3; continue; }
                case 2:
                    if (o3 != o6) { block = 15; continue; }
                case 3:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns;
                    o6 = ((api.java.util.ArrayList) o6).iterator();
                case 4:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 8; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    i8 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o7).orientation;
                    if (i8 != arg2) { block = 4; continue; }
                case 6:
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o7).supportsWrapComputation();
                    if (i7 != 0) { block = 4; continue; }
                case 7:
                    arg1 = i2;
                case 8:
                    if (arg2 != 0) { block = 12; continue; }
                case 9:
                    if (arg1 == 0) { block = 15; continue; }
                case 10:
                    oA1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o1 != oA1) { block = 15; continue; }
                case 11:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setHorizontalDimensionBehaviour(o6);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).computeWrap(oA1, i2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setWidth(i6);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).horizontalRun;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o6).dimension;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o6).resolve(arg1);
                    block = 15; continue;
                case 12:
                    if (arg1 == 0) { block = 15; continue; }
                case 13:
                    oA1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o3 != oA1) { block = 15; continue; }
                case 14:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setVerticalDimensionBehaviour(o6);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).computeWrap(oA1, i0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setHeight(i6);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).verticalRun;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o6).dimension;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o6).resolve(arg1);
                case 15:
                    if (arg2 != 0) { block = 20; continue; }
                case 16:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).mListDimensionBehaviors;
                    o5 = ((Object[]) o5)[i2];
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o5 == o6) { block = 18; continue; }
                case 17:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o5 != o6) { block = 23; continue; }
                case 18:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).getWidth();
                    arg1 = arg1 + i4;
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).horizontalRun;
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).resolve(arg1);
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).horizontalRun;
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).dimension;
                    arg1 = arg1 - i4;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o5).resolve(arg1);
                case 19:
                    arg1 = i0;
                    block = 25; continue;
                case 20:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).mListDimensionBehaviors;
                    o4 = ((Object[]) o4)[i0];
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o4 == o6) { block = 24; continue; }
                case 21:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o4 != o6) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    arg1 = i2;
                    block = 25; continue;
                case 24:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).getHeight();
                    arg1 = arg1 + i5;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).verticalRun;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).resolve(arg1);
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).verticalRun;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).dimension;
                    arg1 = arg1 - i5;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o4).resolve(arg1);
                    block = 19; continue;
                case 25:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).measureWidgets();
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns;
                    o4 = ((api.java.util.ArrayList) o4).iterator();
                case 26:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 33; continue; }
                case 27:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).orientation;
                    if (i6 == arg2) { block = 29; continue; }
                case 28:
                    block = 26; continue;
                case 29:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).widget;
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    if (o6 != o7) { block = 32; continue; }
                case 30:
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).resolved;
                    if (i6 != 0) { block = 32; continue; }
                case 31:
                    block = 26; continue;
                case 32:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).applyToWidget();
                    block = 26; continue;
                case 33:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mRuns;
                    o4 = ((api.java.util.ArrayList) o4).iterator();
                case 34:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 47; continue; }
                case 35:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).orientation;
                    if (i6 == arg2) { block = 37; continue; }
                case 36:
                    block = 34; continue;
                case 37:
                    if (arg1 != 0) { block = 40; continue; }
                case 38:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).widget;
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    if (o6 != o7) { block = 40; continue; }
                case 39:
                    block = 34; continue;
                case 40:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).start;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolved;
                    if (i6 != 0) { block = 42; continue; }
                case 41:
                    i0 = i2;
                    block = 47; continue;
                case 42:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).end;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolved;
                    if (i6 != 0) { block = 44; continue; }
                case 43:
                    block = 41; continue;
                case 44:
                    i6 = (o5 instanceof api.androidx.constraintlayout.core.widgets.analyzer.ChainRun ? 1 : 0);
                    if (i6 != 0) { block = 34; continue; }
                case 45:
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o5).dimension;
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).resolved;
                    if (i5 != 0) { block = 34; continue; }
                case 46:
                    block = 41; continue;
                case 47:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setHorizontalDimensionBehaviour(o1);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA1).setVerticalDimensionBehaviour(o3);
                    return i0;
            }
        }
    }

    /** invalidateGraph()V */
    public static void invalidateGraph(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedBuildGraph = i0;
        return;
    }

    /** invalidateMeasures()V */
    public static void invalidateMeasures(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mNeedRedoMeasures = i0;
        return;
    }

    /** measureWidgets()V */
    public static void measureWidgets(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).container;
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o0).mChildren;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 30; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).measured;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListDimensionBehaviors;
                    i3 = 0;
                    o3 = null;
                    o8 = ((Object[]) o2)[i3];
                    i9 = 1;
                    o10 = ((Object[]) o2)[i9];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintDefaultWidth;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mMatchConstraintDefaultHeight;
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o8 == o6) { block = 9; continue; }
                case 5:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o8 != o5) { block = 8; continue; }
                case 6:
                    if (i2 != i9) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = i3;
                    block = 10; continue;
                case 9:
                    i2 = i9;
                case 10:
                    if (o10 == o6) { block = 13; continue; }
                case 11:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o10 != o5) { block = 14; continue; }
                case 12:
                    if (i4 != i9) { block = 14; continue; }
                case 13:
                    i3 = i9;
                case 14:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).dimension;
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).resolved;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o7).dimension;
                    i11 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).resolved;
                    if (i5 == 0) { block = 17; continue; }
                case 15:
                    if (i11 == 0) { block = 17; continue; }
                case 16:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).value;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).value;
                    o2 = self;
                    o3 = o1;
                    o4 = o6;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o2).measure(o3, o4, i5, o6, i7);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).measured = i9;
                    block = 27; continue;
                case 17:
                    if (i5 == 0) { block = 22; continue; }
                case 18:
                    if (i3 == 0) { block = 22; continue; }
                case 19:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i8 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).value;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).value;
                    o2 = self;
                    o3 = o1;
                    o4 = o5;
                    i5 = i8;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o2).measure(o3, o4, i5, o6, i7);
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o10 != o2) { block = 21; continue; }
                case 20:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).dimension;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o2).wrapValue = i3;
                    block = 27; continue;
                case 21:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).dimension;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o2).resolve(i3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).measured = i9;
                    block = 27; continue;
                case 22:
                    if (i11 == 0) { block = 27; continue; }
                case 23:
                    if (i2 == 0) { block = 27; continue; }
                case 24:
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).value;
                    o10 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).value;
                    o2 = self;
                    o3 = o1;
                    o4 = o6;
                    o6 = o10;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) o2).measure(o3, o4, i5, o6, i7);
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o8 != o2) { block = 26; continue; }
                case 25:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).dimension;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o2).wrapValue = i3;
                    block = 27; continue;
                case 26:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).dimension;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o2).resolve(i3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).measured = i9;
                case 27:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).measured;
                    if (i2 == 0) { block = 1; continue; }
                case 28:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o2).baselineDimension;
                    if (o2 == null) { block = 1; continue; }
                case 29:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getBaselineDistance();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o2).resolve(i1);
                    block = 1; continue;
                case 30:
                    return;
            }
        }
    }

    /** setMeasurer(Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;)V */
    public static void setMeasurer(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyGraph) self).mMeasurer = arg1;
        return;
    }
}
