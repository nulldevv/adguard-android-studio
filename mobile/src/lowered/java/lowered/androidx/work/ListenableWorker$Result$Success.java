package lowered.androidx.work;

/** ListenableWorker.java (androidx.work.ListenableWorker$Result$Success) */
public final class ListenableWorker$Result$Success {
    /** Landroidx/work/Data; */
    public Object mOutputData;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.Data.EMPTY;
        ((api.androidx.work.ListenableWorker$Result$Success) self).$init(o0);
        return;
    }

    /** <init>(Landroidx/work/Data;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.ListenableWorker$Result) self).$init();
        ((api.androidx.work.ListenableWorker$Result$Success) self).mOutputData = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.androidx.work.ListenableWorker$Result$Success.class;
                    if (o1 == o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.work.ListenableWorker$Result$Success.class);
                    o0 = ((api.androidx.work.ListenableWorker$Result$Success) self).mOutputData;
                    arg1 = ((api.androidx.work.ListenableWorker$Result$Success) arg1).mOutputData;
                    iA1 = ((api.androidx.work.Data) o0).$equals(arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getOutputData()Landroidx/work/Data; */
    public static Object getOutputData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.ListenableWorker$Result$Success) self).mOutputData;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.androidx.work.ListenableWorker$Result$Success.class;
        o0 = ((api.java.lang.Class) o0).getName();
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.androidx.work.ListenableWorker$Result$Success) self).mOutputData;
        i1 = ((api.androidx.work.Data) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Success {mOutputData=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.ListenableWorker$Result$Success) self).mOutputData;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
