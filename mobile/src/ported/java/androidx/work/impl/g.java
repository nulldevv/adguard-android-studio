package androidx.work.impl;

/** R8$$SyntheticClass */
public final class g implements Runnable {
    public final androidx.work.impl.WorkDatabase e;
    public final androidx.work.impl.model.WorkSpec i;
    public final androidx.work.impl.model.WorkSpec j;
    public final java.util.List k;
    public final String l;
    public final java.util.Set m;
    public final boolean n;

    public g(androidx.work.impl.WorkDatabase workDatabase, androidx.work.impl.model.WorkSpec workSpec, androidx.work.impl.model.WorkSpec workSpec2, java.util.List list, String text, java.util.Set set, boolean flag) {
        this.e = workDatabase;
        this.i = workSpec;
        this.j = workSpec2;
        this.k = list;
        this.l = text;
        this.m = set;
        this.n = flag;
    }

    public final void run() {
        androidx.work.impl.WorkDatabase workDatabase = this.e;
        androidx.work.impl.model.WorkSpec workSpec = this.i;
        androidx.work.impl.model.WorkSpec workSpec2 = this.j;
        java.util.List list = this.k;
        String text = this.l;
        java.util.Set set = this.m;
        boolean flag = this.n;
        androidx.work.impl.WorkerUpdater.c(workDatabase, workSpec, workSpec2, list, text, set, flag);
    }
}
