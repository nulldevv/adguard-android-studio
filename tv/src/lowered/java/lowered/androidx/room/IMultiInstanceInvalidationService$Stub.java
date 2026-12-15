package lowered.androidx.room;

/** IMultiInstanceInvalidationService.java (androidx.room.IMultiInstanceInvalidationService$Stub) */
public final class IMultiInstanceInvalidationService$Stub {
    public static final int TRANSACTION_broadcastInvalidation = 3;
    public static final int TRANSACTION_registerCallback = 1;
    public static final int TRANSACTION_unregisterCallback = 2;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "androidx.room.IMultiInstanceInvalidationService";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroidx/room/IMultiInstanceInvalidationService; */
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
                    o0 = "androidx.room.IMultiInstanceInvalidationService";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.androidx.room.IMultiInstanceInvalidationService ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.IMultiInstanceInvalidationService.class);
                    return o0;
                case 5:
                    o0 = api.androidx.room.IMultiInstanceInvalidationService$Stub$Proxy.$allocate();
                    ((api.androidx.room.IMultiInstanceInvalidationService$Stub$Proxy) o0).$init(arg1);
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
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "androidx.room.IMultiInstanceInvalidationService";
                    i1 = 1;
                    if (arg1 < i1) { block = 3; continue; }
                case 1:
                    i2 = 0xffffff;
                    if (arg1 > i2) { block = 3; continue; }
                case 2:
                    ((api.android.os.Parcel) arg2).enforceInterface(o0);
                case 3:
                    i2 = 0x5f4e5446;
                    if (arg1 == i2) { block = 12; continue; }
                case 4:
                    if (arg1 == i1) { block = 10; continue; }
                case 5:
                    i0 = 2;
                    if (arg1 == i0) { block = 9; continue; }
                case 6:
                    i0 = 3;
                    if (arg1 == i0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 8:
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    arg2 = ((api.android.os.Parcel) arg2).createStringArray();
                    ((api.androidx.room.IMultiInstanceInvalidationService) self).broadcastInvalidation(arg1, arg2);
                    block = 11; continue;
                case 9:
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.androidx.room.IMultiInstanceInvalidationCallback$Stub.asInterface(oA1);
                    iA2 = ((api.android.os.Parcel) arg2).readInt();
                    ((api.androidx.room.IMultiInstanceInvalidationService) self).unregisterCallback(oA1, iA2);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    block = 11; continue;
                case 10:
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.androidx.room.IMultiInstanceInvalidationCallback$Stub.asInterface(oA1);
                    arg2 = ((api.android.os.Parcel) arg2).readString();
                    arg1 = ((api.androidx.room.IMultiInstanceInvalidationService) self).registerCallback(oA1, arg2);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                case 11:
                    return i1;
                case 12:
                    ((api.android.os.Parcel) arg3).writeString(o0);
                    return i1;
            }
        }
    }
}
