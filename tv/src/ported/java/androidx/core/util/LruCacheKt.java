package androidx.core.util;

/** LruCache.kt */
public final class LruCacheKt {
    private LruCacheKt() {}

    public static final android.util.LruCache lruCache(int value, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 function1, B6.p item) {
        androidx.core.util.LruCacheKt$lruCache$4 item2 = new androidx.core.util.LruCacheKt$lruCache$4(value, function2, function1, item);
        return item2;
    }

    public static android.util.LruCache lruCache$default(int value, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 function1, B6.p item, int value2, Object object) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                int value5 = (value2 & 8);
                if (value5 == 0) {
                    androidx.core.util.LruCacheKt$lruCache$4 item2 = new androidx.core.util.LruCacheKt$lruCache$4(value, function2, function1, item);
                    return item2;
                }
                androidx.core.util.LruCacheKt$lruCache$3 item3 = androidx.core.util.LruCacheKt$lruCache$3.INSTANCE;
                androidx.core.util.LruCacheKt$lruCache$4 item4 = new androidx.core.util.LruCacheKt$lruCache$4(value, function2, function1, (B6.p) item3);
                return item4;
            }
            androidx.core.util.LruCacheKt$lruCache$2 item5 = androidx.core.util.LruCacheKt$lruCache$2.INSTANCE;
            int value6 = (value2 & 8);
            if (value6 == 0) {
                androidx.core.util.LruCacheKt$lruCache$4 item6 = new androidx.core.util.LruCacheKt$lruCache$4(value, function2, (kotlin.jvm.functions.Function1) item5, item);
                return item6;
            }
            androidx.core.util.LruCacheKt$lruCache$3 item7 = androidx.core.util.LruCacheKt$lruCache$3.INSTANCE;
            androidx.core.util.LruCacheKt$lruCache$4 item8 = new androidx.core.util.LruCacheKt$lruCache$4(value, function2, (kotlin.jvm.functions.Function1) item5, (B6.p) item7);
            return item8;
        }
        androidx.core.util.LruCacheKt$lruCache$1 item9 = androidx.core.util.LruCacheKt$lruCache$1.INSTANCE;
        int value7 = (value2 & 4);
        if (value7 == 0) {
            int value8 = (value2 & 8);
            if (value8 == 0) {
                androidx.core.util.LruCacheKt$lruCache$4 item10 = new androidx.core.util.LruCacheKt$lruCache$4(value, (kotlin.jvm.functions.Function2) item9, function1, item);
                return item10;
            }
            androidx.core.util.LruCacheKt$lruCache$3 item11 = androidx.core.util.LruCacheKt$lruCache$3.INSTANCE;
            androidx.core.util.LruCacheKt$lruCache$4 item12 = new androidx.core.util.LruCacheKt$lruCache$4(value, (kotlin.jvm.functions.Function2) item9, function1, (B6.p) item11);
            return item12;
        }
        androidx.core.util.LruCacheKt$lruCache$2 item13 = androidx.core.util.LruCacheKt$lruCache$2.INSTANCE;
        int value9 = (value2 & 8);
        if (value9 == 0) {
            androidx.core.util.LruCacheKt$lruCache$4 item14 = new androidx.core.util.LruCacheKt$lruCache$4(value, (kotlin.jvm.functions.Function2) item9, (kotlin.jvm.functions.Function1) item13, item);
            return item14;
        }
        androidx.core.util.LruCacheKt$lruCache$3 item15 = androidx.core.util.LruCacheKt$lruCache$3.INSTANCE;
        androidx.core.util.LruCacheKt$lruCache$4 item16 = new androidx.core.util.LruCacheKt$lruCache$4(value, (kotlin.jvm.functions.Function2) item9, (kotlin.jvm.functions.Function1) item13, (B6.p) item15);
        return item16;
    }
}
