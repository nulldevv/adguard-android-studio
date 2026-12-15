package lowered.androidx.transition;

/** ViewGroupUtils.java (androidx.transition.ViewGroupUtils) */
public final class ViewGroupUtils {
    /** Ljava/lang/reflect/Method; */
    public static Object sGetChildDrawingOrderMethod;
    public static boolean sGetChildDrawingOrderMethodFetched;
    public static boolean sTryHiddenSuppressLayout;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getChildDrawingOrder(Landroid/view/ViewGroup;I)I */
    public static int getChildDrawingOrder(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.transition.d.a(arg1, arg2);
                    return iA0;
                case 2:
                    i0 = api.androidx.transition.ViewGroupUtils.sGetChildDrawingOrderMethodFetched;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    try {
                        o1 = api.android.view.ViewGroup.class;
                        o2 = "getChildDrawingOrder";
                        o3 = api.java.lang.Integer.TYPE;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        api.androidx.transition.ViewGroupUtils.sGetChildDrawingOrderMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    api.androidx.transition.ViewGroupUtils.sGetChildDrawingOrderMethodFetched = i0;
                case 6:
                    o0 = api.androidx.transition.ViewGroupUtils.sGetChildDrawingOrderMethod;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    try {
                        i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        o2 = api.java.lang.Integer.valueOf(arg2);
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                        iA0 = ((api.java.lang.Integer) arg1).intValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return iA0;
                case 9:
                    return arg2;
            }
        }
    }

    /** getOverlay(Landroid/view/ViewGroup;)Landroidx/transition/ViewGroupOverlayImpl; */
    public static Object getOverlay(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ViewGroupOverlayApi18.$allocate();
        ((api.androidx.transition.ViewGroupOverlayApi18) o0).$init(arg1);
        return o0;
    }

    /** hiddenSuppressLayout(Landroid/view/ViewGroup;Z)V */
    public static void hiddenSuppressLayout(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewGroupUtils.sTryHiddenSuppressLayout;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        api.androidx.transition.e.a(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    api.androidx.transition.ViewGroupUtils.sTryHiddenSuppressLayout = iA0;
                case 4:
                    return;
            }
        }
    }

    /** suppressLayout(Landroid/view/ViewGroup;Z)V */
    public static void suppressLayout(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.transition.e.a(arg1, arg2);
                    block = 3; continue;
                case 2:
                    api.androidx.transition.ViewGroupUtils.hiddenSuppressLayout(arg1, arg2);
                case 3:
                    return;
            }
        }
    }
}
