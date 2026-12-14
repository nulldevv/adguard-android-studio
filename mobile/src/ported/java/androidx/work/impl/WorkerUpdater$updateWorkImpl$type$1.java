package androidx.work.impl;

/** WorkerUpdater.kt */
final class WorkerUpdater$updateWorkImpl$type$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.work.impl.WorkerUpdater$updateWorkImpl$type$1 INSTANCE;

    static {
        androidx.work.impl.WorkerUpdater$updateWorkImpl$type$1 item = new androidx.work.impl.WorkerUpdater$updateWorkImpl$type$1();
        INSTANCE = item;
    }

    public WorkerUpdater$updateWorkImpl$type$1() {
        super(1);
    }

    public Object invoke(Object object) {
        androidx.work.impl.model.WorkSpec workSpec = (androidx.work.impl.model.WorkSpec) object;
        String text = this.invoke(workSpec);
        return text;
    }

    public final String invoke(androidx.work.impl.model.WorkSpec spec) {
        kotlin.jvm.internal.p.g((Object) spec, "spec");
        boolean flag = spec.isPeriodic();
        if (!flag) {
            return "OneTime";
        }
        return "Periodic";
    }
}
