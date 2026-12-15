package lowered.androidx.core.app.unusedapprestrictions;

/** IUnusedAppRestrictionsBackportService.java (androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy) */
public final class IUnusedAppRestrictionsBackportService$Stub$Proxy {
    /** Landroid/os/IBinder; */
    public Object mRemote;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy) self).mRemote = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy) self).mRemote;
        return o0;
    }

    /** getInterfaceDescriptor()Ljava/lang/String; */
    public static Object getInterfaceDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService.DESCRIPTOR;
        return o0;
    }

    /** isPermissionRevocationEnabledForApp(Landroidx/core/app/unusedapprestrictions/IUnusedAppRestrictionsBackportCallback;)V */
    public static void isPermissionRevocationEnabledForApp(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg1);
                        arg1 = ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy) self).mRemote;
                        i1 = 0;
                        o1 = null;
                        i2 = 1;
                        ((api.android.os.IBinder) arg1).transact(i2, o0, o1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }
}
