package androidx.work.impl.utils;

/** R8$$SyntheticClass */
public final class e implements java.util.concurrent.Callable {
    public final androidx.work.impl.utils.IdGenerator e;

    public e(androidx.work.impl.utils.IdGenerator idGenerator) {
        this.e = idGenerator;
    }

    public final Object call() {
        androidx.work.impl.utils.IdGenerator idGenerator = this.e;
        Integer integer = androidx.work.impl.utils.IdGenerator.b(idGenerator);
        return integer;
    }
}
