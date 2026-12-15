package lowered.android.support.customtabs.trusted;

/** ITrustedWebActivityService.java (android.support.customtabs.trusted.b$a) */
public final class ITrustedWebActivityService$a {
    public static final String DESCRIPTOR = "android.support.customtabs.trusted.ITrustedWebActivityService";
    public static final int TRANSACTION_areNotificationsEnabled = 6;
    public static final int TRANSACTION_cancelNotification = 3;
    public static final int TRANSACTION_extraCommand = 9;
    public static final int TRANSACTION_getActiveNotifications = 5;
    public static final int TRANSACTION_getSmallIconBitmap = 7;
    public static final int TRANSACTION_getSmallIconId = 4;
    public static final int TRANSACTION_notifyNotificationWithChannel = 2;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "android.support.customtabs.trusted.ITrustedWebActivityService";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroid/support/customtabs/trusted/b; */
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
                    o0 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.support.customtabs.trusted.ITrustedWebActivityService ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.support.customtabs.trusted.ITrustedWebActivityService.class);
                    return o0;
                case 5:
                    o0 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a.$allocate();
                    ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getDefaultImpl()Landroid/support/customtabs/trusted/b; */
    public static Object getDefaultImpl() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a.d;
        return o0;
    }

    /** setDefaultImpl(Landroid/support/customtabs/trusted/b;)Z */
    public static int setDefaultImpl(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a.d;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a.d = arg1;
                    iA0 = 1;
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "setDefaultImpl() called twice";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        return self;
    }

    /** onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z */
    public static int onTransact(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 9;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o4 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                    if (arg1 == i0) { block = 29; continue; }
                case 1:
                    i0 = 0x5f4e5446;
                    if (arg1 == i0) { block = 28; continue; }
                case 2:
                    switch (arg1) {
                        case 2: block = 22; continue;
                        case 3: block = 19; continue;
                        case 4: block = 18; continue;
                        case 5: block = 14; continue;
                        case 6: block = 8; continue;
                        case 7: block = 4; continue;
                    }
                case 3:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 4:
                    ((api.android.os.Parcel) arg2).enforceInterface(o4);
                    oA1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) self).getSmallIconBitmap();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.os.Parcel) arg3).writeInt(i3);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i3);
                    block = 7; continue;
                case 6:
                    ((api.android.os.Parcel) arg3).writeInt(i2);
                case 7:
                    return i3;
                case 8:
                    ((api.android.os.Parcel) arg2).enforceInterface(o4);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    oA1 = api.android.os.Bundle.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o1 = oA1;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                case 10:
                    oA1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) self).areNotificationsEnabled(o1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 12; continue; }
                case 11:
                    ((api.android.os.Parcel) arg3).writeInt(i3);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i3);
                    block = 13; continue;
                case 12:
                    ((api.android.os.Parcel) arg3).writeInt(i2);
                case 13:
                    return i3;
                case 14:
                    ((api.android.os.Parcel) arg2).enforceInterface(o4);
                    oA1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) self).getActiveNotifications();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 16; continue; }
                case 15:
                    ((api.android.os.Parcel) arg3).writeInt(i3);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i3);
                    block = 17; continue;
                case 16:
                    ((api.android.os.Parcel) arg3).writeInt(i2);
                case 17:
                    return i3;
                case 18:
                    ((api.android.os.Parcel) arg2).enforceInterface(o4);
                    arg1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) self).getSmallIconId();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i3;
                case 19:
                    ((api.android.os.Parcel) arg2).enforceInterface(o4);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 21; continue; }
                case 20:
                    oA1 = api.android.os.Bundle.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o1 = oA1;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                case 21:
                    ((api.android.support.customtabs.trusted.ITrustedWebActivityService) self).cancelNotification(o1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i3;
                case 22:
                    ((api.android.os.Parcel) arg2).enforceInterface(o4);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 24; continue; }
                case 23:
                    oA1 = api.android.os.Bundle.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o1 = oA1;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                case 24:
                    oA1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) self).notifyNotificationWithChannel(o1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 26; continue; }
                case 25:
                    ((api.android.os.Parcel) arg3).writeInt(i3);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i3);
                    block = 27; continue;
                case 26:
                    ((api.android.os.Parcel) arg3).writeInt(i2);
                case 27:
                    return i3;
                case 28:
                    ((api.android.os.Parcel) arg3).writeString(o4);
                    return i3;
                case 29:
                    ((api.android.os.Parcel) arg2).enforceInterface(o4);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 31; continue; }
                case 30:
                    oA4 = api.android.os.Bundle.CREATOR;
                    oA4 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o1 = oA4;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                case 31:
                    arg2 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) self).extraCommand(oA1, o1, arg2);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 33; continue; }
                case 32:
                    ((api.android.os.Parcel) arg3).writeInt(i3);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i3);
                    block = 34; continue;
                case 33:
                    ((api.android.os.Parcel) arg3).writeInt(i2);
                case 34:
                    return i3;
            }
        }
    }
}
