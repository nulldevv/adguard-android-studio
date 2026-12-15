package lowered.androidx.core.app.unusedapprestrictions;

/** IUnusedAppRestrictionsBackportCallback.java (androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy) */
public final class IUnusedAppRestrictionsBackportCallback$Stub$Proxy {
    /** Landroid/os/IBinder; */
    public Object mRemote;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy) self).mRemote = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy) self).mRemote;
        return o0;
    }

    /** getInterfaceDescriptor()Ljava/lang/String; */
    public static Object getInterfaceDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback.DESCRIPTOR;
        return o0;
    }

    /** onIsPermissionRevocationEnabledForAppResult(ZZ)V */
    public static void onIsPermissionRevocationEnabledForAppResult(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        i1 = 1;
                        ((api.android.os.Parcel) o0).writeInt(arg1);
                        ((api.android.os.Parcel) o0).writeInt(arg2);
                        oA1 = ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy) self).mRemote;
                        arg2 = 0;
                        oA2 = null;
                        ((api.android.os.IBinder) oA1).transact(i1, o0, oA2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 3:
                    oA1 = caughtError;
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) oA1;
            }
        }
    }
}
