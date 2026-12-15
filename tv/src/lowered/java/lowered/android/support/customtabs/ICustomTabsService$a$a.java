package lowered.android.support.customtabs;

/** ICustomTabsService.java (android.support.customtabs.b$a$a) */
public final class ICustomTabsService$a$a {
    /** Landroid/support/customtabs/b; */
    public static Object d;
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.customtabs.ICustomTabsService$a$a) self).c = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
        return o0;
    }

    /** extraCommand(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object extraCommand(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        o3 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i4 = 5;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        arg1 = ((api.android.support.customtabs.ICustomTabsService) o2).extraCommand(arg1, arg2);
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

    /** mayLaunchUrl(Landroid/support/customtabs/a;Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/List;)Z */
    public static int mayLaunchUrl(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 20; continue;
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
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (arg2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Parcelable) arg2).writeToParcel(o0, i3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        if (arg3 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Bundle) arg3).writeToParcel(o0, i3);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        ((api.android.os.Parcel) o0).writeTypedList(arg4);
                        o4 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i5 = 4;
                        i4 = ((api.android.os.IBinder) o4).transact(i5, o0, o1, i3);
                        if (i4 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o4 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o4 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).mayLaunchUrl(arg1, arg2, arg3, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 15:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i2 = i3;
                case 19:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 20:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** newSession(Landroid/support/customtabs/a;)Z */
    public static int newSession(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 13; continue;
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
                        o2 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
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
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).newSession(arg1);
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
                    i4 = 1;
                case 12:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i4;
                case 13:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** newSessionWithExtras(Landroid/support/customtabs/a;Landroid/os/Bundle;)Z */
    public static int newSessionWithExtras(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 17; continue;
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
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (arg2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Bundle) arg2).writeToParcel(o0, i3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i5 = 10;
                        i4 = ((api.android.os.IBinder) o4).transact(i5, o0, o1, i3);
                        if (i4 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o4 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o4 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).newSessionWithExtras(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 12:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i2 = i3;
                case 16:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 17:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** postMessage(Landroid/support/customtabs/a;Ljava/lang/String;Landroid/os/Bundle;)I */
    public static int postMessage(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 14; continue;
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
                        ((api.android.os.Parcel) o0).writeString(arg2);
                        i2 = 0;
                        o2 = null;
                        if (arg3 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i3 = 1;
                        ((api.android.os.Parcel) o0).writeInt(i3);
                        ((api.android.os.Bundle) arg3).writeToParcel(o0, i2);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o3 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i4 = 8;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).postMessage(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 12:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** receiveFile(Landroid/support/customtabs/a;Landroid/net/Uri;ILandroid/os/Bundle;)Z */
    public static int receiveFile(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 20; continue;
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
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (arg2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Parcelable) arg2).writeToParcel(o0, i3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(arg3);
                        if (arg4 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Bundle) arg4).writeToParcel(o0, i3);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i5 = 12;
                        i4 = ((api.android.os.IBinder) o4).transact(i5, o0, o1, i3);
                        if (i4 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o4 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o4 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).receiveFile(arg1, arg2, arg3, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 15:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i2 = i3;
                case 19:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 20:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** requestPostMessageChannel(Landroid/support/customtabs/a;Landroid/net/Uri;)Z */
    public static int requestPostMessageChannel(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 17; continue;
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
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (arg2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Parcelable) arg2).writeToParcel(o0, i3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i5 = 7;
                        i4 = ((api.android.os.IBinder) o4).transact(i5, o0, o1, i3);
                        if (i4 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o4 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o4 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).requestPostMessageChannel(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 12:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i2 = i3;
                case 16:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 17:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** requestPostMessageChannelWithExtras(Landroid/support/customtabs/a;Landroid/net/Uri;Landroid/os/Bundle;)Z */
    public static int requestPostMessageChannelWithExtras(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 20; continue;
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
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (arg2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Parcelable) arg2).writeToParcel(o0, i3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        if (arg3 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Bundle) arg3).writeToParcel(o0, i3);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i5 = 11;
                        i4 = ((api.android.os.IBinder) o4).transact(i5, o0, o1, i3);
                        if (i4 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o4 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o4 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).requestPostMessageChannelWithExtras(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 15:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i2 = i3;
                case 19:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 20:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** updateVisuals(Landroid/support/customtabs/a;Landroid/os/Bundle;)Z */
    public static int updateVisuals(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 17; continue;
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
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (arg2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Bundle) arg2).writeToParcel(o0, i3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i5 = 6;
                        i4 = ((api.android.os.IBinder) o4).transact(i5, o0, o1, i3);
                        if (i4 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o4 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o4 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).updateVisuals(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 12:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i2 = i3;
                case 16:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 17:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** validateRelationship(Landroid/support/customtabs/a;ILandroid/net/Uri;Landroid/os/Bundle;)Z */
    public static int validateRelationship(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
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
                        o2 = "android.support.customtabs.ICustomTabsService";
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
                        block = 20; continue;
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
                        ((api.android.os.Parcel) o0).writeInt(arg2);
                        i2 = 1;
                        i3 = 0;
                        o3 = null;
                        if (arg3 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Parcelable) arg3).writeToParcel(o0, i3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        if (arg4 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.os.Bundle) arg4).writeToParcel(o0, i3);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i5 = 9;
                        i4 = ((api.android.os.IBinder) o4).transact(i5, o0, o1, i3);
                        if (i4 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o4 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o4 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).validateRelationship(arg1, arg2, arg3, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 15:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i2 = i3;
                case 19:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 20:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** warmup(J)Z */
    public static int warmup(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null;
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
                        o2 = "android.support.customtabs.ICustomTabsService";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        ((api.android.os.Parcel) o0).writeLong(arg1);
                        o2 = ((api.android.support.customtabs.ICustomTabsService$a$a) self).c;
                        i3 = 2;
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
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = api.android.support.customtabs.ICustomTabsService$a.getDefaultImpl();
                        iA1 = ((api.android.support.customtabs.ICustomTabsService) o2).warmup(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return iA1;
                case 5:
                    oA1 = caughtError;
                    block = 10; continue;
                case 6:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    i4 = 1;
                case 9:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i4;
                case 10:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) oA1;
            }
        }
    }
}
