package androidx.work.impl;

/** WorkManagerImplExt.kt */
final class WorkManagerImplExtKt$WorkManagerImpl$1 extends kotlin.jvm.internal.n implements B6.r {
    public static final androidx.work.impl.WorkManagerImplExtKt$WorkManagerImpl$1 INSTANCE;

    static {
        androidx.work.impl.WorkManagerImplExtKt$WorkManagerImpl$1 item = new androidx.work.impl.WorkManagerImplExtKt$WorkManagerImpl$1();
        INSTANCE = item;
    }

    public WorkManagerImplExtKt$WorkManagerImpl$1() {
        super(6, androidx.work.impl.WorkManagerImplExtKt.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
    }

    public Object invoke(Object object, Object object2, Object object3, Object object4, Object object5, Object object6) {
        android.content.Context context = (android.content.Context) object;
        androidx.work.Configuration configuration = (androidx.work.Configuration) object2;
        androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor = (androidx.work.impl.utils.taskexecutor.TaskExecutor) object3;
        androidx.work.impl.WorkDatabase workDatabase = (androidx.work.impl.WorkDatabase) object4;
        androidx.work.impl.constraints.trackers.Trackers trackers = (androidx.work.impl.constraints.trackers.Trackers) object5;
        androidx.work.impl.Processor processor = (androidx.work.impl.Processor) object6;
        java.util.List list = this.invoke(context, configuration, taskExecutor, workDatabase, trackers, processor);
        return list;
    }

    public final java.util.List invoke(android.content.Context p0, androidx.work.Configuration p1, androidx.work.impl.utils.taskexecutor.TaskExecutor p2, androidx.work.impl.WorkDatabase p3, androidx.work.impl.constraints.trackers.Trackers p4, androidx.work.impl.Processor p5) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        kotlin.jvm.internal.p.f((Object) p2, "p2");
        kotlin.jvm.internal.p.f((Object) p3, "p3");
        kotlin.jvm.internal.p.f((Object) p4, "p4");
        kotlin.jvm.internal.p.f((Object) p5, "p5");
        return androidx.work.impl.WorkManagerImplExtKt.access$createSchedulers(p0, p1, p2, p3, p4, p5);
    }
}
