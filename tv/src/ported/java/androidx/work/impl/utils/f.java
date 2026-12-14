package androidx.work.impl.utils;

/** R8$$SyntheticClass */
public final class f implements java.util.concurrent.Callable {
    public final androidx.work.impl.utils.IdGenerator e;
    public final int i;
    public final int j;

    public f(androidx.work.impl.utils.IdGenerator idGenerator, int value, int value2) {
        this.e = idGenerator;
        this.i = value;
        this.j = value2;
    }

    public final Object call() {
        androidx.work.impl.utils.IdGenerator idGenerator = this.e;
        int value = this.i;
        int value2 = this.j;
        Integer integer = androidx.work.impl.utils.IdGenerator.a(idGenerator, value, value2);
        return integer;
    }
}
