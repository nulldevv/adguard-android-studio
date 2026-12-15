package lowered.androidx.lifecycle;

/** ViewModelProvider.kt (androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) */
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
    public static void initialize$2(Object self, Object application) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "application";
        api.kotlin.jvm.internal.Intrinsics.g(application, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).$init(application, i0);
        return;
    }

    /** <init>(Landroid/app/Application;I)V */
    public static void initialize$3(Object self, Object application, int unused) throws Throwable {
        ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory) self).$init();
        ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).application = application;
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
    public static Object create(Object self, Object modelClass, Object app) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Cannot create an instance of ";
                    o1 = api.androidx.lifecycle.AndroidViewModel.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(modelClass);
                    if (i1 == 0) { block = 11; continue; }
                case 1:
                    try {
                        o1 = api.android.app.Application.class;
                        o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1};
                        o1 = ((api.java.lang.Class) modelClass).getConstructor(o1);
                        app = new api.java.lang.Object[] {(api.java.lang.Object) app};
                        app = ((api.java.lang.reflect.Constructor) o1).newInstance(app);
                        app = bridge.Runtime.cast(app, api.androidx.lifecycle.ViewModel.class);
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
                    modelClass = "{\n                try {\n\u2026          }\n            }";
                    api.kotlin.jvm.internal.Intrinsics.f(app, modelClass);
                    block = 12; continue;
                case 3:
                    app = caughtError;
                    block = 7; continue;
                case 4:
                    app = caughtError;
                    block = 8; continue;
                case 5:
                    app = caughtError;
                    block = 9; continue;
                case 6:
                    app = caughtError;
                    block = 10; continue;
                case 7:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(modelClass);
                    modelClass = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(modelClass, app);
                    throw (Throwable) o1;
                case 8:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(modelClass);
                    modelClass = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(modelClass, app);
                    throw (Throwable) o1;
                case 9:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(modelClass);
                    modelClass = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(modelClass, app);
                    throw (Throwable) o1;
                case 10:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(modelClass);
                    modelClass = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(modelClass, app);
                    throw (Throwable) o1;
                case 11:
                    app = ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory) self).create(modelClass);
                case 12:
                    return app;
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
    public static Object create2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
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
    public static Object create3(Object self, Object modelClass, Object extras) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modelClass";
                    api.kotlin.jvm.internal.Intrinsics.g(modelClass, o0);
                    o0 = "extras";
                    api.kotlin.jvm.internal.Intrinsics.g(extras, o0);
                    o0 = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).application;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    modelClass = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).create(modelClass);
                    block = 6; continue;
                case 2:
                    o0 = api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.APPLICATION_KEY;
                    extras = ((api.androidx.lifecycle.viewmodel.CreationExtras) extras).get(o0);
                    extras = bridge.Runtime.cast(extras, api.android.app.Application.class);
                    if (extras == null) { block = 4; continue; }
                case 3:
                    modelClass = ((api.androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory) self).create(modelClass, extras);
                    block = 6; continue;
                case 4:
                    extras = api.androidx.lifecycle.AndroidViewModel.class;
                    iA2 = ((api.java.lang.Class) extras).isAssignableFrom(modelClass);
                    if (iA2 != 0) { block = 7; continue; }
                case 5:
                    modelClass = ((api.androidx.lifecycle.ViewModelProvider$NewInstanceFactory) self).create(modelClass);
                case 6:
                    return modelClass;
                case 7:
                    modelClass = api.java.lang.IllegalArgumentException.$allocate();
                    extras = "CreationExtras must have an application by `APPLICATION_KEY`";
                    ((api.java.lang.IllegalArgumentException) modelClass).$init(extras);
                    throw (Throwable) modelClass;
            }
        }
    }
}
