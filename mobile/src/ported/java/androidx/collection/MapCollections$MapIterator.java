package androidx.collection;

/** MapCollections.java */
final class MapCollections$MapIterator implements java.util.Iterator, java.util.Map.Entry {
    int mEnd;
    boolean mEntryValid;
    int mIndex;
    final androidx.collection.MapCollections this$0;

    public MapCollections$MapIterator(androidx.collection.MapCollections mapCollections) {
        this.this$0 = mapCollections;
        this.mEntryValid = false;
        int value = mapCollections.colGetSize();
        int value2 = (value + -1);
        this.mEnd = value2;
        this.mIndex = -1;
    }

    public boolean equals(Object object) {
        boolean flag = this.mEntryValid;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("This container does not support retaining Map.Entry objects");
            throw illegalStateException;
        }
        boolean flag2 = object instanceof java.util.Map.Entry;
        if (flag2) {
            java.util.Map.Entry entry = (java.util.Map.Entry) object;
            Object object2 = entry.getKey();
            androidx.collection.MapCollections mapCollections = this.this$0;
            int value = this.mIndex;
            Object object3 = mapCollections.colGetEntry(value, 0);
            boolean flag3 = androidx.collection.ContainerHelpers.equal(object2, object3);
            if (!flag3) {
                return false;
            }
            Object object4 = entry.getValue();
            androidx.collection.MapCollections mapCollections2 = this.this$0;
            int value2 = this.mIndex;
            Object object5 = mapCollections2.colGetEntry(value2, 1);
            boolean flag4 = androidx.collection.ContainerHelpers.equal(object4, object5);
            if (!flag4) {
                return false;
            }
            return true;
        }
        return false;
    }

    public Object getKey() {
        boolean flag = this.mEntryValid;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("This container does not support retaining Map.Entry objects");
            throw illegalStateException;
        }
        androidx.collection.MapCollections mapCollections = this.this$0;
        int value = this.mIndex;
        return mapCollections.colGetEntry(value, 0);
    }

    public Object getValue() {
        boolean flag = this.mEntryValid;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("This container does not support retaining Map.Entry objects");
            throw illegalStateException;
        }
        androidx.collection.MapCollections mapCollections = this.this$0;
        int value = this.mIndex;
        return mapCollections.colGetEntry(value, 1);
    }

    public boolean hasNext() {
        int value = this.mIndex;
        int value2 = this.mEnd;
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.mEntryValid;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("This container does not support retaining Map.Entry objects");
            throw illegalStateException;
        }
        androidx.collection.MapCollections mapCollections = this.this$0;
        int value = this.mIndex;
        Object object = mapCollections.colGetEntry(value, 0);
        androidx.collection.MapCollections mapCollections2 = this.this$0;
        int value2 = this.mIndex;
        Object object2 = mapCollections2.colGetEntry(value2, 1);
        if (object != null) {
            int value3 = object.hashCode();
            if (object2 != null) {
                int value4 = object2.hashCode();
                return (value3 ^ value4);
            }
            return (value3 ^ 0);
        }
        if (object2 != null) {
            int value5 = object2.hashCode();
            return (0 ^ value5);
        }
        return (0 ^ 0);
    }

    public Object next() {
        java.util.Map.Entry entry = this.nextTyped();
        return entry;
    }

    public java.util.Map.Entry nextTyped() {
        boolean flag = this.hasNext();
        if (!flag) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        int value = this.mIndex;
        int value2 = (value + 1);
        this.mIndex = value2;
        this.mEntryValid = true;
        return this;
    }

    public void remove() {
        boolean flag = this.mEntryValid;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException();
            throw illegalStateException;
        }
        androidx.collection.MapCollections mapCollections = this.this$0;
        int value = this.mIndex;
        mapCollections.colRemoveAt(value);
        int value2 = this.mIndex;
        int value3 = (value2 + -1);
        this.mIndex = value3;
        int value4 = this.mEnd;
        int value5 = (value4 + -1);
        this.mEnd = value5;
        this.mEntryValid = false;
    }

    public Object setValue(Object object) {
        boolean flag = this.mEntryValid;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("This container does not support retaining Map.Entry objects");
            throw illegalStateException;
        }
        androidx.collection.MapCollections mapCollections = this.this$0;
        int value = this.mIndex;
        return mapCollections.colSetValue(value, object);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Object object = this.getKey();
        stringBuilder.append(object);
        stringBuilder.append("=");
        Object object2 = this.getValue();
        stringBuilder.append(object2);
        return stringBuilder.toString();
    }
}
