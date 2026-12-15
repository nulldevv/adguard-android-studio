package lowered.android.support.customtabs.trusted;

/** ITrustedWebActivityCallback.java (android.support.customtabs.trusted.a$a$a) */
public final class ITrustedWebActivityCallback$a$a {
    /** Landroid/support/customtabs/trusted/a; */
    public static Object d;
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a$a) self).c = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a$a) self).c;
        return o0;
    }

    /** onExtraCallback(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onExtraCallback(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o2 = "android.support.customtabs.trusted.ITrustedWebActivityCallback";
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
                        o3 = ((api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a$a) self).c;
                        i4 = 2;
                        i2 = ((api.android.os.IBinder) o3).transact(i4, o0, o1, i2);
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a.getDefaultImpl();
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a.getDefaultImpl();
                        ((api.android.support.customtabs.trusted.ITrustedWebActivityCallback) o2).onExtraCallback(arg1, arg2);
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
