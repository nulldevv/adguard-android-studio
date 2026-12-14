package androidx.collection;

/** MapCollections.java */
final class MapCollections$ArrayIterator implements java.util.Iterator {
    boolean mCanRemove;
    int mIndex;
    final int mOffset;
    int mSize;
    final androidx.collection.MapCollections this$0;

    public MapCollections$ArrayIterator(androidx.collection.MapCollections mapCollections, int value) {
        this.this$0 = mapCollections;
        this.mCanRemove = false;
        this.mOffset = value;
        int value2 = mapCollections.colGetSize();
        this.mSize = value2;
    }

    public boolean hasNext() {
        int value = this.mIndex;
        int value2 = this.mSize;
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public Object next() {
        boolean flag = this.hasNext();
        if (!flag) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        androidx.collection.MapCollections mapCollections = this.this$0;
        int value = this.mIndex;
        int value2 = this.mOffset;
        Object object = mapCollections.colGetEntry(value, value2);
        int value3 = this.mIndex;
        int value4 = (value3 + 1);
        this.mIndex = value4;
        this.mCanRemove = true;
        return object;
    }

    public void remove() {
        boolean flag = this.mCanRemove;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException();
            throw illegalStateException;
        }
        int value = this.mIndex;
        int value2 = (value + -1);
        this.mIndex = value2;
        int value3 = this.mSize;
        int value4 = (value3 + -1);
        this.mSize = value4;
        this.mCanRemove = false;
        androidx.collection.MapCollections mapCollections = this.this$0;
        mapCollections.colRemoveAt(value2);
    }
}
