package f7;

/** Iterables.kt */
public final class G implements Iterable, u7.a {
    public final t7.a e;

    public G(t7.a iteratorFactory) {
        kotlin.jvm.internal.p.g((Object) iteratorFactory, "iteratorFactory");
        this.e = iteratorFactory;
    }

    public java.util.Iterator iterator() {
        t7.a item = this.e;
        Object object = item.invoke();
        java.util.Iterator iterator = (java.util.Iterator) object;
        f7.H item2 = new f7.H(iterator);
        return item2;
    }
}
