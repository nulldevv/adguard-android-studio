package androidx.arch.core.internal;

/** SafeIterableMap.java */
class SafeIterableMap$Entry implements java.util.Map.Entry {
    final Object mKey;
    androidx.arch.core.internal.SafeIterableMap$Entry mNext;
    androidx.arch.core.internal.SafeIterableMap$Entry mPrevious;
    final Object mValue;

    public SafeIterableMap$Entry(Object object, Object object2) {
        this.mKey = object;
        this.mValue = object2;
    }

    public boolean equals(Object object) {
        if (object != this) {
            boolean flag = object instanceof androidx.arch.core.internal.SafeIterableMap$Entry;
            if (flag) {
                androidx.arch.core.internal.SafeIterableMap$Entry entry = (androidx.arch.core.internal.SafeIterableMap$Entry) object;
                Object object2 = this.mKey;
                Object object3 = entry.mKey;
                boolean flag2 = object2.equals(object3);
                if (!flag2) {
                    return false;
                }
                Object object4 = this.mValue;
                Object object5 = entry.mValue;
                boolean flag3 = object4.equals(object5);
                if (!flag3) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public Object getKey() {
        return this.mKey;
    }

    public Object getValue() {
        return this.mValue;
    }

    public int hashCode() {
        Object object = this.mKey;
        int value = object.hashCode();
        Object object2 = this.mValue;
        int value2 = object2.hashCode();
        return (value ^ value2);
    }

    public Object setValue(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("An entry modification is not supported");
        throw unsupportedOperationException;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Object object = this.mKey;
        stringBuilder.append(object);
        stringBuilder.append("=");
        Object object2 = this.mValue;
        stringBuilder.append(object2);
        return stringBuilder.toString();
    }
}
