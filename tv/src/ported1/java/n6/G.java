package n6;

/** Iterables.kt */
public final class G implements Iterable, C6.a {
    public final B6.a e;

    public G(B6.a iteratorFactory) {
        kotlin.jvm.internal.p.f((Object) iteratorFactory, "iteratorFactory");
        this.e = iteratorFactory;
    }

    public java.util.Iterator iterator() {
        B6.a item = this.e;
        Object object = item.invoke();
        java.util.Iterator iterator = (java.util.Iterator) object;
        n6.H item2 = new n6.H(iterator);
        return item2;
    }
}
