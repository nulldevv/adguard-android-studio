package lowered.android.support.v4.media.session;

/** IMediaSession.java (android.support.v4.media.session.b$a$a) */
public final class IMediaSession$a$a {
    /** Landroid/support/v4/media/session/b; */
    public static Object d;
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.media.session.IMediaSession$a$a) self).c = arg1;
        return;
    }

    /** H(Landroid/view/KeyEvent;)Z */
    public static int H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "android.support.v4.media.session.IMediaSession";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.view.KeyEvent) arg1).writeToParcel(o0, i3);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.android.support.v4.media.session.IMediaSession$a$a) self).c;
                        i5 = 2;
                        i4 = ((api.android.os.IBinder) o4).transact(i5, o0, o1, i3);
                        if (i4 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o4 = api.android.support.v4.media.session.IMediaSession$a.o0();
                        if (o4 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.v4.media.session.IMediaSession$a.o0();
                        iA1 = ((api.android.support.v4.media.session.IMediaSession) o2).H(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 9:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i2 = i3;
                case 13:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.IMediaSession$a$a) self).c;
        return o0;
    }

    /** c(Landroid/support/v4/media/session/a;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "android.support.v4.media.session.IMediaSession";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.android.os.IInterface) arg1).asBinder();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.os.Parcel) o0).writeStrongBinder(o2);
                        o2 = ((api.android.support.v4.media.session.IMediaSession$a$a) self).c;
                        i3 = 3;
                        i4 = 0;
                        o4 = null;
                        i2 = ((api.android.os.IBinder) o2).transact(i3, o0, o1, i4);
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = api.android.support.v4.media.session.IMediaSession$a.o0();
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.v4.media.session.IMediaSession$a.o0();
                        ((api.android.support.v4.media.session.IMediaSession) o2).c(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 9:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }
}
