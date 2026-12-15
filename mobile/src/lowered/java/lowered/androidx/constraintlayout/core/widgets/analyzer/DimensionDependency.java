package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** DimensionDependency.java (androidx.constraintlayout.core.widgets.analyzer.DimensionDependency) */
public final class DimensionDependency {
    public int wrapValue;

    /** <init>(Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).$init(arg1);
                    iA1 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.HORIZONTAL_DIMENSION;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).type = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type.VERTICAL_DIMENSION;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) self).type = arg1;
                case 3:
                    return;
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
}
