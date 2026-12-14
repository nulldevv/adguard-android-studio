package androidx.work.impl;

/** R8$$SyntheticClass */
public final class d implements androidx.work.impl.ExecutionListener {
    public final java.util.concurrent.Executor e;
    public final java.util.List i;
    public final androidx.work.Configuration j;
    public final androidx.work.impl.WorkDatabase k;

    public d(java.util.concurrent.Executor executor, java.util.List list, androidx.work.Configuration configuration, androidx.work.impl.WorkDatabase workDatabase) {
        this.e = executor;
        this.i = list;
        this.j = configuration;
        this.k = workDatabase;
    }

    public final void onExecuted(androidx.work.impl.model.WorkGenerationalId workGenerationalId, boolean flag) {
        java.util.concurrent.Executor executor = this.e;
        java.util.List list = this.i;
        androidx.work.Configuration configuration = this.j;
        androidx.work.impl.WorkDatabase workDatabase = this.k;
        androidx.work.impl.Schedulers.a(executor, list, configuration, workDatabase, workGenerationalId, flag);
    }
}
