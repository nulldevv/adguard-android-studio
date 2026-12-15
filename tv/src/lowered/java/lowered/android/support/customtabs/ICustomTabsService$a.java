package lowered.android.support.customtabs;

/** ICustomTabsService.java (android.support.customtabs.b$a) */
public final class ICustomTabsService$a {
    public static final String DESCRIPTOR = "android.support.customtabs.ICustomTabsService";
    public static final int TRANSACTION_extraCommand = 5;
    public static final int TRANSACTION_mayLaunchUrl = 4;
    public static final int TRANSACTION_newSession = 3;
    public static final int TRANSACTION_newSessionWithExtras = 10;
    public static final int TRANSACTION_postMessage = 8;
    public static final int TRANSACTION_receiveFile = 12;
    public static final int TRANSACTION_requestPostMessageChannel = 7;
    public static final int TRANSACTION_requestPostMessageChannelWithExtras = 11;
    public static final int TRANSACTION_updateVisuals = 6;
    public static final int TRANSACTION_validateRelationship = 9;
    public static final int TRANSACTION_warmup = 2;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "android.support.customtabs.ICustomTabsService";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** asInterface(Landroid/os/IBinder;)Landroid/support/customtabs/b; */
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
                    o0 = "android.support.customtabs.ICustomTabsService";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.support.customtabs.ICustomTabsService ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.support.customtabs.ICustomTabsService.class);
                    return o0;
                case 5:
                    o0 = api.android.support.customtabs.ICustomTabsService$a$a.$allocate();
                    ((api.android.support.customtabs.ICustomTabsService$a$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getDefaultImpl()Landroid/support/customtabs/b; */
    public static Object getDefaultImpl() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.customtabs.ICustomTabsService$a$a.d;
        return o0;
    }

    /** setDefaultImpl(Landroid/support/customtabs/b;)Z */
    public static int setDefaultImpl(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.customtabs.ICustomTabsService$a$a.d;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    api.android.support.customtabs.ICustomTabsService$a$a.d = arg1;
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
        Object o0 = null, o2 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x5f4e5446;
                    i1 = 1;
                    o2 = "android.support.customtabs.ICustomTabsService";
                    if (arg1 == i0) { block = 47; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    switch (arg1) {
                        case 2: block = 46; continue;
                        case 3: block = 45; continue;
                        case 4: block = 39; continue;
                        case 5: block = 33; continue;
                        case 6: block = 30; continue;
                        case 7: block = 27; continue;
                        case 8: block = 24; continue;
                        case 9: block = 18; continue;
                        case 10: block = 15; continue;
                        case 11: block = 9; continue;
                        case 12: block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 3:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    oA4 = api.android.net.Uri.CREATOR;
                    oA4 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    oA4 = bridge.Runtime.cast(oA4, api.android.net.Uri.class);
                    block = 6; continue;
                case 5:
                    oA4 = o0;
                case 6:
                    i2 = ((api.android.os.Parcel) arg2).readInt();
                    i3 = ((api.android.os.Parcel) arg2).readInt();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                case 8:
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).receiveFile(oA1, oA4, i2, o0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 9:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 11; continue; }
                case 10:
                    oA4 = api.android.net.Uri.CREATOR;
                    oA4 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    oA4 = bridge.Runtime.cast(oA4, api.android.net.Uri.class);
                    block = 12; continue;
                case 11:
                    oA4 = o0;
                case 12:
                    i2 = ((api.android.os.Parcel) arg2).readInt();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                case 14:
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).requestPostMessageChannelWithExtras(oA1, oA4, o0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 15:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 17; continue; }
                case 16:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                case 17:
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).newSessionWithExtras(oA1, o0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 18:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    i2 = ((api.android.os.Parcel) arg2).readInt();
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    o2 = api.android.net.Uri.CREATOR;
                    o2 = ((api.android.os.Parcelable$Creator) o2).createFromParcel(arg2);
                    o2 = bridge.Runtime.cast(o2, api.android.net.Uri.class);
                    block = 21; continue;
                case 20:
                    o2 = o0;
                case 21:
                    i3 = ((api.android.os.Parcel) arg2).readInt();
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    o0 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                case 23:
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).validateRelationship(oA1, arg4, o2, o0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 24:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    oA4 = ((api.android.os.Parcel) arg2).readString();
                    i2 = ((api.android.os.Parcel) arg2).readInt();
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                case 26:
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).postMessage(oA1, oA4, o0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 27:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 29; continue; }
                case 28:
                    oA4 = api.android.net.Uri.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.net.Uri.class);
                case 29:
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).requestPostMessageChannel(oA1, o0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 30:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 32; continue; }
                case 31:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                case 32:
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).updateVisuals(oA1, o0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 33:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 35; continue; }
                case 34:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                case 35:
                    oA1 = ((api.android.support.customtabs.ICustomTabsService) self).extraCommand(oA1, o0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 37; continue; }
                case 36:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i1);
                    block = 38; continue;
                case 37:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                case 38:
                    return i1;
                case 39:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 41; continue; }
                case 40:
                    oA4 = api.android.net.Uri.CREATOR;
                    oA4 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    oA4 = bridge.Runtime.cast(oA4, api.android.net.Uri.class);
                    block = 42; continue;
                case 41:
                    oA4 = o0;
                case 42:
                    i2 = ((api.android.os.Parcel) arg2).readInt();
                    if (i2 == 0) { block = 44; continue; }
                case 43:
                    o0 = api.android.os.Bundle.CREATOR;
                    o0 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg2);
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
                case 44:
                    o2 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcel) arg2).createTypedArrayList(o2);
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).mayLaunchUrl(oA1, oA4, o0, arg2);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 45:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.customtabs.ICustomTabsCallback$a.asInterface(oA1);
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).newSession(oA1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 46:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    lA1 = ((api.android.os.Parcel) arg2).readLong();
                    arg1 = ((api.android.support.customtabs.ICustomTabsService) self).warmup(lA1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 47:
                    ((api.android.os.Parcel) arg3).writeString(o2);
                    return i1;
            }
        }
    }
}
