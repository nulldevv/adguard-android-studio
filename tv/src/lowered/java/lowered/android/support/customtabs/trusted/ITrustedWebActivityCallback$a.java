package lowered.android.support.customtabs.trusted;

/** ITrustedWebActivityCallback.java (android.support.customtabs.trusted.a$a) */
public final class ITrustedWebActivityCallback$a {
    public static final String DESCRIPTOR = "android.support.customtabs.trusted.ITrustedWebActivityCallback";
    public static final int TRANSACTION_onExtraCallback = 2;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "android.support.customtabs.trusted.ITrustedWebActivityCallback";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroid/support/customtabs/trusted/a; */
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
                    o0 = "android.support.customtabs.trusted.ITrustedWebActivityCallback";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.support.customtabs.trusted.ITrustedWebActivityCallback ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.support.customtabs.trusted.ITrustedWebActivityCallback.class);
                    return o0;
                case 5:
                    o0 = api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a$a.$allocate();
                    ((api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getDefaultImpl()Landroid/support/customtabs/trusted/a; */
    public static Object getDefaultImpl() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a$a.d;
        return o0;
    }

    /** setDefaultImpl(Landroid/support/customtabs/trusted/a;)Z */
    public static int setDefaultImpl(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a$a.d;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    api.android.support.customtabs.trusted.ITrustedWebActivityCallback$a$a.d = arg1;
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
        Object o2 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    o2 = "android.support.customtabs.trusted.ITrustedWebActivityCallback";
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 0x5f4e5446;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 3:
                    ((api.android.os.Parcel) arg3).writeString(o2);
                    return i1;
                case 4:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.os.Bundle.class);
                    block = 7; continue;
                case 6:
                    iA2 = 0;
                    arg2 = null;
                case 7:
                    ((api.android.support.customtabs.trusted.ITrustedWebActivityCallback) self).onExtraCallback(oA1, arg2);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
            }
        }
    }
}
