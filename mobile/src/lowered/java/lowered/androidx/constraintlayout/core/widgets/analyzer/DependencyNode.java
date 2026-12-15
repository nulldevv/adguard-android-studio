package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** DependencyNode.java (androidx.constraintlayout.core.widgets.analyzer.DependencyNode) */
public final class DependencyNode {
    public boolean delegateToWidgetRun;
    /** Ljava/util/List; */
    public Object dependencies;
    public int margin;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DimensionDependency; */
    public Object marginDependency;
    public int marginFactor;
    public boolean readyToSolve;
    public boolean resolved;
    /** Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun; */
    public Object run;
    /** Ljava/util/List; */
    public Object targets;
    /** Landroidx/constraintlayout/core/widgets/analyzer/DependencyNode$Type; */
    public Object type;
    /** Landroidx/constraintlayout/core/widgets/analyzer/Dependency; */
    public Object updateDelegate;
    public int value;

    /** <init>(Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).updateDelegate = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).delegateToWidgetRun = i1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).readyToSolve = i1;
        o2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.UNKNOWN;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).type = o2;
        i2 = 1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).marginFactor = i2;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).marginDependency = o0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).resolved = i1;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).dependencies = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).targets = o0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).run = arg1;
        return;
    }

    /** addDependency(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void addDependency(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).dependencies;
                    ((api.java.util.List) o0).add(arg1);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).resolved;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.Dependency) arg1).update(arg1);
                case 2:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).targets;
        ((api.java.util.List) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).dependencies;
        ((api.java.util.List) o0).clear();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).resolved = i0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).value = i0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).readyToSolve = i0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).delegateToWidgetRun = i0;
        return;
    }

    /** name()Ljava/lang/String; */
    public static Object name(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).run;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o0).widget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getDebugName();
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).type;
                    o2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.LEFT;
                    if (o1 == o2) { block = 4; continue; }
                case 1:
                    o2 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.RIGHT;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "_VERTICAL";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 5; continue;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "_HORIZONTAL";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ":";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).type;
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }

    /** resolve(I)V */
    public static void resolve(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).resolved;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).resolved = i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).value = arg1;
                    oA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).dependencies;
                    oA1 = ((api.java.util.List) oA1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.Dependency.class);
                    ((api.androidx.constraintlayout.core.widgets.analyzer.Dependency) o0).update(o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).run;
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o1).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getDebugName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ":";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).type;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).resolved;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).value;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 3; continue;
                case 2:
                    o1 = "unresolved";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ") <t=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).targets;
                    i1 = ((api.java.util.List) o1).size();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ":d=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).dependencies;
                    i1 = ((api.java.util.List) o1).size();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ">";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** update(Landroidx/constraintlayout/core/widgets/analyzer/Dependency;)V */
    public static void update(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).targets;
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o0).resolved;
                    if (i0 != 0) { block = 1; continue; }
                case 3:
                    return;
                case 4:
                    iA1 = 1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).readyToSolve = iA1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).updateDelegate;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.Dependency) o0).update(self);
                case 6:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).delegateToWidgetRun;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).run;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) arg1).update(self);
                    return;
                case 8:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).targets;
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 9:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode.class);
                    i4 = (o3 instanceof api.androidx.constraintlayout.core.widgets.analyzer.DimensionDependency ? 1 : 0);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    block = 9; continue;
                case 12:
                    i2 = i2 + 1;
                    o1 = o3;
                    block = 9; continue;
                case 13:
                    if (o1 == null) { block = 21; continue; }
                case 14:
                    if (i2 != iA1) { block = 21; continue; }
                case 15:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).resolved;
                    if (iA1 == 0) { block = 21; continue; }
                case 16:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).marginDependency;
                    if (arg1 == null) { block = 20; continue; }
                case 17:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).resolved;
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).marginFactor;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) arg1).value;
                    i0 = i0 * iA1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).margin = i0;
                    block = 20; continue;
                case 19:
                    return;
                case 20:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o1).value;
                    i0 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).margin;
                    iA1 = iA1 + i0;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).resolve(iA1);
                case 21:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).updateDelegate;
                    if (arg1 == null) { block = 23; continue; }
                case 22:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.Dependency) arg1).update(self);
                case 23:
                    return;
            }
        }
    }
}
