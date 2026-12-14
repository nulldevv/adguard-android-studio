package lowered.androidx.lifecycle;

/** androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory */
public final class ViewModelProvider$AndroidViewModelFactory {
    /** Landroidx/lifecycle/viewmodel/CreationExtras$Key; */
    public static Object APPLICATION_KEY;
    /** Landroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory$Companion; */
    public static Object Companion;
    public static final String DEFAULT_KEY = "androidx.lifecycle.ViewModelProvider.DefaultKey";
    /** Landroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory; */
    public static Object sInstance;
    /** Landroid/app/Application; */
    public Object application;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion) o0).$init(o1);
        api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.Companion = o0;
        o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion$ApplicationKeyImpl.INSTANCE;
        api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).$init(o0, i1);
        return;
    }

    /** <init>(Landroid/app/Application;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "application";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroid/app/Application;I)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory) self).$init();
        ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).application = arg1;
        return;
    }

    /** access$getSInstance$cp()Landroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory; */
    public static Object access$getSInstance$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.sInstance;
        return o0;
    }

    /** access$setSInstance$cp(Landroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory;)V */
    public static void access$setSInstance$cp(Object arg1) throws Throwable {
        api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.sInstance = arg1;
        return;
    }

    /** create(Ljava/lang/Class;Landroid/app/Application;)Landroidx/lifecycle/ViewModel; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Cannot create an instance of ";
                    o1 = api.androidx.lifecycle.AndroidViewModel.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg1);
                    if (i1 == 0) { block = 11; continue; }
                case 1:
                    try {
                        o1 = api.android.app.Application.class;
                        o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1};
                        o1 = ((api.java.lang.Class) arg1).getConstructor(o1);
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        arg2 = ((api.java.lang.reflect.Constructor) o1).newInstance(arg2);
                        arg2 = bridge.Runtime.cast(arg2, api.androidx.lifecycle.ViewModel.class);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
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
                    arg1 = "{\n                try {\n\u2026          }\n            }";
                    api.kotlin.jvm.internal.p.f(arg2, arg1);
                    block = 12; continue;
                case 3:
                    arg2 = caughtError;
                    block = 7; continue;
                case 4:
                    arg2 = caughtError;
                    block = 8; continue;
                case 5:
                    arg2 = caughtError;
                    block = 9; continue;
                case 6:
                    arg2 = caughtError;
                    block = 10; continue;
                case 7:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, arg2);
                    throw (Throwable) o1;
                case 8:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, arg2);
                    throw (Throwable) o1;
                case 9:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, arg2);
                    throw (Throwable) o1;
                case 10:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, arg2);
                    throw (Throwable) o1;
                case 11:
                    arg2 = ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory) self).$parent$create(arg1);
                case 12:
                    return arg2;
            }
        }
    }

    /** getInstance(Landroid/app/Application;)Landroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory; */
    public static Object getInstance(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.Companion;
        arg1 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory$Companion) o0).getInstance(arg1);
        return arg1;
    }

    /** create(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel; */
    public static Object create$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).application;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).create(arg1, o0);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** create(Ljava/lang/Class;Landroidx/lifecycle/viewmodel/CreationExtras;)Landroidx/lifecycle/ViewModel; */
    public static Object create$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "extras";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).application;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).create(arg1);
                    block = 6; continue;
                case 2:
                    o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY;
                    arg2 = ((api.androidx.lifecycle.viewmodel.CreationExtras) arg2).get(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.android.app.Application.class);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).create(arg1, arg2);
                    block = 6; continue;
                case 4:
                    arg2 = api.androidx.lifecycle.AndroidViewModel.class;
                    iA2 = ((api.java.lang.Class) arg2).isAssignableFrom(arg1);
                    if (iA2 != 0) { block = 7; continue; }
                case 5:
                    arg1 = ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory) self).$parent$create(arg1);
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "CreationExtras must have an application by `APPLICATION_KEY`";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
