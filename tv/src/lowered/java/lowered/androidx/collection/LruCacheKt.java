package lowered.androidx.collection;

/** LruCache.kt (androidx.collection.LruCacheKt) */
public final class LruCacheKt {

    /** lruCache(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;LB6/p;)Landroidx/collection/LruCache; */
    public static Object lruCache(int maxSize, Object sizeOf, Object create, Object onEntryRemoved) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i5 = 0, i6 = 0;
        o0 = "sizeOf";
        api.kotlin.jvm.internal.Intrinsics.g(sizeOf, o0);
        o0 = "create";
        api.kotlin.jvm.internal.Intrinsics.g(create, o0);
        o0 = "onEntryRemoved";
        api.kotlin.jvm.internal.Intrinsics.g(onEntryRemoved, o0);
        o0 = api.androidx.collection.LruCacheKt$lruCache$4.$allocate();
        o1 = o0;
        o2 = sizeOf;
        o3 = create;
        o4 = onEntryRemoved;
        i5 = maxSize;
        i6 = maxSize;
        ((api.androidx.collection.LruCacheKt$lruCache$4) o1).$init(o2, o3, o4, i5, i6);
        return o0;
    }

    /** lruCache$default(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;LB6/p;ILjava/lang/Object;)Landroidx/collection/LruCache; */
    public static Object lruCache$default(int arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0, i5 = 0, iA1 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.collection.LruCacheKt$lruCache$1.INSTANCE;
                case 2:
                    o1 = arg2;
                    iA1 = arg5 & 4;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.androidx.collection.LruCacheKt$lruCache$2.INSTANCE;
                case 4:
                    o2 = arg3;
                    iA1 = arg5 & 8;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.androidx.collection.LruCacheKt$lruCache$3.INSTANCE;
                case 6:
                    o3 = arg4;
                    arg2 = "sizeOf";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, arg2);
                    arg2 = "create";
                    api.kotlin.jvm.internal.Intrinsics.g(o2, arg2);
                    arg2 = "onEntryRemoved";
                    api.kotlin.jvm.internal.Intrinsics.g(o3, arg2);
                    arg2 = api.androidx.collection.LruCacheKt$lruCache$4.$allocate();
                    o0 = arg2;
                    i4 = arg1;
                    i5 = arg1;
                    ((api.androidx.collection.LruCacheKt$lruCache$4) o0).$init(o1, o2, o3, i4, i5);
                    return arg2;
            }
        }
    }
}
