package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** Grouping.java (androidx.constraintlayout.core.widgets.analyzer.Grouping) */
public final class Grouping {
    public static boolean DEBUG;
    public static boolean DEBUG_GROUPING;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** findDependents(Landroidx/constraintlayout/core/widgets/ConstraintWidget;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/WidgetGroup;)Landroidx/constraintlayout/core/widgets/analyzer/WidgetGroup; */
    public static Object findDependents(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalGroup;
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).verticalGroup;
                case 3:
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    if (i0 == i2) { block = 13; continue; }
                case 4:
                    if (arg4 == null) { block = 6; continue; }
                case 5:
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg4).id;
                    if (i0 == i3) { block = 13; continue; }
                case 6:
                    i3 = i1;
                case 7:
                    i4 = ((api.java.util.ArrayList) arg3).size();
                    if (i3 >= i4) { block = 15; continue; }
                case 8:
                    o4 = ((api.java.util.ArrayList) arg3).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.class);
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o4).getId();
                    if (i5 != i0) { block = 12; continue; }
                case 9:
                    if (arg4 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg4).moveTo(arg2, o4);
                    ((api.java.util.ArrayList) arg3).remove(arg4);
                case 11:
                    arg4 = o4;
                    block = 15; continue;
                case 12:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 13:
                    if (i0 == i2) { block = 15; continue; }
                case 14:
                    return arg4;
                case 15:
                    if (arg4 != null) { block = 26; continue; }
                case 16:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.HelperWidget ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 17:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.HelperWidget.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) o0).findGroupInDependents(arg2);
                    if (i0 == i2) { block = 23; continue; }
                case 18:
                    i2 = i1;
                case 19:
                    i3 = ((api.java.util.ArrayList) arg3).size();
                    if (i2 >= i3) { block = 23; continue; }
                case 20:
                    o3 = ((api.java.util.ArrayList) arg3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.class);
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o3).getId();
                    if (i4 != i0) { block = 22; continue; }
                case 21:
                    arg4 = o3;
                    block = 23; continue;
                case 22:
                    i2 = i2 + 1;
                    block = 19; continue;
                case 23:
                    if (arg4 != null) { block = 25; continue; }
                case 24:
                    arg4 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg4).$init(arg2);
                case 25:
                    ((api.java.util.ArrayList) arg3).add(arg4);
                case 26:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg4).add(arg1);
                    if (i0 == 0) { block = 35; continue; }
                case 27:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 28:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    o2 = ((api.androidx.constraintlayout.core.widgets.Guideline) o0).getAnchor();
                    i0 = ((api.androidx.constraintlayout.core.widgets.Guideline) o0).getOrientation();
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    i1 = 1;
                case 30:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).findDependents(i1, arg3, arg4);
                case 31:
                    if (arg2 != 0) { block = 33; continue; }
                case 32:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg4).getId();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalGroup = i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mLeft;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).findDependents(arg2, arg3, arg4);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mRight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).findDependents(arg2, arg3, arg4);
                    block = 34; continue;
                case 33:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg4).getId();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).verticalGroup = i0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mTop;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).findDependents(arg2, arg3, arg4);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).findDependents(arg2, arg3, arg4);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mBottom;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).findDependents(arg2, arg3, arg4);
                case 34:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mCenter;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).findDependents(arg2, arg3, arg4);
                case 35:
                    return arg4;
            }
        }
    }

    /** findGroup(Ljava/util/ArrayList;I)Landroidx/constraintlayout/core/widgets/analyzer/WidgetGroup; */
    public static Object findGroup(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.ArrayList) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.class);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o2).id;
                    if (arg2 != i3) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** simpleSolvingPass(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;)Z */
    public static int simpleSolvingPass(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i15 = 0;
        long l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).getChildren();
                    i2 = ((api.java.util.ArrayList) o1).size();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i2) { block = 7; continue; }
                case 2:
                    o5 = ((api.java.util.ArrayList) o1).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalDimensionBehaviour();
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalDimensionBehaviour();
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getHorizontalDimensionBehaviour();
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getVerticalDimensionBehaviour();
                    i6 = api.androidx.constraintlayout.core.widgets.analyzer.Grouping.validInGroup(o6, o7, o8, o9);
                    if (i6 != 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    i5 = (o5 instanceof api.androidx.constraintlayout.core.widgets.Flow ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 7:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).mMetrics;
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    l5 = ((api.androidx.constraintlayout.core.Metrics) o4).grouping;
                    l7 = 1L;
                    l5 = l5 + l7;
                    ((api.androidx.constraintlayout.core.Metrics) o4).grouping = l5;
                case 9:
                    i5 = i3;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                case 10:
                    if (i5 >= i2) { block = 54; continue; }
                case 11:
                    o13 = ((api.java.util.ArrayList) o1).get(i5);
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalDimensionBehaviour();
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalDimensionBehaviour();
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).getHorizontalDimensionBehaviour();
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).getVerticalDimensionBehaviour();
                    i4 = api.androidx.constraintlayout.core.widgets.analyzer.Grouping.validInGroup(o14, o15, o4, o12);
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).mMeasure;
                    i12 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    o14 = arg2;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i3, o13, o14, o4, i12);
                    block = 14; continue;
                case 13:
                    o14 = arg2;
                case 14:
                    i4 = (o13 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i4 == 0) { block = 23; continue; }
                case 15:
                    o12 = o13;
                    o12 = bridge.Runtime.cast(o12, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i15 = ((api.androidx.constraintlayout.core.widgets.Guideline) o12).getOrientation();
                    if (i15 != 0) { block = 19; continue; }
                case 16:
                    if (o8 != null) { block = 18; continue; }
                case 17:
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                case 18:
                    ((api.java.util.ArrayList) o8).add(o12);
                case 19:
                    i15 = ((api.androidx.constraintlayout.core.widgets.Guideline) o12).getOrientation();
                    i3 = 1;
                    if (i15 != i3) { block = 23; continue; }
                case 20:
                    if (o6 != null) { block = 22; continue; }
                case 21:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                case 22:
                    ((api.java.util.ArrayList) o6).add(o12);
                case 23:
                    i3 = (o13 instanceof api.androidx.constraintlayout.core.widgets.HelperWidget ? 1 : 0);
                    if (i3 == 0) { block = 38; continue; }
                case 24:
                    i3 = (o13 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i3 == 0) { block = 33; continue; }
                case 25:
                    o3 = o13;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    i12 = ((api.androidx.constraintlayout.core.widgets.Barrier) o3).getOrientation();
                    if (i12 != 0) { block = 29; continue; }
                case 26:
                    if (o7 != null) { block = 28; continue; }
                case 27:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                case 28:
                    ((api.java.util.ArrayList) o7).add(o3);
                case 29:
                    i12 = ((api.androidx.constraintlayout.core.widgets.Barrier) o3).getOrientation();
                    i15 = 1;
                    if (i12 != i15) { block = 38; continue; }
                case 30:
                    if (o9 != null) { block = 32; continue; }
                case 31:
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init();
                case 32:
                    ((api.java.util.ArrayList) o9).add(o3);
                    block = 38; continue;
                case 33:
                    o3 = o13;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.HelperWidget.class);
                    if (o7 != null) { block = 35; continue; }
                case 34:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                case 35:
                    ((api.java.util.ArrayList) o7).add(o3);
                    if (o9 != null) { block = 37; continue; }
                case 36:
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init();
                case 37:
                    ((api.java.util.ArrayList) o9).add(o3);
                case 38:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mLeft;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o3 != null) { block = 45; continue; }
                case 39:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mRight;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o3 != null) { block = 45; continue; }
                case 40:
                    if (i4 != 0) { block = 45; continue; }
                case 41:
                    i3 = (o13 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i3 != 0) { block = 45; continue; }
                case 42:
                    if (o10 != null) { block = 44; continue; }
                case 43:
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                case 44:
                    ((api.java.util.ArrayList) o10).add(o13);
                case 45:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mTop;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o3 != null) { block = 53; continue; }
                case 46:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mBottom;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o3 != null) { block = 53; continue; }
                case 47:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mBaseline;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o3 != null) { block = 53; continue; }
                case 48:
                    if (i4 != 0) { block = 53; continue; }
                case 49:
                    i3 = (o13 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i3 != 0) { block = 53; continue; }
                case 50:
                    if (o11 != null) { block = 52; continue; }
                case 51:
                    o11 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o11).$init();
                case 52:
                    ((api.java.util.ArrayList) o11).add(o13);
                case 53:
                    i5 = i5 + 1;
                    i3 = 0;
                    o3 = null;
                    block = 10; continue;
                case 54:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    if (o6 == null) { block = 58; continue; }
                case 55:
                    o4 = ((api.java.util.ArrayList) o6).iterator();
                case 56:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 58; continue; }
                case 57:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i6 = 0;
                    o6 = null;
                    i12 = 0;
                    o12 = null;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o12);
                    block = 56; continue;
                case 58:
                    i6 = 0;
                    o6 = null;
                    i12 = 0;
                    o12 = null;
                    if (o7 == null) { block = 62; continue; }
                case 59:
                    o4 = ((api.java.util.ArrayList) o7).iterator();
                case 60:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 62; continue; }
                case 61:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.HelperWidget.class);
                    o7 = api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o12);
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) o5).addDependents(o3, i6, o7);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o7).cleanup(o3);
                    i6 = 0;
                    o6 = null;
                    i12 = 0;
                    o12 = null;
                    block = 60; continue;
                case 62:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o4);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    if (o5 == null) { block = 66; continue; }
                case 63:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 64:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 66; continue; }
                case 65:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o7);
                    block = 64; continue;
                case 66:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o4);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    if (o5 == null) { block = 70; continue; }
                case 67:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 68:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 70; continue; }
                case 69:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o7);
                    block = 68; continue;
                case 70:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o4);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    if (o5 == null) { block = 74; continue; }
                case 71:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 72:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 74; continue; }
                case 73:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o7);
                    block = 72; continue;
                case 74:
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    if (o10 == null) { block = 78; continue; }
                case 75:
                    o4 = ((api.java.util.ArrayList) o10).iterator();
                case 76:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 78; continue; }
                case 77:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o7);
                    block = 76; continue;
                case 78:
                    if (o8 == null) { block = 82; continue; }
                case 79:
                    o4 = ((api.java.util.ArrayList) o8).iterator();
                case 80:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 82; continue; }
                case 81:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i6 = 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o7);
                    block = 80; continue;
                case 82:
                    i6 = 1;
                    if (o9 == null) { block = 86; continue; }
                case 83:
                    o4 = ((api.java.util.ArrayList) o9).iterator();
                case 84:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 86; continue; }
                case 85:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.HelperWidget.class);
                    o8 = api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o7);
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) o5).addDependents(o3, i6, o8);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o8).cleanup(o3);
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    block = 84; continue;
                case 86:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o4);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    if (o5 == null) { block = 90; continue; }
                case 87:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 88:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 90; continue; }
                case 89:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i7, o3, o6);
                    block = 88; continue;
                case 90:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o4);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    if (o5 == null) { block = 94; continue; }
                case 91:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 92:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 94; continue; }
                case 93:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i7, o3, o6);
                    block = 92; continue;
                case 94:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o4);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    if (o5 == null) { block = 98; continue; }
                case 95:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 96:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 98; continue; }
                case 97:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i7, o3, o6);
                    block = 96; continue;
                case 98:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o4);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    if (o5 == null) { block = 102; continue; }
                case 99:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getDependents();
                    o4 = ((api.java.util.HashSet) o4).iterator();
                case 100:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 102; continue; }
                case 101:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i6 = 1;
                    i12 = 0;
                    o12 = null;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o12);
                    block = 100; continue;
                case 102:
                    i6 = 1;
                    i12 = 0;
                    o12 = null;
                    if (o11 == null) { block = 106; continue; }
                case 103:
                    o4 = ((api.java.util.ArrayList) o11).iterator();
                case 104:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 106; continue; }
                case 105:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o5, i6, o3, o12);
                    block = 104; continue;
                case 106:
                    i4 = 0;
                    o4 = null;
                case 107:
                    if (i4 >= i2) { block = 113; continue; }
                case 108:
                    o5 = ((api.java.util.ArrayList) o1).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).oppositeDimensionsTied();
                    if (i6 == 0) { block = 112; continue; }
                case 109:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).horizontalGroup;
                    o6 = api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findGroup(o3, i6);
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).verticalGroup;
                    o5 = api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findGroup(o3, i5);
                    if (o6 == null) { block = 112; continue; }
                case 110:
                    if (o5 == null) { block = 112; continue; }
                case 111:
                    i7 = 0;
                    o7 = null;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o6).moveTo(i7, o5);
                    i7 = 2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o5).setOrientation(i7);
                    ((api.java.util.ArrayList) o3).remove(o6);
                case 112:
                    i4 = i4 + 1;
                    block = 107; continue;
                case 113:
                    i1 = ((api.java.util.ArrayList) o3).size();
                    i2 = 1;
                    if (i1 > i2) { block = 115; continue; }
                case 114:
                    i1 = 0;
                    o1 = null;
                    return i1;
                case 115:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalDimensionBehaviour();
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o1 != o2) { block = 124; continue; }
                case 116:
                    o1 = ((api.java.util.ArrayList) o3).iterator();
                    o2 = o12;
                    i6 = 0;
                    o6 = null;
                case 117:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 122; continue; }
                case 118:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.class);
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o4).getOrientation();
                    i7 = 1;
                    if (i5 != i7) { block = 120; continue; }
                case 119:
                    block = 117; continue;
                case 120:
                    i5 = 0;
                    o5 = null;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o4).setAuthoritative(i5);
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getSystem();
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o4).measureWrap(o7, i5);
                    if (i7 <= i6) { block = 117; continue; }
                case 121:
                    o2 = o4;
                    i6 = i7;
                    block = 117; continue;
                case 122:
                    if (o2 == null) { block = 124; continue; }
                case 123:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setHorizontalDimensionBehaviour(o1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setWidth(i6);
                    i1 = 1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o2).setAuthoritative(i1);
                    block = 125; continue;
                case 124:
                    o2 = o12;
                case 125:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalDimensionBehaviour();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o1 != o4) { block = 134; continue; }
                case 126:
                    o1 = ((api.java.util.ArrayList) o3).iterator();
                    o3 = o12;
                    i6 = 0;
                    o6 = null;
                case 127:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 132; continue; }
                case 128:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.class);
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o4).getOrientation();
                    if (i5 != 0) { block = 130; continue; }
                case 129:
                    block = 127; continue;
                case 130:
                    i5 = 0;
                    o5 = null;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o4).setAuthoritative(i5);
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getSystem();
                    i8 = 1;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o4).measureWrap(o7, i8);
                    if (i7 <= i6) { block = 127; continue; }
                case 131:
                    o3 = o4;
                    i6 = i7;
                    block = 127; continue;
                case 132:
                    i5 = 0;
                    o5 = null;
                    i8 = 1;
                    if (o3 == null) { block = 135; continue; }
                case 133:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setVerticalDimensionBehaviour(o1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setHeight(i6);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o3).setAuthoritative(i8);
                    o4 = o3;
                    block = 136; continue;
                case 134:
                    i5 = 0;
                    o5 = null;
                    i8 = 1;
                case 135:
                    o4 = o12;
                case 136:
                    if (o2 != null) { block = 140; continue; }
                case 137:
                    if (o4 == null) { block = 139; continue; }
                case 138:
                    block = 140; continue;
                case 139:
                    i3 = i5;
                    block = 141; continue;
                case 140:
                    i3 = i8;
                case 141:
                    return i3;
            }
        }
    }

    /** validInGroup(Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;)Z */
    public static int validInGroup(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg3 == o0) { block = 6; continue; }
                case 1:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (arg3 == o3) { block = 6; continue; }
                case 2:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (arg3 != o4) { block = 5; continue; }
                case 3:
                    if (arg1 == o3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = i2;
                    block = 7; continue;
                case 6:
                    iA0 = i1;
                case 7:
                    if (arg4 == o0) { block = 13; continue; }
                case 8:
                    arg3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (arg4 == arg3) { block = 13; continue; }
                case 9:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (arg4 != o0) { block = 12; continue; }
                case 10:
                    if (arg2 == arg3) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = i2;
                    block = 14; continue;
                case 13:
                    iA1 = i1;
                case 14:
                    if (iA0 != 0) { block = 18; continue; }
                case 15:
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    return i2;
                case 18:
                    return i1;
            }
        }
    }
}
