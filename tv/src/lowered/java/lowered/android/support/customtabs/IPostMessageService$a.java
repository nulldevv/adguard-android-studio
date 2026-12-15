package lowered.android.support.customtabs;

/** IPostMessageService.java (android.support.customtabs.c$a) */
public final class IPostMessageService$a {
    public static final String DESCRIPTOR = "android.support.customtabs.IPostMessageService";
    public static final int TRANSACTION_onMessageChannelReady = 2;
    public static final int TRANSACTION_onPostMessage = 3;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "android.support.customtabs.IPostMessageService";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroid/support/customtabs/c; */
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
                    o0 = "android.support.customtabs.IPostMessageService";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.support.customtabs.IPostMessageService ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.support.customtabs.IPostMessageService.class);
                    return o0;
                case 5:
                    o0 = api.android.support.customtabs.IPostMessageService$a$a.$allocate();
                    ((api.android.support.customtabs.IPostMessageService$a$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getDefaultImpl()Landroid/support/customtabs/c; */
    public static Object getDefaultImpl() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.customtabs.IPostMessageService$a$a.d;
        return o0;
    }

    /** setDefaultImpl(Landroid/support/customtabs/c;)Z */
    public static int setDefaultImpl(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.customtabs.IPostMessageService$a$a.d;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    api.android.support.customtabs.IPostMessageService$a$a.d = arg1;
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
        Object o0 = null, o1 = null, o3 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o3 = "android.support.customtabs.IPostMessageService";
                    if (arg1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 3;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 0x5f4e5446;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 4:
                    ((api.android.os.Parcel) arg3).writeString(o3);
                    return i2;
                case 5:
                    ((api.android.os.Parcel) arg2).enforceInterface(o3);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    oA4 = ((api.android.os.Parcel) arg2).readString();
                    i0 = ((api.android.os.Parcel) arg2).readInt();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg2);
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                case 7:
                    ((api.android.support.customtabs.IPostMessageService) self).onPostMessage(oA1, oA4, o1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i2;
                case 8:
                    ((api.android.os.Parcel) arg2).enforceInterface(o3);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 10; continue; }
                case 9:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                case 10:
                    ((api.android.support.customtabs.IPostMessageService) self).onMessageChannelReady(oA1, o1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i2;
            }
        }
    }
}
