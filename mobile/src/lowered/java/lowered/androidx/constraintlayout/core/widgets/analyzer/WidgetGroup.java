package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** WidgetGroup.java (androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) */
public final class WidgetGroup {
    public static boolean DEBUG;
    public static int count;
    public boolean authoritative;
    public int id;
    public int moveTo;
    public int orientation;
    /** Ljava/util/ArrayList; */
    public Object results;
    /** Ljava/util/ArrayList; */
    public Object widgets;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).authoritative = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).results = o0;
        i0 = -1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).moveTo = i0;
        i0 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.count;
        i1 = i0 + 1;
        api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.count = i1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).id = i0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).orientation = arg1;
        return;
    }

    /** contains(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
        iA1 = ((api.java.util.ArrayList) o0).contains(arg1);
        return iA1;
    }

    /** getOrientationString()Ljava/lang/String; */
    public static Object getOrientationString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).orientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "Horizontal";
                    return o0;
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = "Vertical";
                    return o0;
                case 4:
                    i1 = 2;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = "Both";
                    return o0;
                case 6:
                    o0 = "Unknown";
                    return o0;
            }
        }
    }

    /** measureWrap(ILandroidx/constraintlayout/core/widgets/ConstraintWidget;)I */
    public static int measureWrap(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getDimensionBehaviour(arg1);
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    if (o0 == o1) { block = 5; continue; }
                case 2:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = -1;
                    return arg1;
                case 5:
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getWidth();
                    block = 8; continue;
                case 7:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHeight();
                case 8:
                    return arg1;
            }
        }
    }

    /** solverMeasure(Landroidx/constraintlayout/core/LinearSystem;Ljava/util/ArrayList;I)I */
    public static int solverMeasure(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.java.util.ArrayList) arg2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getParent();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).reset();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).addToSolver(arg1, i0);
                    i2 = i0;
                case 1:
                    i3 = ((api.java.util.ArrayList) arg2).size();
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.ArrayList) arg2).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).addToSolver(arg1, i0);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    if (arg3 != 0) { block = 6; continue; }
                case 4:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mHorizontalChainsSize;
                    if (i2 <= 0) { block = 6; continue; }
                case 5:
                    api.androidx.constraintlayout.core.widgets.Chain.applyChainConstraints(o1, arg1, arg2, i0);
                case 6:
                    i2 = 1;
                    if (arg3 != i2) { block = 9; continue; }
                case 7:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mVerticalChainsSize;
                    if (i3 <= 0) { block = 9; continue; }
                case 8:
                    api.androidx.constraintlayout.core.widgets.Chain.applyChainConstraints(o1, arg1, arg2, i2);
                case 9:
                    try {
                        ((api.androidx.constraintlayout.core.LinearSystem) arg1).minimize();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = caughtError;
                    ((api.java.lang.Throwable) o2).printStackTrace();
                case 12:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).results = o2;
                case 13:
                    i2 = ((api.java.util.ArrayList) arg2).size();
                    if (i0 >= i2) { block = 15; continue; }
                case 14:
                    o2 = ((api.java.util.ArrayList) arg2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o3 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup$MeasureResult.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup$MeasureResult) o3).$init(self, o2, arg1, arg3);
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).results;
                    ((api.java.util.ArrayList) o2).add(o3);
                    i0 = i0 + 1;
                    block = 13; continue;
                case 15:
                    if (arg3 != 0) { block = 18; continue; }
                case 16:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mLeft;
                    iA2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(arg2);
                    oA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mRight;
                    arg3 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(oA3);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).reset();
                case 17:
                    arg3 = arg3 - iA2;
                    return arg3;
                case 18:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mTop;
                    iA2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(arg2);
                    oA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mBottom;
                    arg3 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).getObjectVariableValue(oA3);
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).reset();
                    block = 17; continue;
            }
        }
    }

    /** add(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).results;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).authoritative;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).results;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).results;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup$MeasureResult.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup$MeasureResult) o1).apply();
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** cleanup(Ljava/util/ArrayList;)V */
    public static void cleanup(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).moveTo;
                    i2 = -1;
                    if (i1 == i2) { block = 7; continue; }
                case 1:
                    if (i0 <= 0) { block = 7; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.ArrayList) arg1).size();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.ArrayList) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup.class);
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).moveTo;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) o2).id;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    i3 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).orientation;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).moveTo(i3, o2);
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.java.util.ArrayList) arg1).remove(self);
                case 9:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
        ((api.java.util.ArrayList) o0).clear();
        return;
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).id;
        return i0;
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).orientation;
        return i0;
    }

    /** intersectWith(Landroidx/constraintlayout/core/widgets/analyzer/WidgetGroup;)Z */
    public static int intersectWith(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg1).contains(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** isAuthoritative()Z */
    public static int isAuthoritative(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).authoritative;
        return i0;
    }

    /** measureWrap(Landroidx/constraintlayout/core/LinearSystem;I)I */
    public static int measureWrap$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).solverMeasure(arg1, o0, arg2);
                    return iA1;
            }
        }
    }

    /** moveTo(ILandroidx/constraintlayout/core/widgets/analyzer/WidgetGroup;)V */
    public static void moveTo(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg2).add(o1);
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg2).getId();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).horizontalGroup = i2;
                    block = 1; continue;
                case 4:
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg2).getId();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).verticalGroup = i2;
                    block = 1; continue;
                case 5:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) arg2).id;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).moveTo = arg1;
                    return;
            }
        }
    }

    /** setAuthoritative(Z)V */
    public static void setAuthoritative(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).authoritative = arg1;
        return;
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).orientation = arg1;
        return;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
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
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).getOrientationString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).id;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "] <";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetGroup) self).widgets;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getDebugName();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 1; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " >";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
