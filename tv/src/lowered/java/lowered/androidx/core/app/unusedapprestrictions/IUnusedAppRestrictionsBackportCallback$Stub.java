package lowered.androidx.core.app.unusedapprestrictions;

/** IUnusedAppRestrictionsBackportCallback.java (androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub) */
public final class IUnusedAppRestrictionsBackportCallback$Stub {
    public static final int TRANSACTION_onIsPermissionRevocationEnabledForAppResult = 1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback.DESCRIPTOR;
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroidx/core/app/unusedapprestrictions/IUnusedAppRestrictionsBackportCallback; */
    public static Object asInterface(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback.DESCRIPTOR;
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback.class);
                    return o0;
                case 5:
                    o0 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy.$allocate();
                    ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        return self;
    }

    /** onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z */
    public static int onTransact(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback.DESCRIPTOR;
                    i1 = 1;
                    if (arg1 < i1) { block = 3; continue; }
                case 1:
                    i2 = 0xffffff;
                    if (arg1 > i2) { block = 3; continue; }
                case 2:
                    ((api.android.os.Parcel) arg2).enforceInterface(o0);
                case 3:
                    i2 = 0x5f4e5446;
                    if (arg1 != i2) { block = 5; continue; }
                case 4:
                    ((api.android.os.Parcel) arg3).writeString(o0);
                    return i1;
                case 5:
                    if (arg1 == i1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 7:
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = i1;
                    block = 10; continue;
                case 9:
                    arg1 = iA3;
                case 10:
                    iA2 = ((api.android.os.Parcel) arg2).readInt();
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    iA3 = i1;
                case 12:
                    ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback) self).onIsPermissionRevocationEnabledForAppResult(arg1, iA3);
                    return i1;
            }
        }
    }
}
