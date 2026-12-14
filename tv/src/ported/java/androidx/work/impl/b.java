package androidx.work.impl;

/** R8$$SyntheticClass */
public final class b implements java.util.concurrent.Callable {
    public final androidx.work.impl.Processor e;
    public final java.util.ArrayList i;
    public final String j;

    public b(androidx.work.impl.Processor processor, java.util.ArrayList arrayList, String text) {
        this.e = processor;
        this.i = arrayList;
        this.j = text;
    }

    public final Object call() {
        androidx.work.impl.Processor processor = this.e;
        java.util.ArrayList arrayList = this.i;
        String text = this.j;
        androidx.work.impl.model.WorkSpec workSpec = androidx.work.impl.Processor.a(processor, arrayList, text);
        return workSpec;
    }
}
