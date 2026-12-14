package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** androidx.constraintlayout.core.widgets.analyzer.HelperReferences */
public final class HelperReferences {

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).$init(arg1);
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
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 == 0) { block = 38; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i2 = 1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).delegateToWidgetRun = i2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.Barrier) o0).getBarrierType();
                    i3 = ((api.androidx.constraintlayout.core.widgets.Barrier) o0).getAllowsGoneWidget();
                    i4 = 8;
                    i5 = 0;
                    o5 = null;
                    if (i1 == 0) { block = 30; continue; }
                case 2:
                    if (i1 == i2) { block = 22; continue; }
                case 3:
                    i2 = 2;
                    if (i1 == i2) { block = 14; continue; }
                case 4:
                    i2 = 3;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    block = 38; continue;
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.BOTTOM;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).type = o2;
                case 7:
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).mWidgetsCount;
                    if (i5 >= i1) { block = 13; continue; }
                case 8:
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).mWidgets;
                    o1 = ((Object[]) o1)[i5];
                    if (i3 != 0) { block = 11; continue; }
                case 9:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getVisibility();
                    if (i2 != i4) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).dependencies;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o2).add(o6);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).targets;
                    ((api.java.util.List) o2).add(o1);
                case 12:
                    i5 = i5 + 1;
                    block = 7; continue;
                case 13:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) self).addDependency(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) self).addDependency(o0);
                    block = 38; continue;
                case 14:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.TOP;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).type = o2;
                case 15:
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).mWidgetsCount;
                    if (i5 >= i1) { block = 21; continue; }
                case 16:
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).mWidgets;
                    o1 = ((Object[]) o1)[i5];
                    if (i3 != 0) { block = 19; continue; }
                case 17:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getVisibility();
                    if (i2 != i4) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).dependencies;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o2).add(o6);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).targets;
                    ((api.java.util.List) o2).add(o1);
                case 20:
                    i5 = i5 + 1;
                    block = 15; continue;
                case 21:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) self).addDependency(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) self).addDependency(o0);
                    block = 38; continue;
                case 22:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.RIGHT;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).type = o2;
                case 23:
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).mWidgetsCount;
                    if (i5 >= i1) { block = 29; continue; }
                case 24:
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).mWidgets;
                    o1 = ((Object[]) o1)[i5];
                    if (i3 != 0) { block = 27; continue; }
                case 25:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getVisibility();
                    if (i2 != i4) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).dependencies;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o2).add(o6);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).targets;
                    ((api.java.util.List) o2).add(o1);
                case 28:
                    i5 = i5 + 1;
                    block = 23; continue;
                case 29:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) self).addDependency(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) self).addDependency(o0);
                    block = 38; continue;
                case 30:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.LEFT;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).type = o2;
                case 31:
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).mWidgetsCount;
                    if (i5 >= i1) { block = 37; continue; }
                case 32:
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).mWidgets;
                    o1 = ((Object[]) o1)[i5];
                    if (i3 != 0) { block = 35; continue; }
                case 33:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getVisibility();
                    if (i2 != i4) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).dependencies;
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o2).add(o6);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).targets;
                    ((api.java.util.List) o2).add(o1);
                case 36:
                    i5 = i5 + 1;
                    block = 31; continue;
                case 37:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) self).addDependency(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences) self).addDependency(o0);
                case 38:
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
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) o0).getBarrierType();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setY(i1);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setX(i1);
                case 6:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).runGroup = o0;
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
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) arg1).getBarrierType();
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    o1 = ((api.java.util.List) o1).iterator();
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    i4 = i2;
                case 1:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).value;
                    if (i4 == i2) { block = 4; continue; }
                case 3:
                    if (i5 >= i4) { block = 5; continue; }
                case 4:
                    i4 = i5;
                case 5:
                    if (i3 >= i5) { block = 1; continue; }
                case 6:
                    i3 = i5;
                    block = 1; continue;
                case 7:
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    i1 = 2;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.Barrier) arg1).getMargin();
                    i3 = i3 + iA1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolve(i3);
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.Barrier) arg1).getMargin();
                    i4 = i4 + iA1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolve(i4);
                case 12:
                    return;
            }
        }
    }
}
