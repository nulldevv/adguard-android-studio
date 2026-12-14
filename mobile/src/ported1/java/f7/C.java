package f7;

/** Collections.kt */
public final class C implements java.util.List, java.io.Serializable, java.util.RandomAccess, u7.a {
    public static final f7.C e;

    static {
        f7.C item = new f7.C();
        e = item;
    }

    public C() {}

    public boolean a(Void element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        return false;
    }

    public void add(int value, Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public boolean add(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public boolean addAll(int value, java.util.Collection collection) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public boolean addAll(java.util.Collection collection) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public Void b(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Empty list doesn\'t contain element at index ");
        stringBuilder.append(value);
        stringBuilder.append((char) 46);
        String text = stringBuilder.toString();
        IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(text);
        throw indexOutOfBoundsException;
    }

    public int c() {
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

    public int d(Void element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        return -1;
    }

    public int e(Void element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        return -1;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof java.util.List;
        if (!flag) {
            return false;
        }
        java.util.List list = (java.util.List) object;
        boolean flag2 = list.isEmpty();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public Object get(int value) {
        Void item = this.b(value);
        return item;
    }

    public int hashCode() {
        return 1;
    }

    public final int indexOf(Object object) {
        boolean flag = object instanceof Void;
        if (flag) {
            Void item = (Void) object;
            return this.d(item);
        }
        return -1;
    }

    public boolean isEmpty() {
        return true;
    }

    public java.util.Iterator iterator() {
        f7.B item = f7.B.e;
        return item;
    }

    public final int lastIndexOf(Object object) {
        boolean flag = object instanceof Void;
        if (flag) {
            Void item = (Void) object;
            return this.e(item);
        }
        return -1;
    }

    public java.util.ListIterator listIterator() {
        f7.B item = f7.B.e;
        return item;
    }

    public java.util.ListIterator listIterator(int value) {
        if (value != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Index: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(text);
            throw indexOutOfBoundsException;
        }
        f7.B item = f7.B.e;
        return item;
    }

    public Object remove(int value) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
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

    public Object set(int value, Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public final int size() {
        return this.c();
    }

    public java.util.List subList(int value, int value2) {
        if (value != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("fromIndex: ");
            stringBuilder.append(value);
            stringBuilder.append(", toIndex: ");
            stringBuilder.append(value2);
            String text = stringBuilder.toString();
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(text);
            throw indexOutOfBoundsException;
        }
        if (value2 != 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("fromIndex: ");
            stringBuilder2.append(value);
            stringBuilder2.append(", toIndex: ");
            stringBuilder2.append(value2);
            String text2 = stringBuilder2.toString();
            IndexOutOfBoundsException indexOutOfBoundsException2 = new IndexOutOfBoundsException(text2);
            throw indexOutOfBoundsException2;
        }
        return this;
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
