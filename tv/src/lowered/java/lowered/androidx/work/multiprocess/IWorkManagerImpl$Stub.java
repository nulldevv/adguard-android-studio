package lowered.androidx.work.multiprocess;

/** IWorkManagerImpl.java (androidx.work.multiprocess.IWorkManagerImpl$Stub) */
public final class IWorkManagerImpl$Stub {
    public static final int TRANSACTION_cancelAllWork = 7;
    public static final int TRANSACTION_cancelAllWorkByTag = 5;
    public static final int TRANSACTION_cancelUniqueWork = 6;
    public static final int TRANSACTION_cancelWorkById = 4;
    public static final int TRANSACTION_enqueueContinuation = 3;
    public static final int TRANSACTION_enqueueWorkRequests = 1;
    public static final int TRANSACTION_queryWorkInfo = 8;
    public static final int TRANSACTION_setForegroundAsync = 10;
    public static final int TRANSACTION_setProgress = 9;
    public static final int TRANSACTION_updateUniquePeriodicWorkRequest = 2;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroidx/work/multiprocess/IWorkManagerImpl; */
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
                    o0 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.androidx.work.multiprocess.IWorkManagerImpl ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.multiprocess.IWorkManagerImpl.class);
                    return o0;
                case 5:
                    o0 = api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy.$allocate();
                    ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) o0).$init(arg1);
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
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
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
                    switch (arg1) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 13; continue;
                        case 5: block = 12; continue;
                        case 6: block = 11; continue;
                        case 7: block = 10; continue;
                        case 8: block = 9; continue;
                        case 9: block = 8; continue;
                        case 10: block = 7; continue;
                    }
                case 6:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 7:
                    oA1 = ((api.android.os.Parcel) arg2).createByteArray();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).setForegroundAsync(oA1, arg2);
                    block = 17; continue;
                case 8:
                    oA1 = ((api.android.os.Parcel) arg2).createByteArray();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).setProgress(oA1, arg2);
                    block = 17; continue;
                case 9:
                    oA1 = ((api.android.os.Parcel) arg2).createByteArray();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).queryWorkInfo(oA1, arg2);
                    block = 17; continue;
                case 10:
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(oA1);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).cancelAllWork(oA1);
                    block = 17; continue;
                case 11:
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).cancelUniqueWork(oA1, arg2);
                    block = 17; continue;
                case 12:
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).cancelAllWorkByTag(oA1, arg2);
                    block = 17; continue;
                case 13:
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).cancelWorkById(oA1, arg2);
                    block = 17; continue;
                case 14:
                    oA1 = ((api.android.os.Parcel) arg2).createByteArray();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).enqueueContinuation(oA1, arg2);
                    block = 17; continue;
                case 15:
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg3 = ((api.android.os.Parcel) arg2).createByteArray();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).updateUniquePeriodicWorkRequest(oA1, arg3, arg2);
                    block = 17; continue;
                case 16:
                    oA1 = ((api.android.os.Parcel) arg2).createByteArray();
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    arg2 = api.androidx.work.multiprocess.IWorkManagerImplCallback$Stub.asInterface(arg2);
                    ((api.androidx.work.multiprocess.IWorkManagerImpl) self).enqueueWorkRequests(oA1, arg2);
                case 17:
                    return i1;
            }
        }
    }
}
