package androidx.collection;

import java.util.Map;

/** ArraySet.java */
class ArraySet$1 extends MapCollections {
    final ArraySet this$0;

    public ArraySet$1(ArraySet this$0) {
        this.this$0 = this$0;
    }

    public void colClear() {
        this.this$0.clear();
    }

    public Object colGetEntry(int number, int number2) {
        return this.this$0.mArray[number];
    }

    public Map colGetMap() {
        throw new UnsupportedOperationException("not a map");
    }

    public int colGetSize() {
        return this.this$0.mSize;
    }

    public int colIndexOfKey(Object value) {
        return this.this$0.indexOf(value);
    }

    public int colIndexOfValue(Object value) {
        return this.this$0.indexOf(value);
    }

    public void colPut(Object value, Object value2) {
        this.this$0.add(value);
    }

    public void colRemoveAt(int number) {
        this.this$0.removeAt(number);
    }

    public Object colSetValue(int number, Object value) {
        throw new UnsupportedOperationException("not a map");
    }
}
