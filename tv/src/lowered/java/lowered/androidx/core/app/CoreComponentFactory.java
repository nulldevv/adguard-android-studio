package lowered.androidx.core.app;

/** CoreComponentFactory.java (androidx.core.app.CoreComponentFactory) */
public final class CoreComponentFactory {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.app.AppComponentFactory) self).$init();
        return;
    }

    /** checkCompatWrapper(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object checkCompatWrapper(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.app.CoreComponentFactory$CompatWrapped ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.app.CoreComponentFactory$CompatWrapped.class);
                    o0 = ((api.androidx.core.app.CoreComponentFactory$CompatWrapped) o0).getWrapper();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** instantiateActivity(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Activity; */
    public static Object instantiateActivity(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.android.app.AppComponentFactory) self).$parent$instantiateActivity(arg1, arg2, arg3);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
        return arg1;
    }

    /** instantiateApplication(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/app/Application; */
    public static Object instantiateApplication(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.app.AppComponentFactory) self).$parent$instantiateApplication(arg1, arg2);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.app.Application.class);
        return arg1;
    }

    /** instantiateProvider(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroid/content/ContentProvider; */
    public static Object instantiateProvider(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.app.AppComponentFactory) self).$parent$instantiateProvider(arg1, arg2);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.ContentProvider.class);
        return arg1;
    }

    /** instantiateReceiver(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/BroadcastReceiver; */
    public static Object instantiateReceiver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.android.app.AppComponentFactory) self).$parent$instantiateReceiver(arg1, arg2, arg3);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.BroadcastReceiver.class);
        return arg1;
    }

    /** instantiateService(Ljava/lang/ClassLoader;Ljava/lang/String;Landroid/content/Intent;)Landroid/app/Service; */
    public static Object instantiateService(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.android.app.AppComponentFactory) self).$parent$instantiateService(arg1, arg2, arg3);
        arg1 = api.androidx.core.app.CoreComponentFactory.checkCompatWrapper(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.app.Service.class);
        return arg1;
    }
}
