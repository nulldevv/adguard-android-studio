package lowered.androidx.core.content.res;

/** ResourcesCompat.java (androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl) */
public final class ResourcesCompat$ThemeCompat$Api23Impl {
    /** Ljava/lang/reflect/Method; */
    public static Object sRebaseMethod;
    public static boolean sRebaseMethodFetched;
    /** Ljava/lang/Object; */
    public static Object sRebaseMethodLock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl.sRebaseMethodLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** rebase(Landroid/content/res/Resources$Theme;)V */
    public static void rebase(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl.sRebaseMethodLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = api.androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl.sRebaseMethodFetched;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 10; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    try {
                        o3 = api.android.content.res.Resources$Theme.class;
                        o4 = "rebase";
                        o3 = ((api.java.lang.Class) o3).getDeclaredMethod(o4, o2);
                        api.androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl.sRebaseMethod = o3;
                        ((api.java.lang.reflect.AccessibleObject) o3).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 9; continue;
                case 6:
                    arg1 = caughtError;
                    block = 18; continue;
                case 7:
                    o3 = caughtError;
                case 8:
                    try {
                        o4 = "ResourcesCompat";
                        o5 = "Failed to retrieve rebase() method";
                        api.android.util.Log.i(o4, o5, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        api.androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl.sRebaseMethodFetched = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o1 = api.androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl.sRebaseMethod;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    if (o1 == null) { block = 17; continue; }
                case 12:
                    try {
                        ((api.java.lang.reflect.Method) o1).invoke(arg1, o2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    block = 17; continue;
                case 14:
                    arg1 = caughtError;
                    block = 16; continue;
                case 15:
                    arg1 = caughtError;
                case 16:
                    try {
                        o1 = "ResourcesCompat";
                        o3 = "Failed to invoke rebase() method via reflection";
                        api.android.util.Log.i(o1, o3, arg1);
                        api.androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl.sRebaseMethod = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    throw (Throwable) arg1;
            }
        }
    }
}
