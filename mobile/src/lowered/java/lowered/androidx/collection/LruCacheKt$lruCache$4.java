package lowered.androidx.collection;

/** androidx.collection.LruCacheKt$lruCache$4 */
public final class LruCacheKt$lruCache$4 {
    /** Lkotlin/jvm/functions/Function1; */
    public Object $create;
    public int $maxSize;
    /** Lt7/p; */
    public Object $onEntryRemoved;
    /** Lkotlin/jvm/functions/Function2; */
    public Object $sizeOf;

    /** <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lt7/p;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.collection.LruCacheKt$lruCache$4) self).$sizeOf = arg1;
        ((api.androidx.collection.LruCacheKt$lruCache$4) self).$create = arg2;
        ((api.androidx.collection.LruCacheKt$lruCache$4) self).$onEntryRemoved = arg3;
        ((api.androidx.collection.LruCacheKt$lruCache$4) self).$maxSize = arg4;
        ((api.androidx.collection.LruCache) self).$init(arg5);
        return;
    }

    /** create(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object create(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.h(arg1, o0);
        o0 = ((api.androidx.collection.LruCacheKt$lruCache$4) self).$create;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return arg1;
    }

    /** entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void entryRemoved(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.h(arg2, o0);
        o0 = "oldValue";
        api.kotlin.jvm.internal.p.h(arg3, o0);
        o0 = ((api.androidx.collection.LruCacheKt$lruCache$4) self).$onEntryRemoved;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t7.p) o0).invoke(oA1, arg2, arg3, arg4);
        return;
    }

    /** sizeOf(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int sizeOf(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.p.h(arg1, o0);
        o0 = "value";
        api.kotlin.jvm.internal.p.h(arg2, o0);
        o0 = ((api.androidx.collection.LruCacheKt$lruCache$4) self).$sizeOf;
        arg1 = ((api.kotlin.jvm.functions.Function2) o0).invoke(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        return iA1;
    }
}
