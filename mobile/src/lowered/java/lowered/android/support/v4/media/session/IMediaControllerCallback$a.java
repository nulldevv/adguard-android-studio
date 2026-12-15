package lowered.android.support.v4.media.session;

/** IMediaControllerCallback.java (android.support.v4.media.session.a$a) */
public final class IMediaControllerCallback$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "android.support.v4.media.session.IMediaControllerCallback";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** n0(Landroid/os/IBinder;)Landroid/support/v4/media/session/a; */
    public static Object n0(Object arg1) throws Throwable {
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
                    o0 = "android.support.v4.media.session.IMediaControllerCallback";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.support.v4.media.session.IMediaControllerCallback ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.IMediaControllerCallback.class);
                    return o0;
                case 5:
                    o0 = api.android.support.v4.media.session.IMediaControllerCallback$a$a.$allocate();
                    ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** o0()Landroid/support/v4/media/session/a; */
    public static Object o0() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.IMediaControllerCallback$a$a.d;
        return o0;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        return self;
    }

    /** onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z */
    public static int onTransact(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x5f4e5446;
                    i1 = 1;
                    o2 = "android.support.v4.media.session.IMediaControllerCallback";
                    if (arg1 == i0) { block = 32; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i3 = 0;
                    o3 = null;
                    switch (arg1) {
                        case 1: block = 29; continue;
                        case 2: block = 28; continue;
                        case 3: block = 25; continue;
                        case 4: block = 22; continue;
                        case 5: block = 21; continue;
                        case 6: block = 18; continue;
                        case 7: block = 15; continue;
                        case 8: block = 12; continue;
                        case 9: block = 11; continue;
                        case 10: block = 8; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                        case 13: block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 3:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).t();
                    return i1;
                case 4:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).Y(arg1);
                    return i1;
                case 5:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).H(i0);
                    return i1;
                case 8:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    i0 = i1;
                case 10:
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).K(i0);
                    return i1;
                case 11:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).T(arg1);
                    return i1;
                case 12:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    oA1 = api.android.support.v4.media.session.ParcelableVolumeInfo.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.support.v4.media.session.ParcelableVolumeInfo.class);
                case 14:
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).m0(o3);
                    return i1;
                case 15:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    oA1 = api.android.os.Bundle.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 17:
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).u(o3);
                    return i1;
                case 18:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 20; continue; }
                case 19:
                    oA1 = api.android.text.TextUtils.CHAR_SEQUENCE_CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                case 20:
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).M(o3);
                    return i1;
                case 21:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = api.android.support.v4.media.session.MediaSessionCompat$QueueItem.CREATOR;
                    oA1 = ((api.android.os.Parcel) arg2).createTypedArrayList(oA1);
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).v(oA1);
                    return i1;
                case 22:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 24; continue; }
                case 23:
                    oA1 = api.android.support.v4.media.MediaMetadataCompat.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.support.v4.media.MediaMetadataCompat.class);
                case 24:
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).R(o3);
                    return i1;
                case 25:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 27; continue; }
                case 26:
                    oA1 = api.android.support.v4.media.session.PlaybackStateCompat.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.support.v4.media.session.PlaybackStateCompat.class);
                case 27:
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).j0(o3);
                    return i1;
                case 28:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).P();
                    return i1;
                case 29:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    iA3 = ((api.android.os.Parcel) arg2).readInt();
                    if (iA3 == 0) { block = 31; continue; }
                case 30:
                    arg3 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) arg3).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 31:
                    ((api.android.support.v4.media.session.IMediaControllerCallback) self).k0(oA1, o3);
                    return i1;
                case 32:
                    ((api.android.os.Parcel) arg3).writeString(o2);
                    return i1;
            }
        }
    }
}
