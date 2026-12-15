package lowered.com.adguard.kit.integration;

/** Megazord.java (com.adguard.kit.integration.Megazord$a$a) */
public final class Megazord$a$a {
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.kit.integration.Megazord$a$a) self).c = arg1;
        return;
    }

    /** J(B)Landroid/os/Bundle; */
    public static Object J(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "com.adguard.kit.integration.Megazord";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        ((api.android.os.Parcel) o0).writeByte(arg1);
                        oA1 = ((api.com.adguard.kit.integration.Megazord$a$a) self).c;
                        i2 = 4;
                        i3 = 0;
                        o3 = null;
                        ((api.android.os.IBinder) oA1).transact(i2, o0, o1, i3);
                        ((api.android.os.Parcel) o1).readException();
                        oA1 = api.android.os.Bundle.CREATOR;
                        oA1 = api.com.adguard.kit.integration.Megazord$b.a(o1, oA1);
                        oA1 = bridge.Runtime.cast(oA1, api.android.os.Bundle.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return oA1;
                case 3:
                    oA1 = caughtError;
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) oA1;
            }
        }
    }

    /** W(Lcom/adguard/kit/integration/c;)Z */
    public static int W(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "com.adguard.kit.integration.Megazord";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg1);
                        arg1 = ((api.com.adguard.kit.integration.Megazord$a$a) self).c;
                        i2 = 0;
                        o2 = null;
                        i3 = 1;
                        ((api.android.os.IBinder) arg1).transact(i3, o0, o1, i2);
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    i2 = i3;
                case 4:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i2;
                case 5:
                    arg1 = caughtError;
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.kit.integration.Megazord$a$a) self).c;
        return o0;
    }

    /** d(Lcom/adguard/kit/integration/c;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                    o1 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o2 = "com.adguard.kit.integration.Megazord";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o2);
                        ((api.android.os.Parcel) o0).writeStrongInterface(arg1);
                        arg1 = ((api.com.adguard.kit.integration.Megazord$a$a) self).c;
                        i2 = 2;
                        i3 = 0;
                        o3 = null;
                        ((api.android.os.IBinder) arg1).transact(i2, o0, o1, i3);
                        ((api.android.os.Parcel) o1).readException();
                        iA1 = ((api.android.os.Parcel) o1).readInt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    i3 = 1;
                case 4:
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    return i3;
                case 5:
                    arg1 = caughtError;
                    ((api.android.os.Parcel) o1).recycle();
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }
}
