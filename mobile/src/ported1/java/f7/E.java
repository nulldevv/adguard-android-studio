package f7;

/** Sets.kt */
public final class E implements java.util.Set, java.io.Serializable, u7.a {
    public static final f7.E e;

    static {
        f7.E item = new f7.E();
        e = item;
    }

    public E() {}

    public boolean a(Void element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        return false;
    }

    public boolean add(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public boolean addAll(java.util.Collection collection) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public int b() {
        return 0;
    }

    public void clear() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public final boolean contains(Object object) {
        boolean flag = object instanceof Void;
        if (flag) {
            Void item = (Void) object;
            return this.a(item);
        }
        return false;
    }

    public boolean containsAll(java.util.Collection elements) {
        kotlin.jvm.internal.p.g((Object) elements, "elements");
        return elements.isEmpty();
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof java.util.Set;
        if (!flag) {
            return false;
        }
        java.util.Set set = (java.util.Set) object;
        boolean flag2 = set.isEmpty();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0;
    }

    public boolean isEmpty() {
        return true;
    }

    public java.util.Iterator iterator() {
        f7.B item = f7.B.e;
        return item;
    }

    public boolean remove(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public boolean removeAll(java.util.Collection collection) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public boolean retainAll(java.util.Collection collection) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public final int size() {
        return this.b();
    }

    public Object[] toArray() {
        return kotlin.jvm.internal.g.a((java.util.Collection) this);
    }

    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.p.g((Object) array, "array");
        return kotlin.jvm.internal.g.b((java.util.Collection) this, array);
    }

    public String toString() {
        return "[]";
    }
}
