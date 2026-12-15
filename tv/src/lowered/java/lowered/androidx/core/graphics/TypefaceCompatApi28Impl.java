package lowered.androidx.core.graphics;

/** TypefaceCompatApi28Impl.java (androidx.core.graphics.TypefaceCompatApi28Impl) */
public final class TypefaceCompatApi28Impl {
    public static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    public static final String DEFAULT_FAMILY = "sans-serif";
    public static final int RESOLVE_BY_FONT_TABLE = -1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).$init();
        return;
    }

    /** createFromFamiliesWithDefault(Ljava/lang/Object;)Landroid/graphics/Typeface; */
    public static Object createFromFamiliesWithDefault(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mFontFamily;
                        i1 = 1;
                        o0 = api.java.lang.reflect.Array.newInstance(o0, i1);
                        i1 = 0;
                        o1 = null;
                        api.java.lang.reflect.Array.set(o0, i1, arg1);
                        arg1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mCreateFromFamiliesWithDefault;
                        o1 = "sans-serif";
                        i2 = -1;
                        o3 = api.java.lang.Integer.valueOf(i2);
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o3, (api.java.lang.Object) o2};
                        i1 = 0;
                        o1 = null;
                        arg1 = ((api.java.lang.reflect.Method) arg1).invoke(o1, o0);
                        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Typeface.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                case 4:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** createWeightStyle(Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object createWeightStyle(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = api.android.graphics.Typeface.create(arg2, arg3, arg4);
        return arg1;
    }

    /** obtainCreateFromFamiliesWithDefaultMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object obtainCreateFromFamiliesWithDefaultMethod(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        i0 = 1;
        arg1 = api.java.lang.reflect.Array.newInstance(arg1, i0);
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        o1 = api.java.lang.String.class;
        o2 = api.java.lang.Integer.TYPE;
        arg1 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o1, (api.java.lang.Class) o2, (api.java.lang.Class) o2};
        o1 = api.android.graphics.Typeface.class;
        o2 = "createFromFamiliesWithDefault";
        arg1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, arg1);
        ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(i0);
        return arg1;
    }
}
