package lowered.androidx.work;

/** Operation.java (androidx.work.Operation) */
public abstract class Operation {
    /** Landroidx/work/Operation$State$IN_PROGRESS; */
    public static Object IN_PROGRESS;
    /** Landroidx/work/Operation$State$SUCCESS; */
    public static Object SUCCESS;

    /** getResult()LW4/a; */
    public abstract Object getResult();

    /** getState()Landroidx/lifecycle/LiveData; */
    public abstract Object getState();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.work.Operation$State$SUCCESS.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.work.Operation$State$SUCCESS) o0).$init(o1);
        api.androidx.work.Operation.SUCCESS = o0;
        o0 = api.androidx.work.Operation$State$IN_PROGRESS.$allocate();
        ((api.androidx.work.Operation$State$IN_PROGRESS) o0).$init(o1);
        api.androidx.work.Operation.IN_PROGRESS = o0;
        return;
    }
}
