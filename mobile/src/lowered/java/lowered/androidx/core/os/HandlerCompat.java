package lowered.androidx.core.os;

/** HandlerCompat.java (androidx.core.os.HandlerCompat) */
public final class HandlerCompat {
    public static final String TAG = "HandlerCompat";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createAsync(Landroid/os/Looper;)Landroid/os/Handler; */
    public static Object createAsync(Object arg1) throws Throwable {
        arg1 = api.androidx.core.os.HandlerCompat$Api28Impl.createAsync(arg1);
        return arg1;
    }

    /** createAsync(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroid/os/Handler; */
    public static Object createAsync$2(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.os.HandlerCompat$Api28Impl.createAsync(arg1, arg2);
        return arg1;
    }

    /** hasCallbacks(Landroid/os/Handler;Ljava/lang/Runnable;)Z */
    public static int hasCallbacks(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.os.HandlerCompat$Api29Impl.hasCallbacks(arg1, arg2);
                    return iA0;
                case 2:
                    try {
                        o0 = api.android.os.Handler.class;
                        o1 = "hasCallbacks";
                        o2 = api.java.lang.Runnable.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return iA0;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    arg1 = caughtError;
                    block = 8; continue;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    block = 9; continue;
                case 8:
                    arg2 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Failed to call Handler.hasCallbacks(), but there is no safe failure mode for this method. Raising exception.";
                    ((api.java.lang.UnsupportedOperationException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 9:
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    iA1 = (arg1 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (iA1 != 0) { block = 13; continue; }
                case 10:
                    iA1 = (arg1 instanceof api.java.lang.Error ? 1 : 0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Error.class);
                    throw (Throwable) arg1;
                case 12:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** postDelayed(Landroid/os/Handler;Ljava/lang/Runnable;Ljava/lang/Object;J)Z */
    public static int postDelayed(Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.os.HandlerCompat$Api28Impl.postDelayed(arg1, arg2, arg3, arg4);
        return iA0;
    }
}
