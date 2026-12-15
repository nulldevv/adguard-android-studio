package androidx.collection;

import B6.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/** LruCache.kt */
@kotlin.Metadata(
    d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0014\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0014\u00a2\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\f\u001a\u0004\u0018\u00018\u0001H\u0014\u00a2\u0006\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"},
    d2 = {"androidx/collection/LruCacheKt$lruCache$4", "Landroidx/collection/LruCache;", "key", "value", "", "sizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "create", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "evicted", "oldValue", "newValue", "Lm6/E;", "entryRemoved", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "collection-ktx"},
    k = 1,
    mv = {1, 4, 0}
)
public final class LruCacheKt$lruCache$4 extends LruCache {
    final Function1 $create;
    final int $maxSize;
    final p $onEntryRemoved;
    final Function2 $sizeOf;

    public LruCacheKt$lruCache$4(Function2 function2, Function1 action, p value, int number, int number2) {
        super(number2);
        this.$sizeOf = function2;
        this.$create = action;
        this.$onEntryRemoved = value;
        this.$maxSize = number;
    }

    public Object create(Object key) {
        kotlin.jvm.internal.p.g(key, "key");
        return this.$create.invoke(key);
    }

    public void entryRemoved(boolean evicted, Object key, Object oldValue, Object newValue) {
        kotlin.jvm.internal.p.g(key, "key");
        kotlin.jvm.internal.p.g(oldValue, "oldValue");
        this.$onEntryRemoved.invoke(evicted, key, oldValue, newValue);
    }

    public int sizeOf(Object key, Object value) {
        kotlin.jvm.internal.p.g(key, "key");
        kotlin.jvm.internal.p.g(value, "value");
        return ((Number)this.$sizeOf.invoke(key, value)).intValue();
    }
}
