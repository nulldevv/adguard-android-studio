package lowered.androidx.constraintlayout.core;

/** androidx.constraintlayout.core.LinearSystem$ValuesRow */
public final class LinearSystem$ValuesRow {
    /** Landroidx/constraintlayout/core/LinearSystem; */
    public Object this$0;

    /** <init>(Landroidx/constraintlayout/core/LinearSystem;Landroidx/constraintlayout/core/Cache;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.core.LinearSystem$ValuesRow) self).this$0 = arg1;
        ((api.androidx.constraintlayout.core.ArrayRow) self).$init();
        arg1 = api.androidx.constraintlayout.core.SolverVariableValues.$allocate();
        ((api.androidx.constraintlayout.core.SolverVariableValues) arg1).$init(self, arg2);
        ((api.androidx.constraintlayout.core.ArrayRow) self).variables = arg1;
        return;
    }
}
