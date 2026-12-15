package lowered.android.support.v4.app;

/** INotificationSideChannel.java (android.support.v4.app.a$a) */
public final class INotificationSideChannel$a {
    public static final int TRANSACTION_cancel = 2;
    public static final int TRANSACTION_cancelAll = 3;
    public static final int TRANSACTION_notify = 1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = api.android.support.v4.app.INotificationSideChannel.a;
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroid/support/v4/app/a; */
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
                    o0 = api.android.support.v4.app.INotificationSideChannel.a;
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.support.v4.app.INotificationSideChannel ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.app.INotificationSideChannel.class);
                    return o0;
                case 5:
                    o0 = api.android.support.v4.app.INotificationSideChannel$a$a.$allocate();
                    ((api.android.support.v4.app.INotificationSideChannel$a$a) o0).$init(arg1);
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
        Object o0 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.v4.app.INotificationSideChannel.a;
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
                    if (arg1 == i1) { block = 11; continue; }
                case 6:
                    i0 = 2;
                    if (arg1 == i0) { block = 10; continue; }
                case 7:
                    i0 = 3;
                    if (arg1 == i0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 9:
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    ((api.android.support.v4.app.INotificationSideChannel) self).cancelAll(oA1);
                    block = 12; continue;
                case 10:
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    iA3 = ((api.android.os.Parcel) arg2).readInt();
                    arg2 = ((api.android.os.Parcel) arg2).readString();
                    ((api.android.support.v4.app.INotificationSideChannel) self).cancel(oA1, iA3, arg2);
                    block = 12; continue;
                case 11:
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    iA3 = ((api.android.os.Parcel) arg2).readInt();
                    oA4 = ((api.android.os.Parcel) arg2).readString();
                    o0 = api.android.app.Notification.CREATOR;
                    arg2 = api.android.support.v4.app.INotificationSideChannel$b.a(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.android.app.Notification.class);
                    ((api.android.support.v4.app.INotificationSideChannel) self).$notify(oA1, iA3, oA4, arg2);
                case 12:
                    return i1;
            }
        }
    }
}
