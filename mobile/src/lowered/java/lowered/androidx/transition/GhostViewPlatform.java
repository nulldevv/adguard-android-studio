package lowered.androidx.transition;

/** androidx.transition.GhostViewPlatform */
public final class GhostViewPlatform {
    public static final String TAG = "GhostViewApi21";
    /** Ljava/lang/reflect/Method; */
    public static Object sAddGhostMethod;
    public static boolean sAddGhostMethodFetched;
    /** Ljava/lang/Class; */
    public static Object sGhostViewClass;
    public static boolean sGhostViewClassFetched;
    /** Ljava/lang/reflect/Method; */
    public static Object sRemoveGhostMethod;
    public static boolean sRemoveGhostMethodFetched;
    /** Landroid/view/View; */
    public Object mGhostView;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.transition.GhostViewPlatform) self).mGhostView = arg1;
        return;
    }

    /** addGhost(Landroid/view/View;Landroid/view/ViewGroup;Landroid/graphics/Matrix;)Landroidx/transition/GhostView; */
    public static Object addGhost(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.transition.GhostViewPlatform.fetchAddGhostMethod();
                    o0 = api.androidx.transition.GhostViewPlatform.sAddGhostMethod;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o2 = api.androidx.transition.GhostViewPlatform.$allocate();
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                        ((api.androidx.transition.GhostViewPlatform) o2).$init(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o2;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
                case 4:
                    return o1;
            }
        }
    }

    /** fetchAddGhostMethod()V */
    public static void fetchAddGhostMethod() throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.GhostViewPlatform.sAddGhostMethodFetched;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        api.androidx.transition.GhostViewPlatform.fetchGhostViewClass();
                        o1 = api.androidx.transition.GhostViewPlatform.sGhostViewClass;
                        o2 = "addGhost";
                        o3 = api.android.view.View.class;
                        o4 = api.android.view.ViewGroup.class;
                        o5 = api.android.graphics.Matrix.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        api.androidx.transition.GhostViewPlatform.sAddGhostMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = "GhostViewApi21";
                    o3 = "Failed to retrieve addGhost method";
                    api.android.util.Log.i(o2, o3, o1);
                case 5:
                    api.androidx.transition.GhostViewPlatform.sAddGhostMethodFetched = i0;
                case 6:
                    return;
            }
        }
    }

    /** fetchGhostViewClass()V */
    public static void fetchGhostViewClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.GhostViewPlatform.sGhostViewClassFetched;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = "android.view.GhostView";
                        o0 = api.java.lang.Class.forName(o0);
                        api.androidx.transition.GhostViewPlatform.sGhostViewClass = o0;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = "GhostViewApi21";
                    o2 = "Failed to retrieve GhostView class";
                    api.android.util.Log.i(o1, o2, o0);
                case 4:
                    i0 = 1;
                    api.androidx.transition.GhostViewPlatform.sGhostViewClassFetched = i0;
                case 5:
                    return;
            }
        }
    }

    /** fetchRemoveGhostMethod()V */
    public static void fetchRemoveGhostMethod() throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.GhostViewPlatform.sRemoveGhostMethodFetched;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        api.androidx.transition.GhostViewPlatform.fetchGhostViewClass();
                        o1 = api.androidx.transition.GhostViewPlatform.sGhostViewClass;
                        o2 = "removeGhost";
                        o3 = api.android.view.View.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        api.androidx.transition.GhostViewPlatform.sRemoveGhostMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = "GhostViewApi21";
                    o3 = "Failed to retrieve removeGhost method";
                    api.android.util.Log.i(o2, o3, o1);
                case 5:
                    api.androidx.transition.GhostViewPlatform.sRemoveGhostMethodFetched = i0;
                case 6:
                    return;
            }
        }
    }

    /** removeGhost(Landroid/view/View;)V */
    public static void removeGhost(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.transition.GhostViewPlatform.fetchRemoveGhostMethod();
                    o0 = api.androidx.transition.GhostViewPlatform.sRemoveGhostMethod;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        i1 = 0;
                        o1 = null;
                        ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** reserveEndViewTransition(Landroid/view/ViewGroup;Landroid/view/View;)V */
    public static void reserveEndViewTransition(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.GhostViewPlatform) self).mGhostView;
        ((api.android.view.View) o0).setVisibility(arg1);
        return;
    }
}
