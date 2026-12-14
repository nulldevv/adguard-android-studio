package kotlin.jvm.internal;

/** ArrayIterator.kt */
public final class c {
    private c() {}

    public static final java.util.Iterator a(Object[] array) {
        kotlin.jvm.internal.p.g((Object) array, "array");
        kotlin.jvm.internal.b item = new kotlin.jvm.internal.b(array);
        return item;
    }
}
