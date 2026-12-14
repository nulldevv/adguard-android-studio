package lowered.androidx.room;

/** androidx.room.QueryInterceptorProgram */
public final class QueryInterceptorProgram {
    /** Ljava/util/List; */
    public Object bindArgsCache;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.room.QueryInterceptorProgram) self).bindArgsCache = o0;
        return;
    }

    /** saveArgsToCache(ILjava/lang/Object;)V */
    public static void saveArgsToCache(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + -1;
                    o0 = ((api.androidx.room.QueryInterceptorProgram) self).bindArgsCache;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 < i0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.room.QueryInterceptorProgram) self).bindArgsCache;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 > arg1) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.room.QueryInterceptorProgram) self).bindArgsCache;
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.List) o1).add(o2);
                    if (i0 == arg1) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    o0 = ((api.androidx.room.QueryInterceptorProgram) self).bindArgsCache;
                    ((api.java.util.List) o0).set(arg1, arg2);
                    return;
            }
        }
    }

    /** bindBlob(I[B)V */
    public static void bindBlob(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.androidx.room.QueryInterceptorProgram) self).saveArgsToCache(arg1, arg2);
        return;
    }

    /** bindDouble(ID)V */
    public static void bindDouble(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object oA2 = null;
        oA2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits2));
        ((api.androidx.room.QueryInterceptorProgram) self).saveArgsToCache(arg1, oA2);
        return;
    }

    /** bindLong(IJ)V */
    public static void bindLong(Object self, int arg1, long arg2) throws Throwable {
        Object oA2 = null;
        oA2 = api.java.lang.Long.valueOf(arg2);
        ((api.androidx.room.QueryInterceptorProgram) self).saveArgsToCache(arg1, oA2);
        return;
    }

    /** bindNull(I)V */
    public static void bindNull(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.room.QueryInterceptorProgram) self).saveArgsToCache(arg1, o0);
        return;
    }

    /** bindString(ILjava/lang/String;)V */
    public static void bindString(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.androidx.room.QueryInterceptorProgram) self).saveArgsToCache(arg1, arg2);
        return;
    }

    /** clearBindings()V */
    public static void clearBindings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorProgram) self).bindArgsCache;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** getBindArgsCache$room_runtime_release()Ljava/util/List; */
    public static Object getBindArgsCache$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.QueryInterceptorProgram) self).bindArgsCache;
        return o0;
    }
}
