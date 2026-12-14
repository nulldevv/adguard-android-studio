package lowered.androidx.constraintlayout.core.widgets;

/** androidx.constraintlayout.core.widgets.HelperWidget */
public final class HelperWidget {
    /** [Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object[] mWidgets;
    public int mWidgetsCount;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$init();
        i0 = 4;
        o0 = new api.androidx.constraintlayout.core.widgets.ConstraintWidget[i0];
        ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount = i0;
        return;
    }

    /** add(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == self) { block = 6; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    i0 = i0 + 1;
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 <= i2) { block = 5; continue; }
                case 4:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o1, i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget[].class);
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets = o0;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    ((Object[]) o0)[i1] = arg1;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount = i1;
                case 6:
                    return;
            }
        }
    }

    /** addDependents(Ljava/util/ArrayList;ILandroidx/constraintlayout/core/widgets/analyzer/WidgetGroup;)V */
    public static void addDependents(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o2 = ((Object[]) o2)[i1];
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg3).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o1 = ((Object[]) o1)[i0];
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o1, arg2, arg1, arg3);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** copy(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Ljava/util/HashMap;)V */
    public static void copy(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$parent$copy(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.HelperWidget.class);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount = i0;
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) arg1).mWidgetsCount;
                case 1:
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) arg1).mWidgets;
                    o2 = ((Object[]) o2)[i0];
                    o2 = ((api.java.util.HashMap) arg2).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).add(o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** findGroupInDependents(I)I */
    public static int findGroupInDependents(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    i2 = -1;
                    if (i0 >= i1) { block = 9; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o1 = ((Object[]) o1)[i0];
                    if (arg1 != 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalGroup;
                    if (i3 == i2) { block = 5; continue; }
                case 4:
                    return i3;
                case 5:
                    i3 = 1;
                    if (arg1 != i3) { block = 8; continue; }
                case 6:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalGroup;
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** removeAllIds()V */
    public static void removeAllIds(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount = i0;
        o0 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
        i1 = 0;
        o1 = null;
        api.java.util.Arrays.fill(o0, o1);
        return;
    }

    /** updateConstraints(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void updateConstraints(Object self, Object arg1) throws Throwable {
        return;
    }
}
