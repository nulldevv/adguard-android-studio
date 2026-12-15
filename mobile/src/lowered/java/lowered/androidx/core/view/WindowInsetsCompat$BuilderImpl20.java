package lowered.androidx.core.view;

/** WindowInsetsCompat.java (androidx.core.view.WindowInsetsCompat$BuilderImpl20) */
public final class WindowInsetsCompat$BuilderImpl20 {
    /** Ljava/lang/reflect/Constructor; */
    public static Object sConstructor;
    public static boolean sConstructorFetched;
    /** Ljava/lang/reflect/Field; */
    public static Object sConsumedField;
    public static boolean sConsumedFieldFetched;
    /** Landroid/view/WindowInsets; */
    public Object mPlatformInsets;
    /** Landroidx/core/graphics/Insets; */
    public Object mStableInsets;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).$init();
        o0 = api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.createWindowInsetsInstance();
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl20) self).mPlatformInsets = o0;
        return;
    }

    /** <init>(Landroidx/core/view/WindowInsetsCompat;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).$init(arg1);
        arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).toWindowInsets();
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl20) self).mPlatformInsets = arg1;
        return;
    }

    /** createWindowInsetsInstance()Landroid/view/WindowInsets; */
    public static Object createWindowInsetsInstance() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.sConsumedFieldFetched;
                    i1 = 1;
                    o2 = api.android.view.WindowInsets.class;
                    o3 = "WindowInsetsCompat";
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = "CONSUMED";
                        o0 = ((api.java.lang.Class) o2).getDeclaredField(o0);
                        api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.sConsumedField = o0;
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o4 = "Could not retrieve WindowInsets.CONSUMED field";
                    api.android.util.Log.i(o3, o4, o0);
                case 4:
                    api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.sConsumedFieldFetched = i1;
                case 5:
                    o0 = api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.sConsumedField;
                    i4 = 0;
                    o4 = null;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    try {
                        o0 = ((api.java.lang.reflect.Field) o0).get(o4);
                        o0 = bridge.Runtime.cast(o0, api.android.view.WindowInsets.class);
                        if (o0 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o5 = api.android.view.WindowInsets.$allocate();
                        ((api.android.view.WindowInsets) o5).$init(o0);
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return o5;
                case 9:
                    o0 = caughtError;
                    o5 = "Could not get value from WindowInsets.CONSUMED field";
                    api.android.util.Log.i(o3, o5, o0);
                case 10:
                    i0 = api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.sConstructorFetched;
                    if (i0 != 0) { block = 15; continue; }
                case 11:
                    try {
                        o0 = api.android.graphics.Rect.class;
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                        o0 = ((api.java.lang.Class) o2).getConstructor(o0);
                        api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.sConstructor = o0;
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = caughtError;
                    o2 = "Could not retrieve WindowInsets(Rect) constructor";
                    api.android.util.Log.i(o3, o2, o0);
                case 14:
                    api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.sConstructorFetched = i1;
                case 15:
                    o0 = api.androidx.core.view.WindowInsetsCompat$BuilderImpl20.sConstructor;
                    if (o0 == null) { block = 19; continue; }
                case 16:
                    try {
                        o1 = api.android.graphics.Rect.$allocate();
                        ((api.android.graphics.Rect) o1).$init();
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o1);
                        o0 = bridge.Runtime.cast(o0, api.android.view.WindowInsets.class);
                    } catch (caught.api.java.lang.ReflectiveOperationException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    return o0;
                case 18:
                    o0 = caughtError;
                    o1 = "Could not invoke WindowInsets(Rect) constructor";
                    api.android.util.Log.i(o3, o1, o0);
                case 19:
                    return o4;
            }
        }
    }

    /** build()Landroidx/core/view/WindowInsetsCompat; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).applyInsetTypes();
        o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl20) self).mPlatformInsets;
        o0 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(o0);
        o1 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask;
        ((api.androidx.core.view.WindowInsetsCompat) o0).setOverriddenInsets(o1);
        o1 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl20) self).mStableInsets;
        ((api.androidx.core.view.WindowInsetsCompat) o0).setStableInsets(o1);
        return o0;
    }

    /** setStableInsets(Landroidx/core/graphics/Insets;)V */
    public static void setStableInsets(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl20) self).mStableInsets = arg1;
        return;
    }

    /** setSystemWindowInsets(Landroidx/core/graphics/Insets;)V */
    public static void setSystemWindowInsets(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl20) self).mPlatformInsets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.core.graphics.Insets) arg1).left;
                    i2 = ((api.androidx.core.graphics.Insets) arg1).top;
                    i3 = ((api.androidx.core.graphics.Insets) arg1).right;
                    iA1 = ((api.androidx.core.graphics.Insets) arg1).bottom;
                    arg1 = ((api.android.view.WindowInsets) o0).replaceSystemWindowInsets(i1, i2, i3, iA1);
                    ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl20) self).mPlatformInsets = arg1;
                case 2:
                    return;
            }
        }
    }
}
