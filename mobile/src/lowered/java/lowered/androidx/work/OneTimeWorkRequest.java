package lowered.androidx.work;

/** OneTimeWorkRequest.kt (androidx.work.OneTimeWorkRequest) */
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
    public static void initialize(Object self, Object builder) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
        o0 = ((api.androidx.work.WorkRequest$Builder) builder).getId$work_runtime_release();
        o1 = ((api.androidx.work.WorkRequest$Builder) builder).getWorkSpec$work_runtime_release();
        builder = ((api.androidx.work.WorkRequest$Builder) builder).getTags$work_runtime_release();
        ((api.androidx.work.WorkRequest) self).$init(o0, o1, builder);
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
        arg1 = ((api.androidx.work.OneTimeWorkRequest$Companion) o0).from2(arg1);
        return arg1;
    }
}
