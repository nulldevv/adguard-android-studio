package lowered.android.support.customtabs;

/** ICustomTabsCallback.java (android.support.customtabs.a$a) */
public final class ICustomTabsCallback$a {
    public static final String DESCRIPTOR = "android.support.customtabs.ICustomTabsCallback";
    public static final int TRANSACTION_extraCallback = 3;
    public static final int TRANSACTION_extraCallbackWithResult = 7;
    public static final int TRANSACTION_onMessageChannelReady = 4;
    public static final int TRANSACTION_onNavigationEvent = 2;
    public static final int TRANSACTION_onPostMessage = 5;
    public static final int TRANSACTION_onRelationshipValidationResult = 6;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "android.support.customtabs.ICustomTabsCallback";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroid/support/customtabs/a; */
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
                    o0 = "android.support.customtabs.ICustomTabsCallback";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.support.customtabs.ICustomTabsCallback ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.support.customtabs.ICustomTabsCallback.class);
                    return o0;
                case 5:
                    o0 = api.android.support.customtabs.ICustomTabsCallback$a$a.$allocate();
                    ((api.android.support.customtabs.ICustomTabsCallback$a$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getDefaultImpl()Landroid/support/customtabs/a; */
    public static Object getDefaultImpl() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.customtabs.ICustomTabsCallback$a$a.d;
        return o0;
    }

    /** setDefaultImpl(Landroid/support/customtabs/a;)Z */
    public static int setDefaultImpl(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.customtabs.ICustomTabsCallback$a$a.d;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    api.android.support.customtabs.ICustomTabsCallback$a$a.d = arg1;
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
        Object o0 = null, o2 = null, o3 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x5f4e5446;
                    i1 = 1;
                    o2 = "android.support.customtabs.ICustomTabsCallback";
                    if (arg1 == i0) { block = 29; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i3 = 0;
                    o3 = null;
                    switch (arg1) {
                        case 2: block = 26; continue;
                        case 3: block = 23; continue;
                        case 4: block = 20; continue;
                        case 5: block = 17; continue;
                        case 6: block = 9; continue;
                        case 7: block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 3:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 5:
                    oA1 = ((api.android.support.customtabs.ICustomTabsCallback) self).extraCallbackWithResult(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i1);
                    block = 8; continue;
                case 7:
                    ((api.android.os.Parcel) arg3).writeInt(i0);
                case 8:
                    return i1;
                case 9:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 11; continue; }
                case 10:
                    oA4 = api.android.net.Uri.CREATOR;
                    oA4 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    oA4 = bridge.Runtime.cast(oA4, api.android.net.Uri.class);
                    block = 12; continue;
                case 11:
                    oA4 = o3;
                case 12:
                    i2 = ((api.android.os.Parcel) arg2).readInt();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    i0 = i1;
                case 14:
                    i2 = ((api.android.os.Parcel) arg2).readInt();
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o2 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) o2).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 16:
                    ((api.android.support.customtabs.ICustomTabsCallback) self).onRelationshipValidationResult(arg1, oA4, i0, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 17:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 19; continue; }
                case 18:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 19:
                    ((api.android.support.customtabs.ICustomTabsCallback) self).onPostMessage(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 20:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 22; continue; }
                case 21:
                    oA1 = api.android.os.Bundle.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 22:
                    ((api.android.support.customtabs.ICustomTabsCallback) self).onMessageChannelReady(o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 23:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 25; continue; }
                case 24:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 25:
                    ((api.android.support.customtabs.ICustomTabsCallback) self).extraCallback(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 26:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 28; continue; }
                case 27:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 28:
                    ((api.android.support.customtabs.ICustomTabsCallback) self).onNavigationEvent(arg1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 29:
                    ((api.android.os.Parcel) arg3).writeString(o2);
                    return i1;
            }
        }
    }
}
