package androidx.collection;

import java.util.Map;

/** ArrayMap.java */
class ArrayMap$1 extends MapCollections {
    final ArrayMap this$0;

    public ArrayMap$1(ArrayMap this$0) {
        this.this$0 = this$0;
    }

    public void colClear() {
        this.this$0.clear();
    }

    public Object colGetEntry(int number, int number2) {
        return this.this$0.mArray[(number << 1) + number2];
    }

    public Map colGetMap() {
        return this.this$0;
    }

    public int colGetSize() {
        return this.this$0.mSize;
    }

    public int colIndexOfKey(Object value) {
        return this.this$0.indexOfKey(value);
    }

    public int colIndexOfValue(Object value) {
        return this.this$0.indexOfValue(value);
    }

    public void colPut(Object value, Object value2) {
        this.this$0.put(value, value2);
    }

    public void colRemoveAt(int number) {
        this.this$0.removeAt(number);
    }

    public Object colSetValue(int number, Object value) {
        return this.this$0.setValueAt(number, value);
    }
}
