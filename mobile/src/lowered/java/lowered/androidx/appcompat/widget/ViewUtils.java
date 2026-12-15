package lowered.androidx.appcompat.widget;

/** ViewUtils.java (androidx.appcompat.widget.ViewUtils) */
public final class ViewUtils {
    public static final boolean SDK_LEVEL_SUPPORTS_AUTOSIZE = false;
    public static final String TAG = "ViewUtils";
    /** Ljava/lang/reflect/Method; */
    public static Object sComputeFitSystemWindowsMethod;
    public static boolean sInitComputeFitSystemWindowsMethod;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = 1;
        api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** computeFitSystemWindows(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Rect;)V */
    public static void computeFitSystemWindows(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Rect.class;
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 29;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    api.androidx.appcompat.widget.ViewUtils$Api29Impl.computeFitSystemWindows(arg1, arg2, arg3);
                    block = 12; continue;
                case 2:
                    i1 = api.androidx.appcompat.widget.ViewUtils.sInitComputeFitSystemWindowsMethod;
                    o2 = "ViewUtils";
                    if (i1 != 0) { block = 8; continue; }
                case 3:
                    i1 = 1;
                    api.androidx.appcompat.widget.ViewUtils.sInitComputeFitSystemWindowsMethod = i1;
                case 4:
                    try {
                        o3 = api.android.view.View.class;
                        o4 = "computeFitSystemWindows";
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o0};
                        o0 = ((api.java.lang.Class) o3).getDeclaredMethod(o4, o0);
                        api.androidx.appcompat.widget.ViewUtils.sComputeFitSystemWindowsMethod = o0;
                        i0 = ((api.java.lang.reflect.AccessibleObject) o0).isAccessible();
                        if (i0 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.appcompat.widget.ViewUtils.sComputeFitSystemWindowsMethod;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = "Could not find method computeFitSystemWindows. Oh well.";
                    api.android.util.Log.d(o2, o0);
                case 8:
                    o0 = api.androidx.appcompat.widget.ViewUtils.sComputeFitSystemWindowsMethod;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    try {
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = caughtError;
                    arg2 = "Could not invoke computeFitSystemWindows";
                    api.android.util.Log.d(o2, arg2, arg1);
                case 12:
                    return;
            }
        }
    }

    /** isLayoutRtl(Landroid/view/View;)Z */
    public static int isLayoutRtl(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.view.View) arg1).getLayoutDirection();
                    i0 = 1;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** makeOptionalFitsSystemWindows(Landroid/view/View;)V */
    public static void makeOptionalFitsSystemWindows(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Could not invoke makeOptionalFitsSystemWindows";
                    o1 = "ViewUtils";
                case 1:
                    try {
                        o2 = ((api.java.lang.Object) arg1).$getClass();
                        o3 = "makeOptionalFitsSystemWindows";
                        i4 = 0;
                        o4 = null;
                        o2 = ((api.java.lang.Class) o2).getMethod(o3, o4);
                        i3 = ((api.java.lang.reflect.AccessibleObject) o2).isAccessible();
                        if (i3 != 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o2).setAccessible(i3);
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.java.lang.reflect.Method) o2).invoke(arg1, o4);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 10; continue;
                case 7:
                    api.android.util.Log.d(o1, o0, arg1);
                    block = 10; continue;
                case 8:
                    api.android.util.Log.d(o1, o0, arg1);
                    block = 10; continue;
                case 9:
                    arg1 = "Could not find method makeOptionalFitsSystemWindows. Oh well...";
                    api.android.util.Log.d(o1, arg1);
                case 10:
                    return;
            }
        }
    }
}
