package androidx.appcompat.widget;

/** ResourceManagerInternal.java */
class ResourceManagerInternal$ColorFilterLruCache extends androidx.collection.LruCache {
    public ResourceManagerInternal$ColorFilterLruCache(int value) {
        super(value);
    }

    private static int generateCacheKey(int value, android.graphics.PorterDuff.Mode mode) {
        int value2 = (value + 31);
        int value3 = (value2 * 31);
        int value4 = mode.hashCode();
        return (value3 + value4);
    }

    public android.graphics.PorterDuffColorFilter get(int value, android.graphics.PorterDuff.Mode mode) {
        int value2 = androidx.appcompat.widget.ResourceManagerInternal$ColorFilterLruCache.generateCacheKey(value, mode);
        Integer integer = Integer.valueOf(value2);
        Object object = this.get((Object) integer);
        return (android.graphics.PorterDuffColorFilter) object;
    }

    public android.graphics.PorterDuffColorFilter put(int value, android.graphics.PorterDuff.Mode mode, android.graphics.PorterDuffColorFilter porterDuffColorFilter) {
        int value2 = androidx.appcompat.widget.ResourceManagerInternal$ColorFilterLruCache.generateCacheKey(value, mode);
        Integer integer = Integer.valueOf(value2);
        Object object = this.put((Object) integer, (Object) porterDuffColorFilter);
        return (android.graphics.PorterDuffColorFilter) object;
    }
}
