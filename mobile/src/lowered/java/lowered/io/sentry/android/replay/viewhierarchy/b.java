package lowered.io.sentry.android.replay.viewhierarchy;

/** io.sentry.android.replay.viewhierarchy.b */
public final class b {
    /** Lio/sentry/android/replay/viewhierarchy/b$a; */
    public static Object m;
    public static int n;
    public float a;
    public float b;
    public int c;
    public int d;
    public float e;
    public int f;
    /** Lio/sentry/android/replay/viewhierarchy/b; */
    public Object g;
    public boolean h;
    public boolean i;
    public boolean j;
    /** Landroid/graphics/Rect; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.io.sentry.android.replay.viewhierarchy.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.android.replay.viewhierarchy.b$a) o0).$init(o1);
        api.io.sentry.android.replay.viewhierarchy.b.m = o0;
        i0 = 8;
        api.io.sentry.android.replay.viewhierarchy.b.n = i0;
        return;
    }

    /** <init>(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V */
    public static void initialize(Object self, float arg1, float arg2, int arg3, int arg4, float arg5, int arg6, Object arg7, int arg8, int arg9, int arg10, Object arg11) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits5 = Float.floatToRawIntBits(arg5);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.viewhierarchy.b) self).a = Float.intBitsToFloat(bits1);
        ((api.io.sentry.android.replay.viewhierarchy.b) self).b = Float.intBitsToFloat(bits2);
        ((api.io.sentry.android.replay.viewhierarchy.b) self).c = arg3;
        ((api.io.sentry.android.replay.viewhierarchy.b) self).d = arg4;
        ((api.io.sentry.android.replay.viewhierarchy.b) self).e = Float.intBitsToFloat(bits5);
        ((api.io.sentry.android.replay.viewhierarchy.b) self).f = arg6;
        ((api.io.sentry.android.replay.viewhierarchy.b) self).g = arg7;
        ((api.io.sentry.android.replay.viewhierarchy.b) self).h = arg8;
        ((api.io.sentry.android.replay.viewhierarchy.b) self).i = arg9;
        ((api.io.sentry.android.replay.viewhierarchy.b) self).j = arg10;
        ((api.io.sentry.android.replay.viewhierarchy.b) self).k = arg11;
        return;
    }

    /** <init>(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, float arg1, float arg2, int arg3, int arg4, float arg5, int arg6, Object arg7, int arg8, int arg9, int arg10, Object arg11, Object arg12) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits5 = Float.floatToRawIntBits(arg5);
        ((api.io.sentry.android.replay.viewhierarchy.b) self).$init(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg3, arg4, Float.intBitsToFloat(bits5), arg6, arg7, arg8, arg9, arg10, arg11);
        return;
    }

    /** a()F */
    public static float a(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.io.sentry.android.replay.viewhierarchy.b) self).e);
        return Float.intBitsToFloat(i0);
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.viewhierarchy.b) self).d;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.viewhierarchy.b) self).h;
        return i0;
    }

    /** d()Landroid/graphics/Rect; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.viewhierarchy.b) self).k;
        return o0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.viewhierarchy.b) self).c;
        return i0;
    }

    /** f(Ljava/util/List;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.replay.viewhierarchy.b) self).l = arg1;
        return;
    }

    /** g(Z)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.viewhierarchy.b) self).g;
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.android.replay.viewhierarchy.b) o0).i = arg1;
                    o0 = ((api.io.sentry.android.replay.viewhierarchy.b) o0).g;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h(Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(self);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.io.sentry.android.replay.viewhierarchy.b) self).l;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    api.kotlin.jvm.internal.p.d(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.android.replay.viewhierarchy.b.class);
                    ((api.io.sentry.android.replay.viewhierarchy.b) o1).h(arg1);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
