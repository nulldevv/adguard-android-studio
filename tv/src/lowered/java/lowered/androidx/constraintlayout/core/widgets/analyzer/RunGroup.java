package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** RunGroup.java (androidx.constraintlayout.core.widgets.analyzer.RunGroup) */
public final class RunGroup {
    public static final int BASELINE = 2;
    public static final int END = 1;
    public static int START;
    public static int index;
    public int direction;
    public boolean dual;
    /** Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun; */
    public Object firstRun;
    public int groupIndex;
    /** Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun; */
    public Object lastRun;
    public int position;
    /** Ljava/util/ArrayList; */
    public Object runs;

    /** <init>(Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).position = i0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).dual = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun = o0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).lastRun = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).runs = o0;
        i0 = api.androidx.constraintlayout.core.widgets.analyzer.RunGroup.index;
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).groupIndex = i0;
        i0 = i0 + 1;
        api.androidx.constraintlayout.core.widgets.analyzer.RunGroup.index = i0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun = arg1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).lastRun = arg1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).direction = arg2;
        return;
    }

    /** defineTerminalWidget(Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun;I)Z */
    public static int defineTerminalWidget(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).isTerminalWidget;
                    i0 = ((byte[]) o0)[arg2];
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).run;
                    if (o3 != arg1) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).start;
                    if (o2 != o3) { block = 3; continue; }
                case 8:
                    i3 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.ChainRun ? 1 : 0);
                    if (i3 == 0) { block = 12; continue; }
                case 9:
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.ChainRun.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o3).widgets;
                    o3 = ((api.java.util.ArrayList) o3).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).defineTerminalWidget(o4, arg2);
                    block = 10; continue;
                case 12:
                    i3 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences ? 1 : 0);
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isTerminalWidget;
                    ((byte[]) o3)[arg2] = (byte) i1;
                case 14:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).run;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).defineTerminalWidget(o2, arg2);
                    block = 3; continue;
                case 15:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).dependencies;
                    o0 = ((api.java.util.List) o0).iterator();
                case 16:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 28; continue; }
                case 17:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i3 == 0) { block = 16; continue; }
                case 18:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).run;
                    if (o3 != arg1) { block = 20; continue; }
                case 19:
                    block = 16; continue;
                case 20:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o3).start;
                    if (o2 != o3) { block = 16; continue; }
                case 21:
                    i3 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.ChainRun ? 1 : 0);
                    if (i3 == 0) { block = 25; continue; }
                case 22:
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.ChainRun.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.ChainRun) o3).widgets;
                    o3 = ((api.java.util.ArrayList) o3).iterator();
                case 23:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 27; continue; }
                case 24:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).defineTerminalWidget(o4, arg2);
                    block = 23; continue;
                case 25:
                    i3 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences ? 1 : 0);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isTerminalWidget;
                    ((byte[]) o3)[arg2] = (byte) i1;
                case 27:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o2).run;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).defineTerminalWidget(o2, arg2);
                    block = 16; continue;
                case 28:
                    return i1;
            }
        }
    }

    /** traverseEnd(Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;J)J */
    public static long traverseEnd(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i6 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).run;
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).dependencies;
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 0;
                    o2 = null;
                    l3 = arg2;
                case 3:
                    if (i2 >= i1) { block = 9; continue; }
                case 4:
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).dependencies;
                    o5 = ((api.java.util.List) o5).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i6 = (o5 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i6 == 0) { block = 8; continue; }
                case 5:
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).run;
                    if (o6 != o0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).margin;
                    l6 = (long) i6;
                    l6 = l6 + arg2;
                    l5 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).traverseEnd(o5, l6);
                    l3 = api.java.lang.Math.min(l3, l5);
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    if (arg1 != o1) { block = 11; continue; }
                case 10:
                    l1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).getWrapDimension();
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    arg2 = arg2 - l1;
                    l1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).traverseEnd(arg1, arg2);
                    l1 = api.java.lang.Math.min(l3, l1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                    l3 = (long) iA1;
                    arg2 = arg2 - l3;
                    l3 = api.java.lang.Math.min(l1, arg2);
                case 11:
                    return l3;
            }
        }
    }

    /** traverseStart(Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode;J)J */
    public static long traverseStart(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i6 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).run;
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HelperReferences ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).dependencies;
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 0;
                    o2 = null;
                    l3 = arg2;
                case 3:
                    if (i2 >= i1) { block = 9; continue; }
                case 4:
                    o5 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).dependencies;
                    o5 = ((api.java.util.List) o5).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    i6 = (o5 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode ? 1 : 0);
                    if (i6 == 0) { block = 8; continue; }
                case 5:
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).run;
                    if (o6 != o0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o5).margin;
                    l6 = (long) i6;
                    l6 = l6 + arg2;
                    l5 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).traverseStart(o5, l6);
                    l3 = api.java.lang.Math.max(l3, l5);
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    if (arg1 != o1) { block = 11; continue; }
                case 10:
                    l1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).getWrapDimension();
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    arg2 = arg2 + l1;
                    l1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).traverseStart(arg1, arg2);
                    l1 = api.java.lang.Math.max(l3, l1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                    l3 = (long) iA1;
                    arg2 = arg2 - l3;
                    l3 = api.java.lang.Math.max(l1, arg2);
                case 11:
                    return l3;
            }
        }
    }

    /** add(Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).runs;
        ((api.java.util.ArrayList) o0).add(arg1);
        ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).lastRun = arg1;
        return;
    }

    /** computeWrapSize(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;I)J */
    public static long computeWrapSize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o8 = null, oA2 = null;
        int i0 = 0, i1 = 0, i8 = 0, i9 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.ChainRun ? 1 : 0);
                    l2 = 0L;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.ChainRun.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).orientation;
                    if (i1 == arg2) { block = 8; continue; }
                case 2:
                    return l2;
                case 3:
                    if (arg2 != 0) { block = 6; continue; }
                case 4:
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun ? 1 : 0);
                    if (i1 != 0) { block = 8; continue; }
                case 5:
                    return l2;
                case 6:
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun ? 1 : 0);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return l2;
                case 8:
                    if (arg2 != 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalRun;
                case 10:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).start;
                    block = 12; continue;
                case 11:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).verticalRun;
                    block = 10; continue;
                case 12:
                    if (arg2 != 0) { block = 15; continue; }
                case 13:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).horizontalRun;
                case 14:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    block = 16; continue;
                case 15:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).verticalRun;
                    block = 14; continue;
                case 16:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).targets;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).end;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).targets;
                    iA1 = ((api.java.util.List) o1).contains(arg1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    l4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).getWrapDimension();
                    if (i0 == 0) { block = 26; continue; }
                case 17:
                    if (iA1 == 0) { block = 26; continue; }
                case 18:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    l0 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).traverseStart(arg1, l2);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    l6 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).traverseEnd(arg1, l2);
                    l0 = l0 - l4;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    o8 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    i8 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o8).margin;
                    i9 = -i8;
                    l9 = (long) i9;
                    i9 = Long.compare(l0, l9);
                    if (i9 < 0) { block = 20; continue; }
                case 19:
                    l8 = (long) i8;
                    l0 = l0 + l8;
                case 20:
                    l6 = -l6;
                    l6 = l6 - l4;
                    o8 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    i8 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o8).margin;
                    l9 = (long) i8;
                    l6 = l6 - l9;
                    l9 = (long) i8;
                    i9 = Long.compare(l6, l9);
                    if (i9 < 0) { block = 22; continue; }
                case 21:
                    l8 = (long) i8;
                    l6 = l6 - l8;
                case 22:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).widget;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getBiasPercent(arg2));
                    arg2 = 0;
                    oA2 = null;
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(arg2));
                    i8 = 0x3f800000;
                    if (arg2 <= 0) { block = 24; continue; }
                case 23:
                    arg2 = Float.floatToRawIntBits((float) l6);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(iA1));
                    i0 = Float.floatToRawIntBits((float) l0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(iA1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i0));
                    l2 = (long) Float.intBitsToFloat(arg2);
                case 24:
                    arg2 = Float.floatToRawIntBits((float) l2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(iA1));
                    i1 = 0x3f000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    l2 = (long) Float.intBitsToFloat(i0);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(iA1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i8));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i1));
                    lA1 = (long) Float.intBitsToFloat(arg2);
                    l2 = l2 + l4;
                    l2 = l2 + lA1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA2).margin;
                    l0 = (long) arg2;
                    l0 = l0 + l2;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                case 25:
                    lA1 = (long) iA1;
                    l0 = l0 - lA1;
                    block = 31; continue;
                case 26:
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                    l0 = (long) arg2;
                    lA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).traverseStart(arg1, l0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).start;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin;
                    l0 = (long) i0;
                    l0 = l0 + l4;
                    l0 = api.java.lang.Math.max(lA1, l0);
                    block = 31; continue;
                case 28:
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                    l0 = (long) arg2;
                    lA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).traverseEnd(arg1, l0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).end;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).margin;
                    i0 = -i0;
                    l0 = (long) i0;
                    l0 = l0 + l4;
                    lA1 = -lA1;
                    l0 = api.java.lang.Math.max(lA1, l0);
                    block = 31; continue;
                case 30:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).start;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) oA2).margin;
                    l0 = (long) arg2;
                    lA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).getWrapDimension();
                    l0 = l0 + lA1;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).end;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).margin;
                    block = 25; continue;
                case 31:
                    return l0;
            }
        }
    }

    /** defineTerminalWidgets(ZZ)V */
    public static void defineTerminalWidgets(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    i0 = (oA1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).defineTerminalWidget(oA1, i0);
                case 3:
                    if (arg2 == 0) { block = 6; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).firstRun;
                    arg2 = (oA1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun ? 1 : 0);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = 1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.RunGroup) self).defineTerminalWidget(oA1, arg2);
                case 6:
                    return;
            }
        }
    }
}
