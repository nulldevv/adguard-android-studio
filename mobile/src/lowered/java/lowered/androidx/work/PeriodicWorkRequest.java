package lowered.androidx.work;

/** PeriodicWorkRequest.kt (androidx.work.PeriodicWorkRequest) */
public final class PeriodicWorkRequest {
    /** Landroidx/work/PeriodicWorkRequest$Companion; */
    public static Object Companion;
    public static final long MIN_PERIODIC_FLEX_MILLIS = 300000L;
    public static final long MIN_PERIODIC_INTERVAL_MILLIS = 900000L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.work.PeriodicWorkRequest$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.work.PeriodicWorkRequest$Companion) o0).$init(o1);
        api.androidx.work.PeriodicWorkRequest.Companion = o0;
        return;
    }

    /** <init>(Landroidx/work/PeriodicWorkRequest$Builder;)V */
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
}
