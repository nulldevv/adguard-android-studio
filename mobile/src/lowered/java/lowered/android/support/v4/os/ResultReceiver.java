package lowered.android.support.v4.os;

/** ResultReceiver.java (android.support.v4.os.ResultReceiver) */
public final class ResultReceiver {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public boolean e;
    /** Landroid/os/Handler; */
    public Object i;
    /** Landroid/support/v4/os/a; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.os.ResultReceiver$a.$allocate();
        ((api.android.support.v4.os.ResultReceiver$a) o0).$init();
        api.android.support.v4.os.ResultReceiver.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.os.ResultReceiver) self).e = i0;
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.os.ResultReceiver) self).i = o0;
        arg1 = ((api.android.os.Parcel) arg1).readStrongBinder();
        arg1 = api.android.support.v4.os.IResultReceiver$a.n0(arg1);
        ((api.android.support.v4.os.ResultReceiver) self).j = arg1;
        return;
    }

    /** a(ILandroid/os/Bundle;)V */
    public static void a(Object self, int arg1, Object arg2) throws Throwable {
        return;
    }

    /** b(ILandroid/os/Bundle;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.support.v4.os.ResultReceiver) self).e;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.android.support.v4.os.ResultReceiver) self).i;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = api.android.support.v4.os.ResultReceiver$c.$allocate();
                    ((api.android.support.v4.os.ResultReceiver$c) o1).$init(self, arg1, arg2);
                    ((api.android.os.Handler) o0).post(o1);
                    block = 4; continue;
                case 3:
                    ((api.android.support.v4.os.ResultReceiver) self).a(arg1, arg2);
                case 4:
                    return;
                case 5:
                    o0 = ((api.android.support.v4.os.ResultReceiver) self).j;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    try {
                        ((api.android.support.v4.os.IResultReceiver) o0).l0(arg1, arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    return;
            }
        }
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        oA2 = ((api.android.support.v4.os.ResultReceiver) self).j;
                        if (oA2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        oA2 = api.android.support.v4.os.ResultReceiver$b.$allocate();
                        ((api.android.support.v4.os.ResultReceiver$b) oA2).$init(self);
                        ((api.android.support.v4.os.ResultReceiver) self).j = oA2;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA2 = ((api.android.support.v4.os.ResultReceiver) self).j;
                        oA2 = ((api.android.os.IInterface) oA2).asBinder();
                        ((api.android.os.Parcel) arg1).writeStrongBinder(oA2);
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }
}
