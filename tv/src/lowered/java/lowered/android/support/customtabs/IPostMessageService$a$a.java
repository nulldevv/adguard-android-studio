package lowered.android.support.customtabs;

/** IPostMessageService.java (android.support.customtabs.c$a$a) */
public final class IPostMessageService$a$a {
    /** Landroid/support/customtabs/c; */
    public static Object d;
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.customtabs.IPostMessageService$a$a) self).c = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.customtabs.IPostMessageService$a$a) self).c;
        return o0;
    }

    /** onMessageChannelReady(Landroid/support/customtabs/a;Landroid/os/Bundle;)V */
    public static void onMessageChannelReady(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o2 = "android.support.customtabs.IPostMessageService";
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
                        i2 = 0;
                        o2 = null;
                        if (arg2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i3 = 1;
                        ((api.android.os.Parcel) o0).writeInt(i3);
                        ((api.android.os.Bundle) arg2).writeToParcel(o0, i2);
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
                        o3 = ((api.android.support.customtabs.IPostMessageService$a$a) self).c;
                        i4 = 2;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o2 = api.android.support.customtabs.IPostMessageService$a.getDefaultImpl();
                        if (o2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = api.android.support.customtabs.IPostMessageService$a.getDefaultImpl();
                        ((api.android.support.customtabs.IPostMessageService) o2).onMessageChannelReady(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 12:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onPostMessage(Landroid/support/customtabs/a;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onPostMessage(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                        o2 = "android.support.customtabs.IPostMessageService";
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
                        o3 = ((api.android.support.customtabs.IPostMessageService$a$a) self).c;
                        i4 = 3;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o2 = api.android.support.customtabs.IPostMessageService$a.getDefaultImpl();
                        if (o2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = api.android.support.customtabs.IPostMessageService$a.getDefaultImpl();
                        ((api.android.support.customtabs.IPostMessageService) o2).onPostMessage(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 12:
                    try {
                        ((api.android.os.Parcel) o1).readException();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 14:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }
}
