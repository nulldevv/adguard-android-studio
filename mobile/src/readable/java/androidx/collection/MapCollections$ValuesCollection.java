package androidx.collection;

import androidx.collection.MapCollections$ArrayIterator;
import java.util.Collection;
import java.util.Iterator;

/** MapCollections.java */
final class MapCollections$ValuesCollection implements Collection {
    final MapCollections this$0;

    public MapCollections$ValuesCollection(MapCollections this$0) {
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
        boolean flag = this.this$0.colIndexOfValue(value) >= 0;

        return flag;
    }

    public boolean containsAll(Collection collection) {
        Iterator iterator = collection.iterator();

        while (iterator.hasNext()) {
            if (!this.contains(iterator.next())) {
                return false;
            }
        }

        return true;
    }

    public boolean isEmpty() {
        boolean flag = this.this$0.colGetSize() == 0;

        return flag;
    }

    public Iterator iterator() {
        return new MapCollections$ArrayIterator(this.this$0, 1);
    }

    public boolean remove(Object value) {
        int number = this.this$0.colIndexOfValue(value);
        if (number >= 0) {
            this.this$0.colRemoveAt(number);
            return true;
        } else {
            return false;
        }
    }

    public boolean removeAll(Collection collection) {
        int number = this.this$0.colGetSize();
        int number2 = 0;
        boolean flag = false;

        while (number2 < number) {
            int number3 = number;
            int number4 = number2;
            if (collection.contains(this.this$0.colGetEntry(number2, 1))) {
                this.this$0.colRemoveAt(number2);
                number4 = number2 - 1;
                number3 = number - 1;
                flag = true;
            }

            number2 = number4 + 1;
            number = number3;
        }

        return flag;
    }

    public boolean retainAll(Collection collection) {
        int number = this.this$0.colGetSize();
        int number2 = 0;
        boolean flag = false;

        while (number2 < number) {
            int number3 = number;
            int number4 = number2;
            if (!collection.contains(this.this$0.colGetEntry(number2, 1))) {
                this.this$0.colRemoveAt(number2);
                number4 = number2 - 1;
                number3 = number - 1;
                flag = true;
            }

            number2 = number4 + 1;
            number = number3;
        }

        return flag;
    }

    public int size() {
        return this.this$0.colGetSize();
    }

    public Object[] toArray() {
        return this.this$0.toArrayHelper(1);
    }

    public Object[] toArray(Object[] items) {
        return this.this$0.toArrayHelper(items, 1);
    }
}
