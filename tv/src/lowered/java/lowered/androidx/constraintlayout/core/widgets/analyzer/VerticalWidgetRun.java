package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** VerticalWidgetRun.java (androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) */
public final class VerticalWidgetRun {
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode; */
    public Object baseline;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DimensionDependency; */
    public Object baselineDimension;

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).$init(arg1);
        arg1 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).$init(self);
        ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline = arg1;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baselineDimension = o0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        o1 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.TOP;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).type = o1;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        o1 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.BOTTOM;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).type = o1;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.BASELINE;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).type = o0;
        iA1 = 1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation = iA1;
        return;
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).measured;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o1).resolve(i0);
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 != 0) { block = 12; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getVerticalDimensionBehaviour();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior = o0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.constraintlayout.core.widgets.analyzer.BaselineDimensionDependency.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BaselineDimensionDependency) o0).$init(self);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baselineDimension = o0;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 == o1) { block = 16; continue; }
                case 6:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o0 != o1) { block = 10; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getVerticalDimensionBehaviour();
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o1 != o2) { block = 10; continue; }
                case 9:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHeight();
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mTop;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i1 = i1 - i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mBottom;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i1 = i1 - i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).start;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mTop;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o2, o3, i4);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mBottom;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i3 = -i3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o2, o0, i3);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    return;
                case 10:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o0 != o1) { block = 16; continue; }
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(i1);
                    block = 16; continue;
                case 12:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o0 != o1) { block = 16; continue; }
                case 13:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getVerticalDimensionBehaviour();
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o1 != o2) { block = 16; continue; }
                case 15:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).start;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mTop;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o2, i3);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mBottom;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    return;
                case 16:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    i2 = 0;
                    o2 = null;
                    i3 = 4;
                    i4 = 2;
                    i5 = 1;
                    i6 = 3;
                    if (i1 == 0) { block = 46; continue; }
                case 17:
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).measured;
                    if (i8 == 0) { block = 46; continue; }
                case 18:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mListAnchors;
                    o1 = ((Object[]) o0)[i4];
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o8 == null) { block = 29; continue; }
                case 19:
                    o9 = ((Object[]) o0)[i6];
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).mTarget;
                    if (o9 == null) { block = 29; continue; }
                case 20:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).isInVerticalChain();
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i4];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i6];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i1 = -i1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    block = 27; continue;
                case 22:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o0 = ((Object[]) o0)[i4];
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i4];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                case 24:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o0 = ((Object[]) o0)[i6];
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0);
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i6];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                case 26:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i5;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i5;
                case 27:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 95; continue; }
                case 28:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getBaselineDistance();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    block = 95; continue;
                case 29:
                    if (o8 == null) { block = 33; continue; }
                case 30:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o1);
                    if (o0 == null) { block = 95; continue; }
                case 31:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i4];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 95; continue; }
                case 32:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getBaselineDistance();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    block = 95; continue;
                case 33:
                    o1 = ((Object[]) o0)[i6];
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o4 == null) { block = 38; continue; }
                case 34:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o1);
                    if (o0 == null) { block = 36; continue; }
                case 35:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i6];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                case 36:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 95; continue; }
                case 37:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getBaselineDistance();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    block = 95; continue;
                case 38:
                    o0 = ((Object[]) o0)[i3];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o1 == null) { block = 41; continue; }
                case 39:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0);
                    if (o0 == null) { block = 95; continue; }
                case 40:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getBaselineDistance();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    block = 95; continue;
                case 41:
                    i0 = (o7 instanceof api.androidx.constraintlayout.core.widgets.Helper ? 1 : 0);
                    if (i0 != 0) { block = 95; continue; }
                case 42:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).getParent();
                    if (o0 == null) { block = 95; continue; }
                case 43:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o0 != null) { block = 95; continue; }
                case 44:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getY();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 95; continue; }
                case 45:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getBaselineDistance();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i2);
                    block = 95; continue;
                case 46:
                    if (i1 != 0) { block = 58; continue; }
                case 47:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o1 != o7) { block = 58; continue; }
                case 48:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultHeight;
                    if (i1 == i4) { block = 55; continue; }
                case 49:
                    if (i1 == i6) { block = 51; continue; }
                case 50:
                    block = 59; continue;
                case 51:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).isInVerticalChain();
                    if (i0 != 0) { block = 59; continue; }
                case 52:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultWidth;
                    if (i1 != i6) { block = 54; continue; }
                case 53:
                    block = 59; continue;
                case 54:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    ((api.java.util.List) o1).add(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i5;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 55:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    if (o0 != null) { block = 57; continue; }
                case 56:
                    block = 59; continue;
                case 57:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    ((api.java.util.List) o1).add(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).delegateToWidgetRun = i5;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.java.util.List) o0).add(o1);
                    block = 59; continue;
                case 58:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).addDependency(self);
                case 59:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o7 = ((Object[]) o1)[i4];
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    if (o8 == null) { block = 70; continue; }
                case 60:
                    o9 = ((Object[]) o1)[i6];
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).mTarget;
                    if (o9 == null) { block = 70; continue; }
                case 61:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).isInVerticalChain();
                    if (i0 == 0) { block = 63; continue; }
                case 62:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i4];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i6];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i1 = -i1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin = i1;
                    block = 68; continue;
                case 63:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o0 = ((Object[]) o0)[i4];
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i6];
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o1);
                    if (o0 == null) { block = 65; continue; }
                case 64:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).addDependency(self);
                case 65:
                    if (o1 == null) { block = 67; continue; }
                case 66:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).addDependency(self);
                case 67:
                    o0 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.CENTER;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).mRunType = o0;
                case 68:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 93; continue; }
                case 69:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baselineDimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i5, o2);
                    block = 93; continue;
                case 70:
                    i9 = 0;
                    o9 = null;
                    if (o8 == null) { block = 78; continue; }
                case 71:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o7);
                    if (o0 == null) { block = 93; continue; }
                case 72:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i4];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i5, o2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 74; continue; }
                case 73:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baselineDimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i5, o2);
                case 74:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o1) { block = 93; continue; }
                case 75:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i9));
                    if (i0 <= 0) { block = 93; continue; }
                case 76:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimensionBehavior;
                    if (o2 != o1) { block = 93; continue; }
                case 77:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).updateDelegate = self;
                    block = 93; continue;
                case 78:
                    o4 = ((Object[]) o1)[i6];
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mTarget;
                    i8 = -1;
                    if (o7 == null) { block = 82; continue; }
                case 79:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o4);
                    if (o0 == null) { block = 93; continue; }
                case 80:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o2 = ((Object[]) o2)[i6];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i8, o2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 93; continue; }
                case 81:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baselineDimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i5, o2);
                    block = 93; continue;
                case 82:
                    o1 = ((Object[]) o1)[i3];
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o3 == null) { block = 85; continue; }
                case 83:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o1);
                    if (o0 == null) { block = 93; continue; }
                case 84:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baselineDimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i8, o2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i5, o2);
                    block = 93; continue;
                case 85:
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Helper ? 1 : 0);
                    if (i1 != 0) { block = 93; continue; }
                case 86:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    if (o0 == null) { block = 93; continue; }
                case 87:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).verticalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getY();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o1, o0, i2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i5, o2);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).hasBaseline();
                    if (i0 == 0) { block = 89; continue; }
                case 88:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baselineDimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o0, o1, i5, o2);
                case 89:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o1) { block = 93; continue; }
                case 90:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDimensionRatio());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i9));
                    if (i0 <= 0) { block = 93; continue; }
                case 91:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).horizontalRun;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimensionBehavior;
                    if (o2 != o1) { block = 93; continue; }
                case 92:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    ((api.java.util.List) o0).add(o1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).updateDelegate = self;
                case 93:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 != 0) { block = 95; continue; }
                case 94:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).readyToSolve = i5;
                case 95:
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
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setY(i0);
                case 2:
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
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).clear();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).resolved = i0;
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).resolved = i0;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).clear();
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).clear();
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).clear();
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) self).baseline;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved = i0;
        return;
    }

    /** supportsWrapComputation()Z */
    public static int supportsWrapComputation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    i2 = 1;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintDefaultHeight;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    return i2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "VerticalRun ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getDebugName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** update(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void update(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun$1.$SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).mRunType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 3;
                    i2 = 2;
                    i3 = 1;
                    if (i0 == i3) { block = 6; continue; }
                case 1:
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mTop;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).updateRunCenter(arg1, o1, o0, i3);
                    return;
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).updateRunEnd(arg1);
                    block = 7; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).updateRunStart(arg1);
                case 7:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).readyToSolve;
                    i4 = 0x3f000000;
                    i5 = 0;
                    o5 = null;
                    if (i0 == 0) { block = 27; continue; }
                case 8:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (iA1 != 0) { block = 27; continue; }
                case 9:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (arg1 != o0) { block = 27; continue; }
                case 10:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintDefaultHeight;
                    if (i0 == i2) { block = 24; continue; }
                case 11:
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    block = 27; continue;
                case 13:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 == 0) { block = 27; continue; }
                case 14:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getDimensionRatioSide();
                    i0 = -1;
                    if (iA1 == i0) { block = 22; continue; }
                case 15:
                    if (iA1 == 0) { block = 21; continue; }
                case 16:
                    if (iA1 == i3) { block = 18; continue; }
                case 17:
                    iA1 = i5;
                    block = 23; continue;
                case 18:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getDimensionRatio());
                case 19:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(iA1));
                case 20:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i4));
                    iA1 = (int) Float.intBitsToFloat(i0);
                    block = 23; continue;
                case 21:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getDimensionRatio());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(iA1));
                    block = 20; continue;
                case 22:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getDimensionRatio());
                    block = 19; continue;
                case 23:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(iA1);
                    block = 27; continue;
                case 24:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getParent();
                    if (arg1 == null) { block = 27; continue; }
                case 25:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).verticalRun;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).dimension;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mMatchConstraintPercentHeight);
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i4));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o0).resolve(iA1);
                case 27:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).readyToSolve;
                    if (i0 == 0) { block = 54; continue; }
                case 28:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).readyToSolve;
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    block = 54; continue;
                case 30:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (iA1 == 0) { block = 34; continue; }
                case 31:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (iA1 == 0) { block = 34; continue; }
                case 32:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (iA1 == 0) { block = 34; continue; }
                case 33:
                    return;
                case 34:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (iA1 != 0) { block = 39; continue; }
                case 35:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (arg1 != o0) { block = 39; continue; }
                case 36:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mMatchConstraintDefaultWidth;
                    if (i0 != 0) { block = 39; continue; }
                case 37:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isInVerticalChain();
                    if (iA1 != 0) { block = 39; continue; }
                case 38:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    arg1 = ((api.java.util.List) arg1).get(i5);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i5);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    iA1 = iA1 + i2;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    i0 = i0 + i2;
                    i2 = i0 - iA1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolve(iA1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolve(i0);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) arg1).resolve(i2);
                    return;
                case 39:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (iA1 != 0) { block = 47; continue; }
                case 40:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimensionBehavior;
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (arg1 != o0) { block = 47; continue; }
                case 41:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).matchConstraintsType;
                    if (iA1 != i3) { block = 47; continue; }
                case 42:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    iA1 = ((api.java.util.List) arg1).size();
                    if (iA1 <= 0) { block = 47; continue; }
                case 43:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    iA1 = ((api.java.util.List) arg1).size();
                    if (iA1 <= 0) { block = 47; continue; }
                case 44:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    arg1 = ((api.java.util.List) arg1).get(i5);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i5);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    iA1 = iA1 + i1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i0 = i0 + i1;
                    i0 = i0 - iA1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) arg1).wrapValue;
                    if (i0 >= i1) { block = 46; continue; }
                case 45:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) arg1).resolve(i0);
                    block = 47; continue;
                case 46:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) arg1).resolve(i1);
                case 47:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (iA1 != 0) { block = 49; continue; }
                case 48:
                    return;
                case 49:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    iA1 = ((api.java.util.List) arg1).size();
                    if (iA1 <= 0) { block = 54; continue; }
                case 50:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    iA1 = ((api.java.util.List) arg1).size();
                    if (iA1 <= 0) { block = 54; continue; }
                case 51:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).targets;
                    arg1 = ((api.java.util.List) arg1).get(i5);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    o0 = ((api.java.util.List) o0).get(i5);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    i1 = i1 + i2;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).margin;
                    i2 = i2 + i3;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVerticalBiasPercent());
                    if (arg1 != o0) { block = 53; continue; }
                case 52:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    i3 = i4;
                case 53:
                    i2 = i2 - i1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    i2 = i2 - iA1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i0 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolve(i0);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).value;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).dimension;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    i0 = i0 + i1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolve(i0);
                case 54:
                    return;
            }
        }
    }
}
