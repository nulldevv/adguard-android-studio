package lowered.androidx.work.multiprocess;

/** IListenableWorkerImpl.java (androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy) */
public final class IListenableWorkerImpl$Stub$Proxy {
    /** Landroid/os/IBinder; */
    public Object mRemote;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy) self).mRemote = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy) self).mRemote;
        return o0;
    }

    /** getInterfaceDescriptor()Ljava/lang/String; */
    public static Object getInterfaceDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.multiprocess.IListenableWorkerImpl.DESCRIPTOR;
        return o0;
    }

    /** interrupt([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void interrupt(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.androidx.work.multiprocess.IListenableWorkerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeByteArray(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 2;
                        ((api.android.os.IBinder) arg1).transact(i2, o0, arg2, i1);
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

    /** startWork([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void startWork(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.androidx.work.multiprocess.IListenableWorkerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeByteArray(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        ((api.android.os.IBinder) arg1).transact(i1, o0, arg2, i1);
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
