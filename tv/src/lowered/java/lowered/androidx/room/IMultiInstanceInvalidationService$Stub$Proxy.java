package lowered.androidx.room;

/** IMultiInstanceInvalidationService.java (androidx.room.IMultiInstanceInvalidationService$Stub$Proxy) */
public final class IMultiInstanceInvalidationService$Stub$Proxy {
    /** Landroid/os/IBinder; */
    public Object mRemote;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.IMultiInstanceInvalidationService$Stub$Proxy) self).mRemote = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.IMultiInstanceInvalidationService$Stub$Proxy) self).mRemote;
        return o0;
    }

    /** broadcastInvalidation(I[Ljava/lang/String;)V */
    public static void broadcastInvalidation(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = "androidx.room.IMultiInstanceInvalidationService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeInt(arg1);
                        ((api.android.os.Parcel) o0).writeStringArray(arg2);
                        oA1 = ((api.androidx.room.IMultiInstanceInvalidationService$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 3;
                        ((api.android.os.IBinder) oA1).transact(i2, o0, arg2, i1);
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

    /** getInterfaceDescriptor()Ljava/lang/String; */
    public static Object getInterfaceDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = "androidx.room.IMultiInstanceInvalidationService";
        return o0;
    }

    /** registerCallback(Landroidx/room/IMultiInstanceInvalidationCallback;Ljava/lang/String;)I */
    public static int registerCallback(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "androidx.room.IMultiInstanceInvalidationService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg1);
                        ((api.android.os.Parcel) o0).writeString(arg2);
                        arg1 = ((api.androidx.room.IMultiInstanceInvalidationService$Stub$Proxy) self).mRemote;
                        iA2 = 1;
                        i2 = 0;
                        o2 = null;
                        ((api.android.os.IBinder) arg1).transact(iA2, o0, o1, i2);
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 3:
                    arg1 = caughtError;
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterCallback(Landroidx/room/IMultiInstanceInvalidationCallback;I)V */
    public static void unregisterCallback(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "androidx.room.IMultiInstanceInvalidationService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg1);
                        ((api.android.os.Parcel) o0).writeInt(arg2);
                        arg1 = ((api.androidx.room.IMultiInstanceInvalidationService$Stub$Proxy) self).mRemote;
                        arg2 = 2;
                        i2 = 0;
                        o2 = null;
                        ((api.android.os.IBinder) arg1).transact(arg2, o0, o1, i2);
                        ((api.android.os.Parcel) o1).readException();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }
}
