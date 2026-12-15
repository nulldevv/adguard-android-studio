package lowered.android.support.v4.os;

/** IResultReceiver.java (android.support.v4.os.a$a$a) */
public final class IResultReceiver$a$a {
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.os.IResultReceiver$a$a) self).c = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.os.IResultReceiver$a$a) self).c;
        return o0;
    }

    /** l0(ILandroid/os/Bundle;)V */
    public static void l0(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.android.support.v4.os.IResultReceiver.b;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeInt(arg1);
                        arg1 = 0;
                        oA1 = null;
                        api.android.support.v4.os.IResultReceiver$b.b(o0, arg2, arg1);
                        oA1 = ((api.android.support.v4.os.IResultReceiver$a$a) self).c;
                        iA2 = 0;
                        arg2 = null;
                        i1 = 1;
                        ((api.android.os.IBinder) oA1).transact(i1, o0, arg2, i1);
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
