package androidx.core.os;

/** Handler.kt */
public final class HandlerKt {
    private HandlerKt() {}

    public static final Runnable postAtTime(android.os.Handler handler, long value, Object object, t7.a item) {
        androidx.core.os.HandlerKt$postAtTime$runnable$1 item2 = new androidx.core.os.HandlerKt$postAtTime$runnable$1(item);
        handler.postAtTime((Runnable) item2, object, value);
        return item2;
    }

    public static Runnable postAtTime$default(android.os.Handler handler, long value, Object object, t7.a item, int value2, Object object2) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            androidx.core.os.HandlerKt$postAtTime$runnable$1 item2 = new androidx.core.os.HandlerKt$postAtTime$runnable$1(item);
            handler.postAtTime((Runnable) item2, object, value);
            return item2;
        }
        androidx.core.os.HandlerKt$postAtTime$runnable$1 item3 = new androidx.core.os.HandlerKt$postAtTime$runnable$1(item);
        handler.postAtTime((Runnable) item3, (Object) null, value);
        return item3;
    }

    public static final Runnable postDelayed(android.os.Handler handler, long value, Object object, t7.a item) {
        androidx.core.os.HandlerKt$postDelayed$runnable$1 item2 = new androidx.core.os.HandlerKt$postDelayed$runnable$1(item);
        if (object != null) {
            androidx.core.os.HandlerCompat.postDelayed(handler, (Runnable) item2, object, value);
            return item2;
        }
        handler.postDelayed((Runnable) item2, value);
        return item2;
    }

    public static Runnable postDelayed$default(android.os.Handler handler, long value, Object object, t7.a item, int value2, Object object2) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            androidx.core.os.HandlerKt$postDelayed$runnable$1 item2 = new androidx.core.os.HandlerKt$postDelayed$runnable$1(item);
            if (object != null) {
                androidx.core.os.HandlerCompat.postDelayed(handler, (Runnable) item2, object, value);
                return item2;
            }
            handler.postDelayed((Runnable) item2, value);
            return item2;
        }
        androidx.core.os.HandlerKt$postDelayed$runnable$1 item3 = new androidx.core.os.HandlerKt$postDelayed$runnable$1(item);
        if (0 != 0) {
            androidx.core.os.HandlerCompat.postDelayed(handler, (Runnable) item3, (Object) null, value);
            return item3;
        }
        handler.postDelayed((Runnable) item3, value);
        return item3;
    }
}
