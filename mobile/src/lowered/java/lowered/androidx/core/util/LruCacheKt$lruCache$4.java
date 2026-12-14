package lowered.androidx.core.util;

/** androidx.core.util.LruCacheKt$lruCache$4 */
public final class LruCacheKt$lruCache$4 {
    /** Lkotlin/jvm/functions/Function1; */
    public Object $create;
    /** Lt7/p; */
    public Object $onEntryRemoved;
    /** Lkotlin/jvm/functions/Function2; */
    public Object $sizeOf;

    /** <init>(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lt7/p;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.core.util.LruCacheKt$lruCache$4) self).$sizeOf = arg2;
        ((api.androidx.core.util.LruCacheKt$lruCache$4) self).$create = arg3;
        ((api.androidx.core.util.LruCacheKt$lruCache$4) self).$onEntryRemoved = arg4;
        ((api.android.util.LruCache) self).$init(arg1);
        return;
    }

    /** create(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object create(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.util.LruCacheKt$lruCache$4) self).$create;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return arg1;
    }

    /** entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void entryRemoved(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.util.LruCacheKt$lruCache$4) self).$onEntryRemoved;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t7.p) o0).invoke(oA1, arg2, arg3, arg4);
        return;
    }

    /** sizeOf(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int sizeOf(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.util.LruCacheKt$lruCache$4) self).$sizeOf;
        arg1 = ((api.kotlin.jvm.functions.Function2) o0).invoke(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        return iA1;
    }
}
