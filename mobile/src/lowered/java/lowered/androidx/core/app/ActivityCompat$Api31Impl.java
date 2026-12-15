package lowered.androidx.core.app;

/** ActivityCompat.java (androidx.core.app.ActivityCompat$Api31Impl) */
public final class ActivityCompat$Api31Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isLaunchedFromBubble(Landroid/app/Activity;)Z */
    public static int isLaunchedFromBubble(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.app.Activity) arg1).isLaunchedFromBubble();
        return iA0;
    }

    /** shouldShowRequestPermissionRationale(Landroid/app/Activity;Ljava/lang/String;)Z */
    public static int shouldShowRequestPermissionRationale(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.app.Activity) arg1).getApplication();
                        o0 = ((api.android.content.Context) o0).getPackageManager();
                        o1 = api.android.content.pm.PackageManager.class;
                        o2 = "shouldShowRequestPermissionRationale";
                        o3 = api.java.lang.String.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o1).getMethod(o2, o3);
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        o0 = ((api.java.lang.reflect.Method) o1).invoke(o0, o2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        iA0 = ((api.java.lang.Boolean) o0).booleanValue();
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    iA0 = ((api.android.app.Activity) arg1).shouldShowRequestPermissionRationale(arg2);
                    return iA0;
            }
        }
    }
}
