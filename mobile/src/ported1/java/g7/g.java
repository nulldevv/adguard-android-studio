package g7;

/** MapBuilder.kt */
public final class g extends f7.d implements java.util.Collection, u7.b {
    public final g7.d e;

    public g(g7.d backing) {
        super();
        kotlin.jvm.internal.p.g((Object) backing, "backing");
        this.e = backing;
    }

    public int a() {
        g7.d item = this.e;
        return item.size();
    }

    public boolean add(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public boolean addAll(java.util.Collection elements) {
        kotlin.jvm.internal.p.g((Object) elements, "elements");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void clear() {
        g7.d item = this.e;
        item.clear();
    }

    public boolean contains(Object object) {
        g7.d item = this.e;
        return item.containsValue(object);
    }

    public boolean isEmpty() {
        g7.d item = this.e;
        return item.isEmpty();
    }

    public java.util.Iterator iterator() {
        g7.d item = this.e;
        g7.d$f item2 = item.R();
        return item2;
    }

    public boolean remove(Object object) {
        g7.d item = this.e;
        return item.P(object);
    }

    public boolean removeAll(java.util.Collection elements) {
        kotlin.jvm.internal.p.g((Object) elements, "elements");
        g7.d item = this.e;
        item.m();
        return super.removeAll(elements);
    }

    public boolean retainAll(java.util.Collection elements) {
        kotlin.jvm.internal.p.g((Object) elements, "elements");
        g7.d item = this.e;
        item.m();
        return super.retainAll(elements);
    }
}
