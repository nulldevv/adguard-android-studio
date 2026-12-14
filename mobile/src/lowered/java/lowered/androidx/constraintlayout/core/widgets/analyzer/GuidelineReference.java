package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** androidx.constraintlayout.core.widgets.analyzer.GuidelineReference */
public final class GuidelineReference {

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).$init(arg1);
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalRun;
        ((api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).verticalRun;
        ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) o0).clear();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.Guideline.class);
        iA1 = ((api.androidx.constraintlayout.core.widgets.Guideline) arg1).getOrientation();
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation = iA1;
        return;
    }

    /** addDependency(Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;)V */
    public static void addDependency(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
        ((api.java.util.List) o0).add(arg1);
        arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        ((api.java.util.List) arg1).add(o0);
        return;
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.Guideline) o0).getRelativeBegin();
                    i2 = ((api.androidx.constraintlayout.core.widgets.Guideline) o0).getRelativeEnd();
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o0).getRelativePercent();
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) o0).getOrientation();
                    i3 = -1;
                    i4 = 1;
                    if (i0 != i4) { block = 7; continue; }
                case 1:
                    if (i1 == i3) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mParent;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).horizontalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).start;
                    ((api.java.util.List) o0).add(o2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    block = 6; continue;
                case 3:
                    if (i2 == i3) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mParent;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i4;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mParent;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o1);
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.GuidelineReference) self).addDependency(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.GuidelineReference) self).addDependency(o0);
                    block = 13; continue;
                case 7:
                    if (i1 == i3) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mParent;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).verticalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).start;
                    ((api.java.util.List) o0).add(o2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    block = 12; continue;
                case 9:
                    if (i2 == i3) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mParent;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i4;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mParent;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o1);
                case 12:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.GuidelineReference) self).addDependency(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.GuidelineReference) self).addDependency(o0);
                case 13:
                    return;
            }
        }
    }

    /** applyToWidget()V */
    public static void applyToWidget(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) o0).getOrientation();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setX(i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setY(i1);
                case 3:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).clear();
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved = i1;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved = i1;
        return;
    }

    /** supportsWrapComputation()Z */
    public static int supportsWrapComputation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** update(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void update(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).readyToSolve;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) o0).getRelativePercent());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    i0 = 0x3f000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolve(iA1);
                    return;
            }
        }
    }
}
