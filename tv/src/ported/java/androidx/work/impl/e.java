package androidx.work.impl;

/** R8$$SyntheticClass */
public final class e implements Runnable {
    public final java.util.List e;
    public final androidx.work.impl.model.WorkGenerationalId i;
    public final androidx.work.Configuration j;
    public final androidx.work.impl.WorkDatabase k;

    public e(java.util.List list, androidx.work.impl.model.WorkGenerationalId workGenerationalId, androidx.work.Configuration configuration, androidx.work.impl.WorkDatabase workDatabase) {
        this.e = list;
        this.i = workGenerationalId;
        this.j = configuration;
        this.k = workDatabase;
    }

    public final void run() {
        java.util.List list = this.e;
        androidx.work.impl.model.WorkGenerationalId workGenerationalId = this.i;
        androidx.work.Configuration configuration = this.j;
        androidx.work.impl.WorkDatabase workDatabase = this.k;
        androidx.work.impl.Schedulers.b(list, workGenerationalId, configuration, workDatabase);
    }
}
