package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AppLocalesMetadataHolderService */
public final class AppLocalesMetadataHolderService {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.app.Service) self).$init();
        return;
    }

    /** getServiceInfo(Landroid/content/Context;)Landroid/content/pm/ServiceInfo; */
    public static Object getServiceInfo(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = api.androidx.appcompat.app.AppLocalesMetadataHolderService$Api24Impl.getDisabledComponentFlag();
        i0 = i0 | 128;
        o1 = ((api.android.content.Context) arg1).getPackageManager();
        o2 = api.android.content.ComponentName.$allocate();
        o3 = api.androidx.appcompat.app.AppLocalesMetadataHolderService.class;
        ((api.android.content.ComponentName) o2).$init$2(arg1, o3);
        arg1 = ((api.android.content.pm.PackageManager) o1).getServiceInfo(o2, i0);
        return arg1;
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }
}
