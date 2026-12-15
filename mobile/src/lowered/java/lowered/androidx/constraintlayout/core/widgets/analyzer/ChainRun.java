package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** ChainRun.java (androidx.constraintlayout.core.widgets.analyzer.ChainRun) */
public final class ChainRun {
    public int chainStyle;
    /** Ljava/util/ArrayList; */
    public Object widgets;

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets = arg1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation = arg2;
        ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).build();
        return;
    }

    /** build()V */
    public static void build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getPreviousChainMember(i1);
                case 1:
                    o4 = o1;
                    o1 = o0;
                    o0 = o4;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getPreviousChainMember(i1);
                    block = 1; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget = o1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getRun(i2);
                    ((api.java.util.ArrayList) o0).add(o2);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getNextChainMember(i0);
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getRun(i2);
                    ((api.java.util.ArrayList) o1).add(o2);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getNextChainMember(i1);
                    block = 4; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 1;
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalChainRun = self;
                    block = 7; continue;
                case 10:
                    if (i3 != i2) { block = 7; continue; }
                case 11:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalChainRun = self;
                    block = 7; continue;
                case 12:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    if (i0 != 0) { block = 16; continue; }
                case 13:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).isRtl();
                    if (i0 == 0) { block = 16; continue; }
                case 14:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= i2) { block = 16; continue; }
                case 15:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i1 = i1 - i2;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).widget;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget = o0;
                case 16:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHorizontalChainStyle();
                    block = 19; continue;
                case 18:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).widget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getVerticalChainStyle();
                case 19:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).chainStyle = i0;
                    return;
            }
        }
    }

    /** getFirstVisibleWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getFirstVisibleWidget(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getVisibility();
                    i3 = 8;
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    return o0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getLastVisibleWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getLastVisibleWidget(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getVisibility();
                    i3 = 8;
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    return o0;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).apply();
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.java.util.ArrayList) o2).get(i3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o2).widget;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i0 = i0 - i1;
                    o0 = ((api.java.util.ArrayList) o4).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).widget;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    if (i4 != 0) { block = 14; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mLeft;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o1, i3);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).getFirstVisibleWidget();
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mLeft;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o4, o2, i1);
                case 10:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0, i3);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).getLastVisibleWidget();
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mRight;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                case 12:
                    if (o1 == null) { block = 22; continue; }
                case 13:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    i0 = -i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o2, o1, i0);
                    block = 22; continue;
                case 14:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mTop;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o2, i1);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).getFirstVisibleWidget();
                    if (o4 == null) { block = 16; continue; }
                case 15:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mTop;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                case 16:
                    if (o3 == null) { block = 18; continue; }
                case 17:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o4, o3, i2);
                case 18:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).getTarget(o0, i1);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).getLastVisibleWidget();
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mBottom;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                case 20:
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    i0 = -i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).addTarget(o2, o1, i0);
                case 22:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).updateDelegate = self;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).updateDelegate = self;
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
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).applyToWidget();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).runGroup = o0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).clear();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getWrapDimension()J */
    public static long getWrapDimension(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).start;
                    i5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).margin;
                    l5 = (long) i5;
                    l1 = l1 + l5;
                    l5 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).getWrapDimension();
                    l1 = l1 + l5;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o4).end;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).margin;
                    l4 = (long) i4;
                    l1 = l1 + l4;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return l1;
            }
        }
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
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).supportsWrapComputation();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "ChainRun ";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) self).orientation;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = "horizontal : ";
                    block = 3; continue;
                case 2:
                    o1 = "vertical : ";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) self).widgets;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o3 = "<";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o2 = "> ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 4; continue;
                case 6:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** update(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void update(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i1 == 0) { block = 231; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 231; continue;
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getParent();
                    i2 = (o1 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).isRtl();
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o4).value;
                    i2 = i2 - i4;
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    i5 = 0;
                    o5 = null;
                case 7:
                    i6 = -1;
                    i7 = 8;
                    if (i5 >= i4) { block = 10; continue; }
                case 8:
                    o8 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    o8 = ((api.java.util.ArrayList) o8).get(i5);
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o8 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o8).widget;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getVisibility();
                    if (i8 != i7) { block = 11; continue; }
                case 9:
                    i5 = i5 + 1;
                    block = 7; continue;
                case 10:
                    i5 = i6;
                case 11:
                    i8 = i4 + -1;
                    i9 = i8;
                case 12:
                    if (i9 < 0) { block = 16; continue; }
                case 13:
                    o10 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    o10 = ((api.java.util.ArrayList) o10).get(i9);
                    o10 = bridge.Runtime.cast(o10, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o10 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o10).widget;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).getVisibility();
                    if (i10 != i7) { block = 15; continue; }
                case 14:
                    i9 = i9 + -1;
                    block = 12; continue;
                case 15:
                    i6 = i9;
                case 16:
                    i9 = 0;
                    o9 = null;
                case 17:
                    i11 = 2;
                    if (i9 >= i11) { block = 56; continue; }
                case 18:
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                case 19:
                    if (i13 >= i4) { block = 51; continue; }
                case 20:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    o3 = ((api.java.util.ArrayList) o3).get(i13);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).widget;
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getVisibility();
                    if (i11 != i7) { block = 22; continue; }
                case 21:
                    block = 50; continue;
                case 22:
                    i16 = i16 + 1;
                    if (i13 <= 0) { block = 25; continue; }
                case 23:
                    if (i13 < i5) { block = 25; continue; }
                case 24:
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).start;
                    i11 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o11).margin;
                    i14 = i14 + i11;
                case 25:
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o11).value;
                    o10 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimensionBehavior;
                    o12 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o10 == o12) { block = 27; continue; }
                case 26:
                    i10 = 1;
                    block = 28; continue;
                case 27:
                    i10 = 0;
                    o10 = null;
                case 28:
                    if (i10 == 0) { block = 36; continue; }
                case 29:
                    i11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).orientation;
                    if (i11 != 0) { block = 32; continue; }
                case 30:
                    o12 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).widget;
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).horizontalRun;
                    o12 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o12).dimension;
                    i12 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).resolved;
                    if (i12 != 0) { block = 32; continue; }
                case 31:
                    return;
                case 32:
                    i12 = 1;
                    if (i11 != i12) { block = 35; continue; }
                case 33:
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).widget;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).verticalRun;
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o11).dimension;
                    i11 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o11).resolved;
                    if (i11 != 0) { block = 35; continue; }
                case 34:
                    return;
                case 35:
                    i19 = i7;
                    block = 42; continue;
                case 36:
                    i19 = i7;
                    i12 = 1;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).matchConstraintsType;
                    if (i7 != i12) { block = 40; continue; }
                case 37:
                    if (i9 != 0) { block = 40; continue; }
                case 38:
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o11).wrapValue;
                    i15 = i15 + 1;
                case 39:
                    i10 = 1;
                    block = 43; continue;
                case 40:
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o11).resolved;
                    if (i7 == 0) { block = 42; continue; }
                case 41:
                    i7 = i19;
                    block = 39; continue;
                case 42:
                    i7 = i19;
                case 43:
                    if (i10 != 0) { block = 46; continue; }
                case 44:
                    i15 = i15 + 1;
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).widget;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mWeight;
                    i10 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).orientation;
                    i7 = Float.floatToRawIntBits(((float[]) o7)[i10]);
                    i10 = 0;
                    o10 = null;
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i10));
                    if (i11 < 0) { block = 47; continue; }
                case 45:
                    i17 = Float.floatToRawIntBits(Float.intBitsToFloat(i17) + Float.intBitsToFloat(i7));
                    block = 47; continue;
                case 46:
                    i14 = i14 + i7;
                case 47:
                    if (i13 >= i8) { block = 50; continue; }
                case 48:
                    if (i13 >= i6) { block = 50; continue; }
                case 49:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).end;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).margin;
                    i3 = -i3;
                    i14 = i14 + i3;
                case 50:
                    i13 = i13 + 1;
                    i7 = 8;
                    i11 = 2;
                    block = 19; continue;
                case 51:
                    if (i14 < i2) { block = 55; continue; }
                case 52:
                    if (i15 != 0) { block = 54; continue; }
                case 53:
                    block = 55; continue;
                case 54:
                    i9 = i9 + 1;
                    i7 = 8;
                    block = 17; continue;
                case 55:
                    i3 = i16;
                    block = 57; continue;
                case 56:
                    i3 = 0;
                    o3 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i17 = 0;
                    o17 = null;
                case 57:
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).value;
                    if (i1 == 0) { block = 59; continue; }
                case 58:
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).value;
                case 59:
                    i9 = 0x3f000000;
                    if (i14 <= i2) { block = 63; continue; }
                case 60:
                    i10 = 0x40000000;
                    if (i1 == 0) { block = 62; continue; }
                case 61:
                    i11 = i14 - i2;
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i10));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i9));
                    i10 = (int) Float.intBitsToFloat(i11);
                    i7 = i7 + i10;
                    block = 63; continue;
                case 62:
                    i11 = i14 - i2;
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i10));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i9));
                    i10 = (int) Float.intBitsToFloat(i11);
                    i7 = i7 - i10;
                case 63:
                    if (i15 <= 0) { block = 102; continue; }
                case 64:
                    i10 = i2 - i14;
                    i10 = Float.floatToRawIntBits((float) i10);
                    i11 = Float.floatToRawIntBits((float) i15);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i11));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i9));
                    i11 = (int) Float.intBitsToFloat(i11);
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                case 65:
                    if (i12 >= i4) { block = 85; continue; }
                case 66:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    o9 = ((api.java.util.ArrayList) o9).get(i12);
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    i19 = i11;
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o9).widget;
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getVisibility();
                    i20 = i14;
                    i14 = 8;
                    if (i11 != i14) { block = 68; continue; }
                case 67:
                    i23 = i1;
                    i24 = i3;
                    i21 = i7;
                    i22 = i10;
                    block = 84; continue;
                case 68:
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o9).dimensionBehavior;
                    o14 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o11 != o14) { block = 67; continue; }
                case 69:
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o9).dimension;
                    i14 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o11).resolved;
                    if (i14 != 0) { block = 67; continue; }
                case 70:
                    i14 = 0;
                    o14 = null;
                    i18 = bridge.Runtime.cmpl(Float.intBitsToFloat(i17), Float.intBitsToFloat(i14));
                    if (i18 <= 0) { block = 72; continue; }
                case 71:
                    o14 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o9).widget;
                    o14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mWeight;
                    i21 = i7;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).orientation;
                    i7 = Float.floatToRawIntBits(((float[]) o14)[i7]);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i10));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i17));
                    i14 = 0x3f000000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i14));
                    i7 = (int) Float.intBitsToFloat(i7);
                    block = 73; continue;
                case 72:
                    i21 = i7;
                    i7 = i19;
                case 73:
                    i14 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).orientation;
                    if (i14 != 0) { block = 75; continue; }
                case 74:
                    o14 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o9).widget;
                    i22 = i10;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mMatchConstraintMaxWidth;
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mMatchConstraintMinWidth;
                    i23 = i1;
                    block = 76; continue;
                case 75:
                    i22 = i10;
                    o10 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o9).widget;
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mMatchConstraintMaxHeight;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).mMatchConstraintMinHeight;
                    i23 = i1;
                    i25 = i14;
                    i14 = i10;
                    i10 = i25;
                case 76:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o9).matchConstraintsType;
                    i24 = i3;
                    i3 = 1;
                    if (i1 != i3) { block = 78; continue; }
                case 77:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o11).wrapValue;
                    i1 = api.java.lang.Math.min(i7, i1);
                    block = 79; continue;
                case 78:
                    i1 = i7;
                case 79:
                    i1 = api.java.lang.Math.max(i14, i1);
                    if (i10 <= 0) { block = 81; continue; }
                case 80:
                    i1 = api.java.lang.Math.min(i10, i1);
                case 81:
                    if (i1 == i7) { block = 83; continue; }
                case 82:
                    i13 = i13 + 1;
                    i7 = i1;
                case 83:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o9).dimension;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o1).resolve(i7);
                case 84:
                    i12 = i12 + 1;
                    i11 = i19;
                    i14 = i20;
                    i7 = i21;
                    i10 = i22;
                    i1 = i23;
                    i3 = i24;
                    i9 = 0x3f000000;
                    block = 65; continue;
                case 85:
                    i23 = i1;
                    i24 = i3;
                    i21 = i7;
                    i20 = i14;
                    if (i13 <= 0) { block = 97; continue; }
                case 86:
                    i15 = i15 - i13;
                    i1 = 0;
                    o1 = null;
                    i14 = 0;
                    o14 = null;
                case 87:
                    if (i1 >= i4) { block = 98; continue; }
                case 88:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    o3 = ((api.java.util.ArrayList) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).widget;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).getVisibility();
                    i9 = 8;
                    if (i7 != i9) { block = 90; continue; }
                case 89:
                    block = 96; continue;
                case 90:
                    if (i1 <= 0) { block = 93; continue; }
                case 91:
                    if (i1 < i5) { block = 93; continue; }
                case 92:
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).start;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).margin;
                    i14 = i14 + i7;
                case 93:
                    o7 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).dimension;
                    i7 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o7).value;
                    i14 = i14 + i7;
                    if (i1 >= i8) { block = 96; continue; }
                case 94:
                    if (i1 >= i6) { block = 96; continue; }
                case 95:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).end;
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o3).margin;
                    i3 = -i3;
                    i14 = i14 + i3;
                case 96:
                    i1 = i1 + 1;
                    block = 87; continue;
                case 97:
                    i14 = i20;
                case 98:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).chainStyle;
                    i3 = 2;
                    if (i1 != i3) { block = 101; continue; }
                case 99:
                    if (i13 != 0) { block = 101; continue; }
                case 100:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).chainStyle = i1;
                    block = 103; continue;
                case 101:
                    i1 = 0;
                    o1 = null;
                    block = 103; continue;
                case 102:
                    i23 = i1;
                    i24 = i3;
                    i21 = i7;
                    i20 = i14;
                    i1 = 0;
                    o1 = null;
                    i3 = 2;
                case 103:
                    if (i14 <= i2) { block = 105; continue; }
                case 104:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).chainStyle = i3;
                case 105:
                    if (i24 <= 0) { block = 109; continue; }
                case 106:
                    if (i15 != 0) { block = 109; continue; }
                case 107:
                    if (i5 != i6) { block = 109; continue; }
                case 108:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).chainStyle = i3;
                case 109:
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).chainStyle;
                    i7 = 1;
                    if (i3 != i7) { block = 152; continue; }
                case 110:
                    i9 = i24;
                    if (i9 <= i7) { block = 112; continue; }
                case 111:
                    i2 = i2 - i14;
                    i3 = i9 + -1;
                    i2 = i2 / i3;
                    block = 115; continue;
                case 112:
                    if (i9 != i7) { block = 114; continue; }
                case 113:
                    i2 = i2 - i14;
                    i3 = 2;
                    i2 = i2 / i3;
                    block = 115; continue;
                case 114:
                    i2 = i1;
                case 115:
                    if (i15 <= 0) { block = 117; continue; }
                case 116:
                    i2 = i1;
                case 117:
                    i3 = i1;
                    i7 = i21;
                case 118:
                    if (i3 >= i4) { block = 231; continue; }
                case 119:
                    if (i23 == 0) { block = 121; continue; }
                case 120:
                    i1 = i3 + 1;
                    i1 = i4 - i1;
                    block = 122; continue;
                case 121:
                    i1 = i3;
                case 122:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    o1 = ((api.java.util.ArrayList) o9).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).getVisibility();
                    i10 = 8;
                    if (i9 != i10) { block = 124; continue; }
                case 123:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolve(i7);
                    block = 151; continue;
                case 124:
                    if (i3 <= 0) { block = 128; continue; }
                case 125:
                    if (i23 == 0) { block = 127; continue; }
                case 126:
                    i7 = i7 - i2;
                    block = 128; continue;
                case 127:
                    i7 = i7 + i2;
                case 128:
                    if (i3 <= 0) { block = 133; continue; }
                case 129:
                    if (i3 < i5) { block = 133; continue; }
                case 130:
                    if (i23 == 0) { block = 132; continue; }
                case 131:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    i9 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).margin;
                    i7 = i7 - i9;
                    block = 133; continue;
                case 132:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    i9 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).margin;
                    i7 = i7 + i9;
                case 133:
                    if (i23 == 0) { block = 135; continue; }
                case 134:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                    block = 136; continue;
                case 135:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                case 136:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    i10 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).value;
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimensionBehavior;
                    o12 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o11 != o12) { block = 139; continue; }
                case 137:
                    i11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).matchConstraintsType;
                    i12 = 1;
                    if (i11 != i12) { block = 139; continue; }
                case 138:
                    i10 = ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o9).wrapValue;
                case 139:
                    if (i23 == 0) { block = 141; continue; }
                case 140:
                    i7 = i7 - i10;
                    block = 142; continue;
                case 141:
                    i7 = i7 + i10;
                case 142:
                    if (i23 == 0) { block = 145; continue; }
                case 143:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                case 144:
                    i9 = 1;
                    block = 146; continue;
                case 145:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                    block = 144; continue;
                case 146:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).resolved = i9;
                    if (i3 >= i8) { block = 151; continue; }
                case 147:
                    if (i3 >= i6) { block = 151; continue; }
                case 148:
                    if (i23 == 0) { block = 150; continue; }
                case 149:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i1 = -i1;
                    i7 = i7 - i1;
                    block = 151; continue;
                case 150:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i1 = -i1;
                    i7 = i7 + i1;
                case 151:
                    i3 = i3 + 1;
                    block = 118; continue;
                case 152:
                    i9 = i24;
                    if (i3 != 0) { block = 188; continue; }
                case 153:
                    i2 = i2 - i14;
                    i3 = 1;
                    i7 = i9 + 1;
                    i2 = i2 / i7;
                    if (i15 <= 0) { block = 155; continue; }
                case 154:
                    i2 = i1;
                case 155:
                    i3 = i1;
                    i7 = i21;
                case 156:
                    if (i3 >= i4) { block = 231; continue; }
                case 157:
                    if (i23 == 0) { block = 159; continue; }
                case 158:
                    i1 = i3 + 1;
                    i1 = i4 - i1;
                    block = 160; continue;
                case 159:
                    i1 = i3;
                case 160:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    o1 = ((api.java.util.ArrayList) o9).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o9).getVisibility();
                    i10 = 8;
                    if (i9 != i10) { block = 162; continue; }
                case 161:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolve(i7);
                    block = 187; continue;
                case 162:
                    if (i23 == 0) { block = 164; continue; }
                case 163:
                    i7 = i7 - i2;
                    block = 165; continue;
                case 164:
                    i7 = i7 + i2;
                case 165:
                    if (i3 <= 0) { block = 170; continue; }
                case 166:
                    if (i3 < i5) { block = 170; continue; }
                case 167:
                    if (i23 == 0) { block = 169; continue; }
                case 168:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    i9 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).margin;
                    i7 = i7 - i9;
                    block = 170; continue;
                case 169:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    i9 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).margin;
                    i7 = i7 + i9;
                case 170:
                    if (i23 == 0) { block = 172; continue; }
                case 171:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                    block = 173; continue;
                case 172:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                case 173:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    i10 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).value;
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimensionBehavior;
                    o12 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o11 != o12) { block = 176; continue; }
                case 174:
                    i11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).matchConstraintsType;
                    i12 = 1;
                    if (i11 != i12) { block = 176; continue; }
                case 175:
                    i9 = ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o9).wrapValue;
                    i10 = api.java.lang.Math.min(i10, i9);
                case 176:
                    if (i23 == 0) { block = 178; continue; }
                case 177:
                    i7 = i7 - i10;
                    block = 179; continue;
                case 178:
                    i7 = i7 + i10;
                case 179:
                    if (i23 == 0) { block = 181; continue; }
                case 180:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                    block = 182; continue;
                case 181:
                    o9 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o9).resolve(i7);
                case 182:
                    if (i3 >= i8) { block = 187; continue; }
                case 183:
                    if (i3 >= i6) { block = 187; continue; }
                case 184:
                    if (i23 == 0) { block = 186; continue; }
                case 185:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i1 = -i1;
                    i7 = i7 - i1;
                    block = 187; continue;
                case 186:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i1 = -i1;
                    i7 = i7 + i1;
                case 187:
                    i3 = i3 + 1;
                    block = 156; continue;
                case 188:
                    i7 = 2;
                    if (i3 != i7) { block = 231; continue; }
                case 189:
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).orientation;
                    if (i3 != 0) { block = 191; continue; }
                case 190:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).widget;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHorizontalBiasPercent());
                    block = 192; continue;
                case 191:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).widget;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVerticalBiasPercent());
                case 192:
                    if (i23 == 0) { block = 194; continue; }
                case 193:
                    i7 = 0x3f800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i3));
                case 194:
                    i2 = i2 - i14;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i3 = 0x3f000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i2 = (int) Float.intBitsToFloat(i2);
                    if (i2 < 0) { block = 196; continue; }
                case 195:
                    if (i15 <= 0) { block = 197; continue; }
                case 196:
                    i2 = i1;
                case 197:
                    if (i23 == 0) { block = 199; continue; }
                case 198:
                    i7 = i21 - i2;
                    block = 200; continue;
                case 199:
                    i7 = i21 + i2;
                case 200:
                    i3 = i1;
                case 201:
                    if (i3 >= i4) { block = 231; continue; }
                case 202:
                    if (i23 == 0) { block = 204; continue; }
                case 203:
                    i1 = i3 + 1;
                    i1 = i4 - i1;
                    block = 205; continue;
                case 204:
                    i1 = i3;
                case 205:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o0).widgets;
                    o1 = ((api.java.util.ArrayList) o2).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getVisibility();
                    i9 = 8;
                    if (i2 != i9) { block = 207; continue; }
                case 206:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolve(i7);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolve(i7);
                    i12 = 1;
                    block = 230; continue;
                case 207:
                    if (i3 <= 0) { block = 212; continue; }
                case 208:
                    if (i3 < i5) { block = 212; continue; }
                case 209:
                    if (i23 == 0) { block = 211; continue; }
                case 210:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    i7 = i7 - i2;
                    block = 212; continue;
                case 211:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).margin;
                    i7 = i7 + i2;
                case 212:
                    if (i23 == 0) { block = 214; continue; }
                case 213:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolve(i7);
                    block = 215; continue;
                case 214:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolve(i7);
                case 215:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimension;
                    i10 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).value;
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).dimensionBehavior;
                    o12 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o11 != o12) { block = 218; continue; }
                case 216:
                    i11 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).matchConstraintsType;
                    i12 = 1;
                    if (i11 != i12) { block = 219; continue; }
                case 217:
                    i10 = ((api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) o2).wrapValue;
                    block = 219; continue;
                case 218:
                    i12 = 1;
                case 219:
                    if (i23 == 0) { block = 221; continue; }
                case 220:
                    i7 = i7 - i10;
                    block = 222; continue;
                case 221:
                    i7 = i7 + i10;
                case 222:
                    if (i23 == 0) { block = 224; continue; }
                case 223:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolve(i7);
                    block = 225; continue;
                case 224:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).resolve(i7);
                case 225:
                    if (i3 >= i8) { block = 230; continue; }
                case 226:
                    if (i3 >= i6) { block = 230; continue; }
                case 227:
                    if (i23 == 0) { block = 229; continue; }
                case 228:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i1 = -i1;
                    i7 = i7 - i1;
                    block = 230; continue;
                case 229:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).margin;
                    i1 = -i1;
                    i7 = i7 + i1;
                case 230:
                    i3 = i3 + 1;
                    block = 201; continue;
                case 231:
                    return;
            }
        }
    }
}
