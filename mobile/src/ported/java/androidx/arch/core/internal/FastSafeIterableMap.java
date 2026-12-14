package androidx.arch.core.internal;

/** FastSafeIterableMap.java */
public class FastSafeIterableMap extends androidx.arch.core.internal.SafeIterableMap {
    private final java.util.HashMap mHashMap;

    public FastSafeIterableMap() {
        super();
        java.util.HashMap hashMap = new java.util.HashMap();
        this.mHashMap = hashMap;
    }

    public java.util.Map.Entry ceil(Object object) {
        boolean flag = this.contains(object);
        if (!flag) {
            return null;
        }
        java.util.HashMap hashMap = this.mHashMap;
        Object object2 = hashMap.get(object);
        androidx.arch.core.internal.SafeIterableMap$Entry entry = (androidx.arch.core.internal.SafeIterableMap$Entry) object2;
        androidx.arch.core.internal.SafeIterableMap$Entry entry2 = entry.mPrevious;
        return entry2;
    }

    public boolean contains(Object object) {
        java.util.HashMap hashMap = this.mHashMap;
        return hashMap.containsKey(object);
    }

    public androidx.arch.core.internal.SafeIterableMap$Entry get(Object object) {
        java.util.HashMap hashMap = this.mHashMap;
        Object object2 = hashMap.get(object);
        return (androidx.arch.core.internal.SafeIterableMap$Entry) object2;
    }

    public Object putIfAbsent(Object object, Object object2) {
        androidx.arch.core.internal.SafeIterableMap$Entry entry = this.get(object);
        if (entry == null) {
            java.util.HashMap hashMap = this.mHashMap;
            androidx.arch.core.internal.SafeIterableMap$Entry entry2 = this.put(object, object2);
            hashMap.put(object, (Object) entry2);
            return null;
        }
        return entry.mValue;
    }

    public Object remove(Object object) {
        Object object2 = super.remove(object);
        java.util.HashMap hashMap = this.mHashMap;
        hashMap.remove(object);
        return object2;
    }
}
