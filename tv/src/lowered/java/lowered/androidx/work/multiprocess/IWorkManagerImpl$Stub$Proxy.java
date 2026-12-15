package lowered.androidx.work.multiprocess;

/** IWorkManagerImpl.java (androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) */
public final class IWorkManagerImpl$Stub$Proxy {
    /** Landroid/os/IBinder; */
    public Object mRemote;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
        return o0;
    }

    /** cancelAllWork(Landroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void cancelAllWork(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg1);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        i1 = 0;
                        o1 = null;
                        i2 = 1;
                        i3 = 7;
                        ((api.android.os.IBinder) arg1).transact(i3, o0, o1, i2);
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

    /** cancelAllWorkByTag(Ljava/lang/String;Landroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void cancelAllWorkByTag(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeString(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 5;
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

    /** cancelUniqueWork(Ljava/lang/String;Landroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void cancelUniqueWork(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeString(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 6;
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

    /** cancelWorkById(Ljava/lang/String;Landroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void cancelWorkById(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeString(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 4;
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

    /** enqueueContinuation([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void enqueueContinuation(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeByteArray(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 3;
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

    /** enqueueWorkRequests([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void enqueueWorkRequests(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeByteArray(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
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

    /** getInterfaceDescriptor()Ljava/lang/String; */
    public static Object getInterfaceDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
        return o0;
    }

    /** queryWorkInfo([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void queryWorkInfo(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeByteArray(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 8;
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

    /** setForegroundAsync([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void setForegroundAsync(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeByteArray(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 10;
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

    /** setProgress([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void setProgress(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeByteArray(arg1);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg2);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        i2 = 9;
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

    /** updateUniquePeriodicWorkRequest(Ljava/lang/String;[BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public static void updateUniquePeriodicWorkRequest(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeString(arg1);
                        ((api.android.os.Parcel) o0).writeByteArray(arg2);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg3);
                        arg1 = ((api.androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy) self).mRemote;
                        iA2 = 0;
                        arg2 = null;
                        iA3 = 1;
                        i1 = 2;
                        ((api.android.os.IBinder) arg1).transact(i1, o0, arg2, iA3);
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
