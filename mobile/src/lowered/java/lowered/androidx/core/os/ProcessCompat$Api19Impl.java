package lowered.androidx.core.os;

/** ProcessCompat.java (androidx.core.os.ProcessCompat$Api19Impl) */
public final class ProcessCompat$Api19Impl {
    /** Ljava/lang/reflect/Method; */
    public static Object sMethodUserHandleIsAppMethod;
    public static boolean sResolved;
    /** Ljava/lang/Object; */
    public static Object sResolvedLock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.os.ProcessCompat$Api19Impl.sResolvedLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isApplicationUid(I)Z */
    public static int isApplicationUid(int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA0 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    try {
                        o1 = api.androidx.core.os.ProcessCompat$Api19Impl.sResolvedLock;
                        bridge.Runtime.lock(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i2 = api.androidx.core.os.ProcessCompat$Api19Impl.sResolved;
                        if (i2 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        api.androidx.core.os.ProcessCompat$Api19Impl.sResolved = i0;
                        o2 = api.android.os.UserHandle.class;
                        o3 = "isApp";
                        o4 = api.java.lang.Integer.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o2 = ((api.java.lang.Class) o2).getDeclaredMethod(o3, o4);
                        api.androidx.core.os.ProcessCompat$Api19Impl.sMethodUserHandleIsAppMethod = o2;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        oA0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o1 = api.androidx.core.os.ProcessCompat$Api19Impl.sMethodUserHandleIsAppMethod;
                        if (o1 == null) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        oA0 = api.java.lang.Integer.valueOf(arg1);
                        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                        i2 = 0;
                        o2 = null;
                        oA0 = ((api.java.lang.reflect.Method) o1).invoke(o2, oA0);
                        oA0 = bridge.Runtime.cast(oA0, api.java.lang.Boolean.class);
                        if (oA0 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.java.lang.Boolean) oA0).booleanValue();
                        return arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        oA0 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        oA0 = api.java.lang.NullPointerException.$allocate();
                        ((api.java.lang.NullPointerException) oA0).$init();
                        throw (Throwable) oA0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        throw (Throwable) oA0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    ((api.java.lang.Throwable) oA0).printStackTrace();
                case 14:
                    return i0;
            }
        }
    }
}
