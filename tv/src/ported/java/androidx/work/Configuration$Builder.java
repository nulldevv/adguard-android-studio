package androidx.work;

/** Configuration.kt */
public final class Configuration$Builder {
    private androidx.work.Clock clock;
    private int contentUriTriggerWorkersLimit;
    private String defaultProcessName;
    private java.util.concurrent.Executor executor;
    private androidx.core.util.Consumer initializationExceptionHandler;
    private androidx.work.InputMergerFactory inputMergerFactory;
    private int loggingLevel;
    private int maxJobSchedulerId;
    private int maxSchedulerLimit;
    private int minJobSchedulerId;
    private androidx.work.RunnableScheduler runnableScheduler;
    private androidx.core.util.Consumer schedulingExceptionHandler;
    private java.util.concurrent.Executor taskExecutor;
    private androidx.work.WorkerFactory workerFactory;

    public Configuration$Builder() {
        this.loggingLevel = 4;
        this.maxJobSchedulerId = 0x7fffffff;
        this.maxSchedulerLimit = 20;
        int value = androidx.work.ConfigurationKt.getDEFAULT_CONTENT_URI_TRIGGERS_WORKERS_LIMIT();
        this.contentUriTriggerWorkersLimit = value;
    }

    public Configuration$Builder(androidx.work.Configuration configuration) {
        kotlin.jvm.internal.p.f((Object) configuration, "configuration");
        this.loggingLevel = 4;
        this.maxJobSchedulerId = 0x7fffffff;
        this.maxSchedulerLimit = 20;
        int value = androidx.work.ConfigurationKt.getDEFAULT_CONTENT_URI_TRIGGERS_WORKERS_LIMIT();
        this.contentUriTriggerWorkersLimit = value;
        java.util.concurrent.Executor executor = configuration.getExecutor();
        this.executor = executor;
        androidx.work.WorkerFactory workerFactory = configuration.getWorkerFactory();
        this.workerFactory = workerFactory;
        androidx.work.InputMergerFactory inputMergerFactory = configuration.getInputMergerFactory();
        this.inputMergerFactory = inputMergerFactory;
        java.util.concurrent.Executor executor2 = configuration.getTaskExecutor();
        this.taskExecutor = executor2;
        androidx.work.Clock clock = configuration.getClock();
        this.clock = clock;
        int value2 = configuration.getMinimumLoggingLevel();
        this.loggingLevel = value2;
        int value3 = configuration.getMinJobSchedulerId();
        this.minJobSchedulerId = value3;
        int value4 = configuration.getMaxJobSchedulerId();
        this.maxJobSchedulerId = value4;
        int value5 = configuration.getMaxSchedulerLimit();
        this.maxSchedulerLimit = value5;
        androidx.work.RunnableScheduler runnableScheduler = configuration.getRunnableScheduler();
        this.runnableScheduler = runnableScheduler;
        androidx.core.util.Consumer consumer = configuration.getInitializationExceptionHandler();
        this.initializationExceptionHandler = consumer;
        androidx.core.util.Consumer consumer2 = configuration.getSchedulingExceptionHandler();
        this.schedulingExceptionHandler = consumer2;
        String text = configuration.getDefaultProcessName();
        this.defaultProcessName = text;
    }

    public final androidx.work.Configuration build() {
        return new androidx.work.Configuration(this);
    }

    public final androidx.work.Clock getClock$work_runtime_release() {
        return this.clock;
    }

    public final int getContentUriTriggerWorkersLimit$work_runtime_release() {
        return this.contentUriTriggerWorkersLimit;
    }

    public final String getDefaultProcessName$work_runtime_release() {
        return this.defaultProcessName;
    }

    public final java.util.concurrent.Executor getExecutor$work_runtime_release() {
        return this.executor;
    }

    public final androidx.core.util.Consumer getInitializationExceptionHandler$work_runtime_release() {
        return this.initializationExceptionHandler;
    }

    public final androidx.work.InputMergerFactory getInputMergerFactory$work_runtime_release() {
        return this.inputMergerFactory;
    }

    public final int getLoggingLevel$work_runtime_release() {
        return this.loggingLevel;
    }

    public final int getMaxJobSchedulerId$work_runtime_release() {
        return this.maxJobSchedulerId;
    }

    public final int getMaxSchedulerLimit$work_runtime_release() {
        return this.maxSchedulerLimit;
    }

    public final int getMinJobSchedulerId$work_runtime_release() {
        return this.minJobSchedulerId;
    }

    public final androidx.work.RunnableScheduler getRunnableScheduler$work_runtime_release() {
        return this.runnableScheduler;
    }

    public final androidx.core.util.Consumer getSchedulingExceptionHandler$work_runtime_release() {
        return this.schedulingExceptionHandler;
    }

    public final java.util.concurrent.Executor getTaskExecutor$work_runtime_release() {
        return this.taskExecutor;
    }

    public final androidx.work.WorkerFactory getWorkerFactory$work_runtime_release() {
        return this.workerFactory;
    }

    public final androidx.work.Configuration$Builder setClock(androidx.work.Clock clock) {
        kotlin.jvm.internal.p.f((Object) clock, "clock");
        this.clock = clock;
        return this;
    }

    public final void setClock$work_runtime_release(androidx.work.Clock clock) {
        this.clock = clock;
    }

    public final androidx.work.Configuration$Builder setContentUriTriggerWorkersLimit(int value) {
        int value2 = Math.max(value, 0);
        this.contentUriTriggerWorkersLimit = value2;
        return this;
    }

    public final void setContentUriTriggerWorkersLimit$work_runtime_release(int value) {
        this.contentUriTriggerWorkersLimit = value;
    }

    public final androidx.work.Configuration$Builder setDefaultProcessName(String processName) {
        kotlin.jvm.internal.p.f((Object) processName, "processName");
        this.defaultProcessName = processName;
        return this;
    }

    public final void setDefaultProcessName$work_runtime_release(String text) {
        this.defaultProcessName = text;
    }

    public final androidx.work.Configuration$Builder setExecutor(java.util.concurrent.Executor executor) {
        kotlin.jvm.internal.p.f((Object) executor, "executor");
        this.executor = executor;
        return this;
    }

    public final void setExecutor$work_runtime_release(java.util.concurrent.Executor executor) {
        this.executor = executor;
    }

    public final androidx.work.Configuration$Builder setInitializationExceptionHandler(androidx.core.util.Consumer exceptionHandler) {
        kotlin.jvm.internal.p.f((Object) exceptionHandler, "exceptionHandler");
        this.initializationExceptionHandler = exceptionHandler;
        return this;
    }

    public final void setInitializationExceptionHandler$work_runtime_release(androidx.core.util.Consumer consumer) {
        this.initializationExceptionHandler = consumer;
    }

    public final androidx.work.Configuration$Builder setInputMergerFactory(androidx.work.InputMergerFactory inputMergerFactory) {
        kotlin.jvm.internal.p.f((Object) inputMergerFactory, "inputMergerFactory");
        this.inputMergerFactory = inputMergerFactory;
        return this;
    }

    public final void setInputMergerFactory$work_runtime_release(androidx.work.InputMergerFactory inputMergerFactory) {
        this.inputMergerFactory = inputMergerFactory;
    }

    public final androidx.work.Configuration$Builder setJobSchedulerJobIdRange(int value, int value2) {
        int value3 = (value2 - value);
        if (value3 < 1000) {
            String text = "WorkManager needs a range of at least 1000 job ids.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        this.minJobSchedulerId = value;
        this.maxJobSchedulerId = value2;
        return this;
    }

    public final void setLoggingLevel$work_runtime_release(int value) {
        this.loggingLevel = value;
    }

    public final void setMaxJobSchedulerId$work_runtime_release(int value) {
        this.maxJobSchedulerId = value;
    }

    public final androidx.work.Configuration$Builder setMaxSchedulerLimit(int value) {
        if (value < 20) {
            String text = "WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int value2 = Math.min(value, 50);
        this.maxSchedulerLimit = value2;
        return this;
    }

    public final void setMaxSchedulerLimit$work_runtime_release(int value) {
        this.maxSchedulerLimit = value;
    }

    public final void setMinJobSchedulerId$work_runtime_release(int value) {
        this.minJobSchedulerId = value;
    }

    public final androidx.work.Configuration$Builder setMinimumLoggingLevel(int value) {
        this.loggingLevel = value;
        return this;
    }

    public final androidx.work.Configuration$Builder setRunnableScheduler(androidx.work.RunnableScheduler runnableScheduler) {
        kotlin.jvm.internal.p.f((Object) runnableScheduler, "runnableScheduler");
        this.runnableScheduler = runnableScheduler;
        return this;
    }

    public final void setRunnableScheduler$work_runtime_release(androidx.work.RunnableScheduler runnableScheduler) {
        this.runnableScheduler = runnableScheduler;
    }

    public final androidx.work.Configuration$Builder setSchedulingExceptionHandler(androidx.core.util.Consumer schedulingExceptionHandler) {
        kotlin.jvm.internal.p.f((Object) schedulingExceptionHandler, "schedulingExceptionHandler");
        this.schedulingExceptionHandler = schedulingExceptionHandler;
        return this;
    }

    public final void setSchedulingExceptionHandler$work_runtime_release(androidx.core.util.Consumer consumer) {
        this.schedulingExceptionHandler = consumer;
    }

    public final androidx.work.Configuration$Builder setTaskExecutor(java.util.concurrent.Executor taskExecutor) {
        kotlin.jvm.internal.p.f((Object) taskExecutor, "taskExecutor");
        this.taskExecutor = taskExecutor;
        return this;
    }

    public final void setTaskExecutor$work_runtime_release(java.util.concurrent.Executor executor) {
        this.taskExecutor = executor;
    }

    public final androidx.work.Configuration$Builder setWorkerFactory(androidx.work.WorkerFactory workerFactory) {
        kotlin.jvm.internal.p.f((Object) workerFactory, "workerFactory");
        this.workerFactory = workerFactory;
        return this;
    }

    public final void setWorkerFactory$work_runtime_release(androidx.work.WorkerFactory workerFactory) {
        this.workerFactory = workerFactory;
    }
}
