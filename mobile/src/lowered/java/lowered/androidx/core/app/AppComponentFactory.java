package lowered.androidx.core.app;

/** AppComponentFactory.java (androidx.core.app.AppComponentFactory) */
public final class AppComponentFactory {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.app.AppComponentFactory) self).$init();
        return;
    }

    /** instantiateActivity(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Activity; */
    public static Object instantiateActivity(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.core.app.AppComponentFactory) self).instantiateActivityCompat(arg1, arg2, arg3);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
        return arg1;
    }

    /** instantiateActivityCompat(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Activity; */
    public static Object instantiateActivityCompat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 0;
                    arg3 = null;
                case 1:
                    try {
                        arg1 = api.java.lang.Class.forName(arg2, iA3, arg1);
                        arg2 = api.android.app.Activity.class;
                        arg1 = ((api.java.lang.Class) arg1).asSubclass(arg2);
                        iA2 = 0;
                        arg2 = null;
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(arg2);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = "Couldn\'t call constructor";
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** instantiateApplication(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/app/Application; */
    public static Object instantiateApplication(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.core.app.AppComponentFactory) self).instantiateApplicationCompat(arg1, arg2);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.app.Application.class);
        return arg1;
    }

    /** instantiateApplicationCompat(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/app/Application; */
    public static Object instantiateApplicationCompat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = api.java.lang.Class.forName(arg2, i0, arg1);
                        arg2 = api.android.app.Application.class;
                        arg1 = ((api.java.lang.Class) arg1).asSubclass(arg2);
                        iA2 = 0;
                        arg2 = null;
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(arg2);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.app.Application.class);
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Couldn\'t call constructor";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** instantiateProvider(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/content/ContentProvider; */
    public static Object instantiateProvider(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.core.app.AppComponentFactory) self).instantiateProviderCompat(arg1, arg2);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.ContentProvider.class);
        return arg1;
    }

    /** instantiateProviderCompat(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/content/ContentProvider; */
    public static Object instantiateProviderCompat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = api.java.lang.Class.forName(arg2, i0, arg1);
                        arg2 = api.android.content.ContentProvider.class;
                        arg1 = ((api.java.lang.Class) arg1).asSubclass(arg2);
                        iA2 = 0;
                        arg2 = null;
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(arg2);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.content.ContentProvider.class);
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Couldn\'t call constructor";
                    ((api.java.lang.RuntimeException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** instantiateReceiver(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/BroadcastReceiver; */
    public static Object instantiateReceiver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.core.app.AppComponentFactory) self).instantiateReceiverCompat(arg1, arg2, arg3);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.BroadcastReceiver.class);
        return arg1;
    }

    /** instantiateReceiverCompat(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/BroadcastReceiver; */
    public static Object instantiateReceiverCompat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 0;
                    arg3 = null;
                case 1:
                    try {
                        arg1 = api.java.lang.Class.forName(arg2, iA3, arg1);
                        arg2 = api.android.content.BroadcastReceiver.class;
                        arg1 = ((api.java.lang.Class) arg1).asSubclass(arg2);
                        iA2 = 0;
                        arg2 = null;
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(arg2);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.content.BroadcastReceiver.class);
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = "Couldn\'t call constructor";
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** instantiateService(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Service; */
    public static Object instantiateService(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.core.app.AppComponentFactory) self).instantiateServiceCompat(arg1, arg2, arg3);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.app.Service.class);
        return arg1;
    }

    /** instantiateServiceCompat(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Service; */
    public static Object instantiateServiceCompat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 0;
                    arg3 = null;
                case 1:
                    try {
                        arg1 = api.java.lang.Class.forName(arg2, iA3, arg1);
                        arg2 = api.android.app.Service.class;
                        arg1 = ((api.java.lang.Class) arg1).asSubclass(arg2);
                        iA2 = 0;
                        arg2 = null;
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(arg2);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.app.Service.class);
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = "Couldn\'t call constructor";
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
