package androidx.collection;

import androidx.collection.MapCollections$ArrayIterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/** MapCollections.java */
final class MapCollections$KeySet implements Set {
    final MapCollections this$0;

    public MapCollections$KeySet(MapCollections this$0) {
        this.this$0 = this$0;
    }

    public boolean add(Object value) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public void clear() {
        this.this$0.colClear();
    }

    public boolean contains(Object value) {
        boolean flag = this.this$0.colIndexOfKey(value) >= 0;

        return flag;
    }

    public boolean containsAll(Collection collection) {
        return MapCollections.containsAllHelper(this.this$0.colGetMap(), collection);
    }

    public boolean equals(Object value) {
        return MapCollections.equalsSetHelper(this, value);
    }

    public int hashCode() {
        int number = this.this$0.colGetSize() - 1;

        int number2;
        for (number2 = 0; number >= 0; number--) {
            Object value = this.this$0.colGetEntry(number, 0);
            int number3;
            if (value == null) {
                number3 = 0;
            } else {
                number3 = value.hashCode();
            }

            number2 += number3;
        }

        return number2;
    }

    public boolean isEmpty() {
        boolean flag = this.this$0.colGetSize() == 0;

        return flag;
    }

    public Iterator iterator() {
        return new MapCollections$ArrayIterator(this.this$0, 0);
    }

    public boolean remove(Object value) {
        int number = this.this$0.colIndexOfKey(value);
        if (number >= 0) {
            this.this$0.colRemoveAt(number);
            return true;
        } else {
            return false;
        }
    }

    public boolean removeAll(Collection collection) {
        return MapCollections.removeAllHelper(this.this$0.colGetMap(), collection);
    }

    public boolean retainAll(Collection collection) {
        return MapCollections.retainAllHelper(this.this$0.colGetMap(), collection);
    }

    public int size() {
        return this.this$0.colGetSize();
    }

    public Object[] toArray() {
        return this.this$0.toArrayHelper(0);
    }

    public Object[] toArray(Object[] items) {
        return this.this$0.toArrayHelper(items, 0);
    }
}
