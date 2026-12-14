package androidx.work.impl;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final androidx.work.impl.Processor e;
    public final androidx.work.impl.model.WorkGenerationalId i;
    public final boolean j;

    public a(androidx.work.impl.Processor processor, androidx.work.impl.model.WorkGenerationalId workGenerationalId, boolean flag) {
        this.e = processor;
        this.i = workGenerationalId;
        this.j = flag;
    }

    public final void run() {
        androidx.work.impl.Processor processor = this.e;
        androidx.work.impl.model.WorkGenerationalId workGenerationalId = this.i;
        boolean flag = this.j;
        androidx.work.impl.Processor.b(processor, workGenerationalId, flag);
    }
}
