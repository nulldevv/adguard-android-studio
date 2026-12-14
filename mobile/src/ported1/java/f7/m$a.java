package f7;

/** Iterables.kt */
public final class m$a implements Iterable, u7.a {
    public final Object[] e;

    public m$a(Object[] array) {
        this.e = array;
    }

    public java.util.Iterator iterator() {
        Object[] array = this.e;
        return kotlin.jvm.internal.c.a(array);
    }
}
