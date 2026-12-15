package lowered.android.support.v4.app;

/** INotificationSideChannel.java (android.support.v4.app.a$a$a) */
public final class INotificationSideChannel$a$a {
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.app.INotificationSideChannel$a$a) self).c = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.app.INotificationSideChannel$a$a) self).c;
        return o0;
    }

    /** cancel(Ljava/lang/String;ILjava/lang/String;)V */
    public static void cancel(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.android.support.v4.app.INotificationSideChannel.a;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeString(arg1);
                        ((api.android.os.Parcel) o0).writeInt(arg2);
                        ((api.android.os.Parcel) o0).writeString(arg3);
                        arg1 = ((api.android.support.v4.app.INotificationSideChannel$a$a) self).c;
                        arg2 = 0;
                        oA2 = null;
                        iA3 = 1;
                        i1 = 2;
                        ((api.android.os.IBinder) arg1).transact(i1, o0, oA2, iA3);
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

    /** cancelAll(Ljava/lang/String;)V */
    public static void cancelAll(Object self, Object arg1) throws Throwable {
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
                        o1 = api.android.support.v4.app.INotificationSideChannel.a;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeString(arg1);
                        arg1 = ((api.android.support.v4.app.INotificationSideChannel$a$a) self).c;
                        i1 = 0;
                        o1 = null;
                        i2 = 1;
                        i3 = 3;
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

    /** notify(Ljava/lang/String;ILjava/lang/String;Landroid/app/Notification;)V */
    public static void $notify(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = api.android.support.v4.app.INotificationSideChannel.a;
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        ((api.android.os.Parcel) o0).writeString(arg1);
                        ((api.android.os.Parcel) o0).writeInt(arg2);
                        ((api.android.os.Parcel) o0).writeString(arg3);
                        iA1 = 0;
                        arg1 = null;
                        api.android.support.v4.app.INotificationSideChannel$b.b(o0, arg4, iA1);
                        arg1 = ((api.android.support.v4.app.INotificationSideChannel$a$a) self).c;
                        arg2 = 0;
                        oA2 = null;
                        iA3 = 1;
                        ((api.android.os.IBinder) arg1).transact(iA3, o0, oA2, iA3);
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
