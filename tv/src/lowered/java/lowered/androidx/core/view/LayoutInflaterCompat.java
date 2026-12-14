package lowered.androidx.core.view;

/** androidx.core.view.LayoutInflaterCompat */
public final class LayoutInflaterCompat {
    public static final String TAG = "LayoutInflaterCompatHC";
    public static boolean sCheckedField;
    /** Ljava/lang/reflect/Field; */
    public static Object sLayoutInflaterFactory2Field;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** forceSetFactory2(Landroid/view/LayoutInflater;Landroid/view/LayoutInflater$Factory2;)V */
    public static void forceSetFactory2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.view.LayoutInflater.class;
                    i1 = api.androidx.core.view.LayoutInflaterCompat.sCheckedField;
                    o2 = "; inflation may have unexpected results.";
                    o3 = "LayoutInflaterCompatHC";
                    if (i1 != 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    try {
                        o4 = "mFactory2";
                        o4 = ((api.java.lang.Class) o0).getDeclaredField(o4);
                        api.androidx.core.view.LayoutInflaterCompat.sLayoutInflaterFactory2Field = o4;
                        ((api.java.lang.reflect.AccessibleObject) o4).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o4 = caughtError;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "forceSetFactory2 Could not find field \'mFactory2\' on class ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o0 = ((api.java.lang.Class) o0).getName();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.io.sentry.android.core.w0.e(o3, o0, o4);
                case 5:
                    api.androidx.core.view.LayoutInflaterCompat.sCheckedField = i1;
                case 6:
                    o0 = api.androidx.core.view.LayoutInflaterCompat.sLayoutInflaterFactory2Field;
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    try {
                        ((api.java.lang.reflect.Field) o0).set(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg2 = caughtError;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "forceSetFactory2 could not set the Factory2 on LayoutInflater ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.w0.e(o3, arg1, arg2);
                case 10:
                    return;
            }
        }
    }

    /** getFactory(Landroid/view/LayoutInflater;)Landroidx/core/view/LayoutInflaterFactory; */
    public static Object getFactory(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.LayoutInflater) arg1).getFactory();
                    i0 = (arg1 instanceof api.androidx.core.view.LayoutInflaterCompat$Factory2Wrapper ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.LayoutInflaterCompat$Factory2Wrapper.class);
                    arg1 = ((api.androidx.core.view.LayoutInflaterCompat$Factory2Wrapper) arg1).mDelegateFactory;
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** setFactory(Landroid/view/LayoutInflater;Landroidx/core/view/LayoutInflaterFactory;)V */
    public static void setFactory(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.LayoutInflaterCompat$Factory2Wrapper.$allocate();
        ((api.androidx.core.view.LayoutInflaterCompat$Factory2Wrapper) o0).$init(arg2);
        ((api.android.view.LayoutInflater) arg1).setFactory2(o0);
        return;
    }

    /** setFactory2(Landroid/view/LayoutInflater;Landroid/view/LayoutInflater$Factory2;)V */
    public static void setFactory2(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.LayoutInflater) arg1).setFactory2(arg2);
        return;
    }
}
