package lowered.androidx.core.content;

/** UnusedAppRestrictionsBackportServiceConnection.java (androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) */
public final class UnusedAppRestrictionsBackportServiceConnection {
    /** Landroid/content/Context; */
    public Object mContext;
    public boolean mHasBoundService;
    /** Landroidx/concurrent/futures/ResolvableFuture; */
    public Object mResultFuture;
    /** Landroidx/core/app/unusedapprestrictions/IUnusedAppRestrictionsBackportService; */
    public Object mUnusedAppRestrictionsService;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mUnusedAppRestrictionsService = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mHasBoundService = i0;
        ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mContext = arg1;
        return;
    }

    /** getBackportCallback()Landroidx/core/app/unusedapprestrictions/IUnusedAppRestrictionsBackportCallback; */
    public static Object getBackportCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1.$allocate();
        ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1) o0).$init(self);
        return o0;
    }

    /** connectAndFetchResult(Landroidx/concurrent/futures/ResolvableFuture;)V */
    public static void connectAndFetchResult(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mHasBoundService;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mHasBoundService = i0;
                    ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mResultFuture = arg1;
                    arg1 = api.android.content.Intent.$allocate();
                    o1 = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService";
                    ((api.android.content.Intent) arg1).$init(o1);
                    o1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mContext;
                    o1 = ((api.android.content.Context) o1).getPackageManager();
                    o1 = api.androidx.core.content.PackageManagerCompat.getPermissionRevocationVerifierApp(o1);
                    arg1 = ((api.android.content.Intent) arg1).setPackage(o1);
                    o1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mContext;
                    ((api.android.content.Context) o1).bindService(arg1, self, i0);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Each UnusedAppRestrictionsBackportServiceConnection can only be bound once.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** disconnectFromService()V */
    public static void disconnectFromService(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mHasBoundService;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mHasBoundService = i0;
                    o0 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mContext;
                    ((api.android.content.Context) o0).unbindService(self);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "bindService must be called before unbind";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V */
    public static void onServiceConnected(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub.asInterface(arg2);
                    ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mUnusedAppRestrictionsService = arg1;
                case 1:
                    try {
                        arg2 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).getBackportCallback();
                        ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService) arg1).isPermissionRevocationEnabledForApp(arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mResultFuture;
                    iA2 = 0;
                    arg2 = null;
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    ((api.androidx.concurrent.futures.ResolvableFuture) arg1).set(arg2);
                case 4:
                    return;
            }
        }
    }

    /** onServiceDisconnected(Landroid/content/ComponentName;)V */
    public static void onServiceDisconnected(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) self).mUnusedAppRestrictionsService = arg1;
        return;
    }
}
