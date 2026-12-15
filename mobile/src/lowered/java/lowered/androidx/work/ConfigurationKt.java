package lowered.androidx.work;

/** Configuration.kt (androidx.work.ConfigurationKt) */
public final class ConfigurationKt {
    public static final int DEFAULT_CONTENT_URI_TRIGGERS_WORKERS_LIMIT = 8;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** access$createDefaultExecutor(Z)Ljava/util/concurrent/Executor; */
    public static Object access$createDefaultExecutor(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.androidx.work.ConfigurationKt.createDefaultExecutor(arg1);
        return oA0;
    }

    /** createDefaultExecutor(Z)Ljava/util/concurrent/Executor; */
    public static Object createDefaultExecutor(int isTaskExecutor) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0;
        o0 = api.androidx.work.ConfigurationKt$createDefaultExecutor$factory$1.$allocate();
        ((api.androidx.work.ConfigurationKt$createDefaultExecutor$factory$1) o0).$init(isTaskExecutor);
        oA0 = api.java.lang.Runtime.getRuntime();
        isTaskExecutor = ((api.java.lang.Runtime) oA0).availableProcessors();
        isTaskExecutor = isTaskExecutor + -1;
        i1 = 4;
        isTaskExecutor = api.java.lang.Math.min(isTaskExecutor, i1);
        i1 = 2;
        isTaskExecutor = api.java.lang.Math.max(i1, isTaskExecutor);
        oA0 = api.java.util.concurrent.Executors.newFixedThreadPool(isTaskExecutor, o0);
        o0 = "newFixedThreadPool(\n    \u2026)),\n        factory\n    )";
        api.kotlin.jvm.internal.Intrinsics.f(oA0, o0);
        return oA0;
    }

    /** getDEFAULT_CONTENT_URI_TRIGGERS_WORKERS_LIMIT()I */
    public static int getDEFAULT_CONTENT_URI_TRIGGERS_WORKERS_LIMIT() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.work.ConfigurationKt.DEFAULT_CONTENT_URI_TRIGGERS_WORKERS_LIMIT;
        return i0;
    }
}
