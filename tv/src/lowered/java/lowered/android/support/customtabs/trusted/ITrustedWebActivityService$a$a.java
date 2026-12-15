package lowered.android.support.customtabs.trusted;

/** ITrustedWebActivityService.java (android.support.customtabs.trusted.b$a$a) */
public final class ITrustedWebActivityService$a$a {
    /** Landroid/support/customtabs/trusted/b; */
    public static Object d;
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c = arg1;
        return;
    }

    /** areNotificationsEnabled(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object areNotificationsEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        i2 = 0;
                        o2 = null;
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        ((api.android.os.Parcel) o0).writeInt(i3);
                        ((api.android.os.Bundle) arg1).writeToParcel(o0, i2);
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
                        ((api.android.os.Parcel) o0).writeInt(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o3 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c;
                        i4 = 6;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        arg1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) o2).areNotificationsEnabled(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return arg1;
                case 9:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                        if (iA1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        arg1 = api.android.os.Bundle.CREATOR;
                        arg1 = ((api.android.os.Parcelable$Creator) arg1).createFromParcel(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                case 13:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return arg1;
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
        o0 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c;
        return o0;
    }

    /** cancelNotification(Landroid/os/Bundle;)V */
    public static void cancelNotification(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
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
                        o2 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        i2 = 0;
                        o2 = null;
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        ((api.android.os.Parcel) o0).writeInt(i3);
                        ((api.android.os.Bundle) arg1).writeToParcel(o0, i2);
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
                        ((api.android.os.Parcel) o0).writeInt(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o3 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c;
                        i4 = 3;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        ((api.android.support.customtabs.trusted.ITrustedWebActivityService) o2).cancelNotification(arg1);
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

    /** extraCommand(Ljava/lang/String;Landroid/os/Bundle;Landroid/os/IBinder;)Landroid/os/Bundle; */
    public static Object extraCommand(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        ((api.android.os.Parcel) o0).writeString(arg1);
                        i2 = 0;
                        o2 = null;
                        if (arg2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        ((api.android.os.Parcel) o0).writeInt(i3);
                        ((api.android.os.Bundle) arg2).writeToParcel(o0, i2);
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
                        ((api.android.os.Parcel) o0).writeInt(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.android.os.Parcel) o0).writeStrongBinder(arg3);
                        o3 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c;
                        i4 = 9;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        arg1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) o2).extraCommand(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return arg1;
                case 9:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                        if (iA1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        arg1 = api.android.os.Bundle.CREATOR;
                        arg1 = ((api.android.os.Parcelable$Creator) arg1).createFromParcel(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                case 13:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return arg1;
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getActiveNotifications()Landroid/os/Bundle; */
    public static Object getActiveNotifications(Object self) throws Throwable {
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
                        o2 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        o2 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c;
                        i3 = 5;
                        i4 = 0;
                        o4 = null;
                        i2 = ((api.android.os.IBinder) o2).transact(i3, o0, o1, i4);
                        if (i2 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        o2 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) o2).getActiveNotifications();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return o2;
                case 5:
                    o2 = caughtError;
                    block = 11; continue;
                case 6:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        i2 = ((api.android.os.Parcel) o1).readInt();
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.os.Bundle.CREATOR;
                        o2 = ((api.android.os.Parcelable$Creator) o2).createFromParcel(o1);
                        o2 = bridge.Runtime.cast(o2, api.android.os.Bundle.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                case 10:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return o2;
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) o2;
            }
        }
    }

    /** getSmallIconBitmap()Landroid/os/Bundle; */
    public static Object getSmallIconBitmap(Object self) throws Throwable {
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
                        o2 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        o2 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c;
                        i3 = 7;
                        i4 = 0;
                        o4 = null;
                        i2 = ((api.android.os.IBinder) o2).transact(i3, o0, o1, i4);
                        if (i2 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        o2 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) o2).getSmallIconBitmap();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return o2;
                case 5:
                    o2 = caughtError;
                    block = 11; continue;
                case 6:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        i2 = ((api.android.os.Parcel) o1).readInt();
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.os.Bundle.CREATOR;
                        o2 = ((api.android.os.Parcelable$Creator) o2).createFromParcel(o1);
                        o2 = bridge.Runtime.cast(o2, api.android.os.Bundle.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                case 10:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return o2;
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) o2;
            }
        }
    }

    /** getSmallIconId()I */
    public static int getSmallIconId(Object self) throws Throwable {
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
                        o2 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        o2 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c;
                        i3 = 4;
                        i4 = 0;
                        o4 = null;
                        i2 = ((api.android.os.IBinder) o2).transact(i3, o0, o1, i4);
                        if (i2 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        i2 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) o2).getSmallIconId();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 5:
                    o2 = caughtError;
                    block = 8; continue;
                case 6:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        i2 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 8:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) o2;
            }
        }
    }

    /** notifyNotificationWithChannel(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object notifyNotificationWithChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "android.support.customtabs.trusted.ITrustedWebActivityService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        i2 = 0;
                        o2 = null;
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        ((api.android.os.Parcel) o0).writeInt(i3);
                        ((api.android.os.Bundle) arg1).writeToParcel(o0, i2);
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
                        ((api.android.os.Parcel) o0).writeInt(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o3 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService$a$a) self).c;
                        i4 = 2;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityService$a.getDefaultImpl();
                        arg1 = ((api.android.support.customtabs.trusted.ITrustedWebActivityService) o2).notifyNotificationWithChannel(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return arg1;
                case 9:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                        if (iA1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        arg1 = api.android.os.Bundle.CREATOR;
                        arg1 = ((api.android.os.Parcelable$Creator) arg1).createFromParcel(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                case 13:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return arg1;
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }
}
