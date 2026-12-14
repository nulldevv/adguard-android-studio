package lowered.androidx.lifecycle;

/** androidx.lifecycle.SavedStateViewModelFactoryKt */
public final class SavedStateViewModelFactoryKt {
    /** Ljava/util/List; */
    public static Object ANDROID_VIEWMODEL_SIGNATURE;
    /** Ljava/util/List; */
    public static Object VIEWMODEL_SIGNATURE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.app.Application.class;
        o1 = api.androidx.lifecycle.SavedStateHandle.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o1};
        o0 = api.n6.q.p(o0);
        api.androidx.lifecycle.SavedStateViewModelFactoryKt.ANDROID_VIEWMODEL_SIGNATURE = o0;
        o0 = api.n6.q.e(o1);
        api.androidx.lifecycle.SavedStateViewModelFactoryKt.VIEWMODEL_SIGNATURE = o0;
        return;
    }

    /** access$getANDROID_VIEWMODEL_SIGNATURE$p()Ljava/util/List; */
    public static Object access$getANDROID_VIEWMODEL_SIGNATURE$p() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.SavedStateViewModelFactoryKt.ANDROID_VIEWMODEL_SIGNATURE;
        return o0;
    }

    /** access$getVIEWMODEL_SIGNATURE$p()Ljava/util/List; */
    public static Object access$getVIEWMODEL_SIGNATURE$p() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.SavedStateViewModelFactoryKt.VIEWMODEL_SIGNATURE;
        return o0;
    }

    /** findMatchingConstructor(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor; */
    public static Object findMatchingConstructor(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "signature";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.java.lang.Class) arg1).getConstructors();
                    o1 = "modelClass.constructors";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 9; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.java.lang.reflect.Constructor) o3).getParameterTypes();
                    o5 = "constructor.parameterTypes";
                    api.kotlin.jvm.internal.p.e(o4, o5);
                    o4 = api.n6.i.u0(o4);
                    i5 = api.kotlin.jvm.internal.p.a(arg2, o4);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>";
                    api.kotlin.jvm.internal.p.d(o3, arg1);
                    return o3;
                case 4:
                    i3 = ((api.java.util.List) arg2).size();
                    i5 = ((api.java.util.List) o4).size();
                    if (i3 != i5) { block = 8; continue; }
                case 5:
                    i3 = ((api.java.util.List) o4).containsAll(arg2);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " must have parameters in the proper order: ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** newInstance(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Landroidx/lifecycle/ViewModel; */
    public static Object newInstance(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "constructor";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "params";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg3);
                        arg3 = api.java.util.Arrays.copyOf$2(arg3, i0);
                        arg2 = ((api.java.lang.reflect.Constructor) arg2).newInstance(arg3);
                        arg2 = bridge.Runtime.cast(arg2, api.androidx.lifecycle.ViewModel.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg2;
                case 3:
                    arg2 = caughtError;
                    block = 6; continue;
                case 4:
                    arg2 = caughtError;
                    block = 7; continue;
                case 5:
                    arg2 = caughtError;
                    block = 8; continue;
                case 6:
                    arg3 = api.java.lang.RuntimeException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "An exception happened in constructor of ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = ((api.java.lang.reflect.InvocationTargetException) arg2).getCause();
                    ((api.java.lang.RuntimeException) arg3).$init(arg1, arg2);
                    throw (Throwable) arg3;
                case 7:
                    arg3 = api.java.lang.RuntimeException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "A ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " cannot be instantiated.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.RuntimeException) arg3).$init(arg1, arg2);
                    throw (Throwable) arg3;
                case 8:
                    arg3 = api.java.lang.RuntimeException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to access ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.RuntimeException) arg3).$init(arg1, arg2);
                    throw (Throwable) arg3;
            }
        }
    }
}
