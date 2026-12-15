package lowered.androidx.lifecycle;

/** ViewModelProvider.kt (androidx.lifecycle.ViewModelProvider$NewInstanceFactory) */
public final class ViewModelProvider$NewInstanceFactory {
    /** Landroidx/lifecycle/ViewModelProvider$NewInstanceFactory$Companion; */
    public static Object Companion;
    /** Landroidx/lifecycle/viewmodel/CreationExtras$Key; */
    public static Object VIEW_MODEL_KEY;
    /** Landroidx/lifecycle/ViewModelProvider$NewInstanceFactory; */
    public static Object sInstance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion) o0).$init(o1);
        api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.Companion = o0;
        o0 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion$ViewModelKeyImpl.INSTANCE;
        api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.VIEW_MODEL_KEY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$getSInstance$cp()Landroidx/lifecycle/ViewModelProvider$NewInstanceFactory; */
    public static Object access$getSInstance$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.sInstance;
        return o0;
    }

    /** access$setSInstance$cp(Landroidx/lifecycle/ViewModelProvider$NewInstanceFactory;)V */
    public static void access$setSInstance$cp(Object arg1) throws Throwable {
        api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.sInstance = arg1;
        return;
    }

    /** getInstance()Landroidx/lifecycle/ViewModelProvider$NewInstanceFactory; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory.Companion;
        o0 = ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory$Companion) o0).getInstance();
        return o0;
    }

    /** create(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel; */
    public static Object create(Object self, Object modelClass) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Cannot create an instance of ";
                    o1 = "modelClass";
                    api.kotlin.jvm.internal.Intrinsics.f(modelClass, o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.java.lang.Class) modelClass).getDeclaredConstructor(o1);
                        o1 = ((api.java.lang.reflect.Constructor) o2).newInstance(o1);
                        o2 = "{\n                modelC\u2026wInstance()\n            }";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.ViewModel.class);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    o1 = caughtError;
                    block = 6; continue;
                case 4:
                    o1 = caughtError;
                    block = 7; continue;
                case 5:
                    o1 = caughtError;
                    block = 8; continue;
                case 6:
                    o2 = api.java.lang.RuntimeException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append$2(modelClass);
                    modelClass = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.RuntimeException) o2).$init(modelClass, o1);
                    throw (Throwable) o2;
                case 7:
                    o2 = api.java.lang.RuntimeException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append$2(modelClass);
                    modelClass = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.RuntimeException) o2).$init(modelClass, o1);
                    throw (Throwable) o2;
                case 8:
                    o2 = api.java.lang.RuntimeException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append$2(modelClass);
                    modelClass = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.RuntimeException) o2).$init(modelClass, o1);
                    throw (Throwable) o2;
            }
        }
    }
}
