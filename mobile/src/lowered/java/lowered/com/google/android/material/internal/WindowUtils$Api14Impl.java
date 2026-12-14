package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.WindowUtils$Api14Impl */
public final class WindowUtils$Api14Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getCurrentWindowBounds(Landroid/view/WindowManager;)Landroid/graphics/Rect; */
    public static Object getCurrentWindowBounds(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.WindowManager) arg1).getDefaultDisplay();
                    o0 = api.com.google.android.material.internal.WindowUtils$Api14Impl.getRealSizeForDisplay(arg1);
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    i2 = ((api.android.graphics.Point) o0).x;
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.graphics.Point) o0).y;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.graphics.Rect) o1).right = i2;
                    ((api.android.graphics.Rect) o1).bottom = i0;
                    block = 5; continue;
                case 4:
                    ((api.android.view.Display) arg1).getRectSize(o1);
                case 5:
                    return o1;
            }
        }
    }

    /** getRealSizeForDisplay(Landroid/view/Display;)Landroid/graphics/Point; */
    public static Object getRealSizeForDisplay(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Point.$allocate();
                    ((api.android.graphics.Point) o0).$init();
                case 1:
                    try {
                        o1 = api.android.view.Display.class;
                        o2 = "getRealSize";
                        o3 = api.android.graphics.Point.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                        ((api.java.lang.reflect.Method) o1).invoke(arg1, o2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 9; continue;
                case 3:
                    arg1 = caughtError;
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    arg1 = caughtError;
                    block = 8; continue;
                case 6:
                    o1 = api.com.google.android.material.internal.WindowUtils.access$000();
                    api.io.sentry.android.core.w0.h(o1, arg1);
                    block = 9; continue;
                case 7:
                    o1 = api.com.google.android.material.internal.WindowUtils.access$000();
                    api.io.sentry.android.core.w0.h(o1, arg1);
                    block = 9; continue;
                case 8:
                    o1 = api.com.google.android.material.internal.WindowUtils.access$000();
                    api.io.sentry.android.core.w0.h(o1, arg1);
                case 9:
                    return o0;
            }
        }
    }
}
