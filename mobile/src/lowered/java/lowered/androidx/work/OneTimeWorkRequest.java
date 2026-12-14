package lowered.androidx.work;

/** androidx.work.OneTimeWorkRequest */
public final class OneTimeWorkRequest {
    /** Landroidx/work/OneTimeWorkRequest$Companion; */
    public static Object Companion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.work.OneTimeWorkRequest$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.work.OneTimeWorkRequest$Companion) o0).$init(o1);
        api.androidx.work.OneTimeWorkRequest.Companion = o0;
        return;
    }

    /** <init>(Landroidx/work/OneTimeWorkRequest$Builder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.androidx.work.WorkRequest$Builder) arg1).getId$work_runtime_release();
        o1 = ((api.androidx.work.WorkRequest$Builder) arg1).getWorkSpec$work_runtime_release();
        arg1 = ((api.androidx.work.WorkRequest$Builder) arg1).getTags$work_runtime_release();
        ((api.androidx.work.WorkRequest) self).$init(o0, o1, arg1);
        return;
    }

    /** from(Ljava/lang/Class;)Landroidx/work/OneTimeWorkRequest; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.OneTimeWorkRequest.Companion;
        arg1 = ((api.androidx.work.OneTimeWorkRequest$Companion) o0).from(arg1);
        return arg1;
    }

    /** from(Ljava/util/List;)Ljava/util/List; */
    public static Object from$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.OneTimeWorkRequest.Companion;
        arg1 = ((api.androidx.work.OneTimeWorkRequest$Companion) o0).from$2(arg1);
        return arg1;
    }
}
