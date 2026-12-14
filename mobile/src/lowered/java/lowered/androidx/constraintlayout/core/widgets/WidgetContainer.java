package lowered.androidx.constraintlayout.core.widgets;

/** androidx.constraintlayout.core.widgets.WidgetContainer */
public final class WidgetContainer {
    /** Ljava/util/ArrayList; */
    public Object mChildren;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$init(arg1, arg2);
        oA1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA1).$init();
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren = oA1;
        return;
    }

    /** <init>(IIII)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$init(arg1, arg2, arg3, arg4);
        oA1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA1).$init();
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren = oA1;
        return;
    }

    /** add(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.WidgetContainer.class);
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o0).remove(arg1);
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setParent(self);
                    return;
            }
        }
    }

    /** add([Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void add$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getChildren()Ljava/util/ArrayList; */
    public static Object getChildren(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
        return o0;
    }

    /** getRootConstraintContainer()Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public static Object getRootConstraintContainer(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    i1 = (self instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = self;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    i3 = (o0 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                case 6:
                    o0 = o2;
                    block = 3; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** layout()V */
    public static void layout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.WidgetContainer ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.WidgetContainer.class);
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o2).layout();
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** remove(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
        ((api.java.util.ArrayList) o0).remove(arg1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).reset();
        return;
    }

    /** removeAllChildren()V */
    public static void removeAllChildren(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
        ((api.java.util.ArrayList) o0).clear();
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
        ((api.java.util.ArrayList) o0).clear();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$parent$reset();
        return;
    }

    /** resetSolverVariables(Landroidx/constraintlayout/core/Cache;)V */
    public static void resetSolverVariables(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$parent$resetSolverVariables(arg1);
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
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).resetSolverVariables(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setOffset(II)V */
    public static void setOffset(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).$parent$setOffset(arg1, arg2);
                    oA1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    arg1 = ((api.java.util.ArrayList) oA1).size();
                    arg2 = 0;
                    oA2 = null;
                case 1:
                    if (arg2 >= arg1) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) self).mChildren;
                    o0 = ((api.java.util.ArrayList) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getRootX();
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getRootY();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setOffset(i1, i2);
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
