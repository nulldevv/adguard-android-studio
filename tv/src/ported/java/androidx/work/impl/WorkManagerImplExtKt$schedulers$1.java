package androidx.work.impl;

/** WorkManagerImplExt.kt */
final class WorkManagerImplExtKt$schedulers$1 extends kotlin.jvm.internal.r implements B6.r {
    final androidx.work.impl.Scheduler[] $schedulers;

    public WorkManagerImplExtKt$schedulers$1(androidx.work.impl.Scheduler[] array) {
        super(6);
        this.$schedulers = array;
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

    public final java.util.List invoke(android.content.Context context, androidx.work.Configuration configuration, androidx.work.impl.utils.taskexecutor.TaskExecutor taskExecutor, androidx.work.impl.WorkDatabase workDatabase, androidx.work.impl.constraints.trackers.Trackers trackers, androidx.work.impl.Processor processor) {
        kotlin.jvm.internal.p.f((Object) context, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.f((Object) configuration, "<anonymous parameter 1>");
        kotlin.jvm.internal.p.f((Object) taskExecutor, "<anonymous parameter 2>");
        kotlin.jvm.internal.p.f((Object) workDatabase, "<anonymous parameter 3>");
        kotlin.jvm.internal.p.f((Object) trackers, "<anonymous parameter 4>");
        kotlin.jvm.internal.p.f((Object) processor, "<anonymous parameter 5>");
        androidx.work.impl.Scheduler[] array = this.$schedulers;
        return n6.i.u0((Object[]) array);
    }
}
