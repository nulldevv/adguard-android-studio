package o6;

/** MapBuilder.kt */
public final class g extends n6.d implements java.util.Collection, C6.b {
    public final o6.d e;

    public g(o6.d backing) {
        super();
        kotlin.jvm.internal.p.f((Object) backing, "backing");
        this.e = backing;
    }

    public int a() {
        o6.d item = this.e;
        return item.size();
    }

    public boolean add(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public boolean addAll(java.util.Collection elements) {
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void clear() {
        o6.d item = this.e;
        item.clear();
    }

    public boolean contains(Object object) {
        o6.d item = this.e;
        return item.containsValue(object);
    }

    public boolean isEmpty() {
        o6.d item = this.e;
        return item.isEmpty();
    }

    public java.util.Iterator iterator() {
        o6.d item = this.e;
        o6.d$f item2 = item.R();
        return item2;
    }

    public boolean remove(Object object) {
        o6.d item = this.e;
        return item.P(object);
    }

    public boolean removeAll(java.util.Collection elements) {
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        o6.d item = this.e;
        item.m();
        return super.removeAll(elements);
    }

    public boolean retainAll(java.util.Collection elements) {
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        o6.d item = this.e;
        item.m();
        return super.retainAll(elements);
    }
}
