package lowered.androidx.work;

/** Configuration.kt (androidx.work.Configuration) */
public final class Configuration {
    /** Landroidx/work/Configuration$Companion; */
    public static Object Companion;
    public static final int MIN_SCHEDULER_LIMIT = 20;
    /** Landroidx/work/Clock; */
    public Object clock;
    public int contentUriTriggerWorkersLimit;
    public String defaultProcessName;
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Landroidx/core/util/Consumer; */
    public Object initializationExceptionHandler;
    /** Landroidx/work/InputMergerFactory; */
    public Object inputMergerFactory;
    public boolean isUsingDefaultTaskExecutor;
    public int maxJobSchedulerId;
    public int maxSchedulerLimit;
    public int minJobSchedulerId;
    public int minimumLoggingLevel;
    /** Landroidx/work/RunnableScheduler; */
    public Object runnableScheduler;
    /** Landroidx/core/util/Consumer; */
    public Object schedulingExceptionHandler;
    /** Ljava/util/concurrent/Executor; */
    public Object taskExecutor;
    /** Landroidx/work/WorkerFactory; */
    public Object workerFactory;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.work.Configuration$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.work.Configuration$Companion) o0).$init(o1);
        api.androidx.work.Configuration.Companion = o0;
        return;
    }

    /** <init>(Landroidx/work/Configuration$Builder;)V */
    public static void initialize(Object self, Object builder) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.f(builder, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getExecutor$work_runtime_release();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.ConfigurationKt.access$createDefaultExecutor(i1);
                case 2:
                    ((api.androidx.work.Configuration) self).executor = o0;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getTaskExecutor$work_runtime_release();
                    i2 = 1;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i1 = i2;
                case 4:
                    ((api.androidx.work.Configuration) self).isUsingDefaultTaskExecutor = i1;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getTaskExecutor$work_runtime_release();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.work.ConfigurationKt.access$createDefaultExecutor(i2);
                case 6:
                    ((api.androidx.work.Configuration) self).taskExecutor = o0;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getClock$work_runtime_release();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.androidx.work.SystemClock.$allocate();
                    ((api.androidx.work.SystemClock) o0).$init();
                case 8:
                    ((api.androidx.work.Configuration) self).clock = o0;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getWorkerFactory$work_runtime_release();
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.androidx.work.WorkerFactory.getDefaultWorkerFactory();
                    o1 = "getDefaultWorkerFactory()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 10:
                    ((api.androidx.work.Configuration) self).workerFactory = o0;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getInputMergerFactory$work_runtime_release();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o0 = api.androidx.work.NoOpInputMergerFactory.INSTANCE;
                case 12:
                    ((api.androidx.work.Configuration) self).inputMergerFactory = o0;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getRunnableScheduler$work_runtime_release();
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = api.androidx.work.impl.DefaultRunnableScheduler.$allocate();
                    ((api.androidx.work.impl.DefaultRunnableScheduler) o0).$init();
                case 14:
                    ((api.androidx.work.Configuration) self).runnableScheduler = o0;
                    i0 = ((api.androidx.work.Configuration$Builder) builder).getLoggingLevel$work_runtime_release();
                    ((api.androidx.work.Configuration) self).minimumLoggingLevel = i0;
                    i0 = ((api.androidx.work.Configuration$Builder) builder).getMinJobSchedulerId$work_runtime_release();
                    ((api.androidx.work.Configuration) self).minJobSchedulerId = i0;
                    i0 = ((api.androidx.work.Configuration$Builder) builder).getMaxJobSchedulerId$work_runtime_release();
                    ((api.androidx.work.Configuration) self).maxJobSchedulerId = i0;
                    i0 = ((api.androidx.work.Configuration$Builder) builder).getMaxSchedulerLimit$work_runtime_release();
                    ((api.androidx.work.Configuration) self).maxSchedulerLimit = i0;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getInitializationExceptionHandler$work_runtime_release();
                    ((api.androidx.work.Configuration) self).initializationExceptionHandler = o0;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getSchedulingExceptionHandler$work_runtime_release();
                    ((api.androidx.work.Configuration) self).schedulingExceptionHandler = o0;
                    o0 = ((api.androidx.work.Configuration$Builder) builder).getDefaultProcessName$work_runtime_release();
                    ((api.androidx.work.Configuration) self).defaultProcessName = o0;
                    iA1 = ((api.androidx.work.Configuration$Builder) builder).getContentUriTriggerWorkersLimit$work_runtime_release();
                    ((api.androidx.work.Configuration) self).contentUriTriggerWorkersLimit = iA1;
                    return;
            }
        }
    }

    /** getClock()Landroidx/work/Clock; */
    public static Object getClock(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).clock;
        return o0;
    }

    /** getContentUriTriggerWorkersLimit()I */
    public static int getContentUriTriggerWorkersLimit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Configuration) self).contentUriTriggerWorkersLimit;
        return i0;
    }

    /** getDefaultProcessName()Ljava/lang/String; */
    public static Object getDefaultProcessName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).defaultProcessName;
        return o0;
    }

    /** getExecutor()Ljava/util/concurrent/Executor; */
    public static Object getExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).executor;
        return o0;
    }

    /** getInitializationExceptionHandler()Landroidx/core/util/Consumer; */
    public static Object getInitializationExceptionHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).initializationExceptionHandler;
        return o0;
    }

    /** getInputMergerFactory()Landroidx/work/InputMergerFactory; */
    public static Object getInputMergerFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).inputMergerFactory;
        return o0;
    }

    /** getMaxJobSchedulerId()I */
    public static int getMaxJobSchedulerId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Configuration) self).maxJobSchedulerId;
        return i0;
    }

    /** getMaxSchedulerLimit()I */
    public static int getMaxSchedulerLimit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Configuration) self).maxSchedulerLimit;
        return i0;
    }

    /** getMinJobSchedulerId()I */
    public static int getMinJobSchedulerId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Configuration) self).minJobSchedulerId;
        return i0;
    }

    /** getMinimumLoggingLevel()I */
    public static int getMinimumLoggingLevel(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Configuration) self).minimumLoggingLevel;
        return i0;
    }

    /** getRunnableScheduler()Landroidx/work/RunnableScheduler; */
    public static Object getRunnableScheduler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).runnableScheduler;
        return o0;
    }

    /** getSchedulingExceptionHandler()Landroidx/core/util/Consumer; */
    public static Object getSchedulingExceptionHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).schedulingExceptionHandler;
        return o0;
    }

    /** getTaskExecutor()Ljava/util/concurrent/Executor; */
    public static Object getTaskExecutor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).taskExecutor;
        return o0;
    }

    /** getWorkerFactory()Landroidx/work/WorkerFactory; */
    public static Object getWorkerFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.Configuration) self).workerFactory;
        return o0;
    }

    /** isUsingDefaultTaskExecutor()Z */
    public static int isUsingDefaultTaskExecutor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.Configuration) self).isUsingDefaultTaskExecutor;
        return i0;
    }
}
