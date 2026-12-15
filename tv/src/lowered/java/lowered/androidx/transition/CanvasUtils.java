package lowered.androidx.transition;

/** CanvasUtils.java (androidx.transition.CanvasUtils) */
public final class CanvasUtils {
    /** Ljava/lang/reflect/Method; */
    public static Object sInorderBarrierMethod;
    public static boolean sOrderMethodsFetched;
    /** Ljava/lang/reflect/Method; */
    public static Object sReorderBarrierMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** enableZ(Landroid/graphics/Canvas;Z)V */
    public static void enableZ(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Canvas.class;
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 29;
                    if (i1 < i2) { block = 4; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    api.androidx.transition.a.a(arg1);
                    block = 18; continue;
                case 3:
                    api.androidx.transition.b.a(arg1);
                    block = 18; continue;
                case 4:
                    i2 = 28;
                    if (i1 == i2) { block = 19; continue; }
                case 5:
                    i1 = api.androidx.transition.CanvasUtils.sOrderMethodsFetched;
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 9; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    try {
                        o3 = "insertReorderBarrier";
                        o3 = ((api.java.lang.Class) o0).getDeclaredMethod(o3, o2);
                        api.androidx.transition.CanvasUtils.sReorderBarrierMethod = o3;
                        ((api.java.lang.reflect.AccessibleObject) o3).setAccessible(i1);
                        o3 = "insertInorderBarrier";
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o3, o2);
                        api.androidx.transition.CanvasUtils.sInorderBarrierMethod = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    api.androidx.transition.CanvasUtils.sOrderMethodsFetched = i1;
                case 9:
                    if (arg2 == 0) { block = 13; continue; }
                case 10:
                    try {
                        o0 = api.androidx.transition.CanvasUtils.sReorderBarrierMethod;
                        if (o0 == null) { block = 13; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, o2);
                        block = 13; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        if (arg2 != 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        oA1 = api.androidx.transition.CanvasUtils.sInorderBarrierMethod;
                        if (oA1 == null) { block = 18; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        ((api.java.lang.reflect.Method) oA1).invoke(arg1, o2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    block = 18; continue;
                case 17:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    ((api.java.lang.RuntimeException) oA1).$init$2(arg1);
                    throw (Throwable) oA1;
                case 18:
                    return;
                case 19:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA1 = "This method doesn\'t work on Pie!";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }
}
