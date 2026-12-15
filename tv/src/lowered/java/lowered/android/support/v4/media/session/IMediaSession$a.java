package lowered.android.support.v4.media.session;

/** IMediaSession.java (android.support.v4.media.session.b$a) */
public final class IMediaSession$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.os.Binder) self).$init();
        o0 = "android.support.v4.media.session.IMediaSession";
        ((api.android.os.Binder) self).attachInterface(self, o0);
        return;
    }

    /** n0(Landroid/os/IBinder;)Landroid/support/v4/media/session/b; */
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
                    o0 = "android.support.v4.media.session.IMediaSession";
                    o0 = ((api.android.os.IBinder) arg1).queryLocalInterface(o0);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.support.v4.media.session.IMediaSession ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.IMediaSession.class);
                    return o0;
                case 5:
                    o0 = api.android.support.v4.media.session.IMediaSession$a$a.$allocate();
                    ((api.android.support.v4.media.session.IMediaSession$a$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** o0()Landroid/support/v4/media/session/b; */
    public static Object o0() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.IMediaSession$a$a.d;
        return o0;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        return self;
    }

    /** onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z */
    public static int onTransact(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x5f4e5446;
                    i1 = 1;
                    o2 = "android.support.v4.media.session.IMediaSession";
                    if (arg1 == i0) { block = 119; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i3 = 0;
                    o3 = null;
                    switch (arg1) {
                        case 1: block = 113; continue;
                        case 2: block = 110; continue;
                        case 3: block = 109; continue;
                        case 4: block = 108; continue;
                        case 5: block = 107; continue;
                        case 6: block = 106; continue;
                        case 7: block = 105; continue;
                        case 8: block = 101; continue;
                        case 9: block = 100; continue;
                        case 10: block = 96; continue;
                        case 11: block = 95; continue;
                        case 12: block = 94; continue;
                        case 13: block = 93; continue;
                        case 14: block = 90; continue;
                        case 15: block = 87; continue;
                        case 16: block = 81; continue;
                        case 17: block = 80; continue;
                        case 18: block = 79; continue;
                        case 19: block = 78; continue;
                        case 20: block = 77; continue;
                        case 21: block = 76; continue;
                        case 22: block = 75; continue;
                        case 23: block = 74; continue;
                        case 24: block = 73; continue;
                        case 25: block = 70; continue;
                        case 26: block = 67; continue;
                        case 27: block = 63; continue;
                        case 28: block = 59; continue;
                        case 29: block = 58; continue;
                        case 30: block = 54; continue;
                        case 31: block = 50; continue;
                        case 32: block = 49; continue;
                        case 33: block = 48; continue;
                        case 34: block = 45; continue;
                        case 35: block = 42; continue;
                        case 36: block = 36; continue;
                        case 37: block = 35; continue;
                        case 38: block = 34; continue;
                        case 39: block = 33; continue;
                        case 40: block = 30; continue;
                        case 41: block = 27; continue;
                        case 42: block = 24; continue;
                        case 43: block = 21; continue;
                        case 44: block = 20; continue;
                        case 45: block = 19; continue;
                        case 46: block = 16; continue;
                        case 47: block = 15; continue;
                        case 48: block = 14; continue;
                        case 49: block = 13; continue;
                        case 50: block = 9; continue;
                        case 51: block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.android.os.Binder) self).$parent$onTransact(arg1, arg2, arg3, arg4);
                    return arg1;
                case 3:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.android.support.v4.media.RatingCompat.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.android.support.v4.media.RatingCompat.class);
                    block = 6; continue;
                case 5:
                    oA1 = o3;
                case 6:
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 8:
                    ((api.android.support.v4.media.session.IMediaSession) self).M(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 9:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).x();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 11; continue; }
                case 10:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i1);
                    block = 12; continue;
                case 11:
                    ((api.android.os.Parcel) arg3).writeInt(i0);
                case 12:
                    return i1;
                case 13:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = Float.floatToRawIntBits(((api.android.os.Parcel) arg2).readFloat());
                    ((api.android.support.v4.media.session.IMediaSession) self).G(Float.intBitsToFloat(arg1));
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 14:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    ((api.android.support.v4.media.session.IMediaSession) self).i0(arg1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 15:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.support.v4.media.session.IMediaSession) self).T();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 16:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 18; continue; }
                case 17:
                    i0 = i1;
                case 18:
                    ((api.android.support.v4.media.session.IMediaSession) self).Q(i0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 19:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.support.v4.media.session.IMediaSession) self).V();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 20:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    ((api.android.support.v4.media.session.IMediaSession) self).U(arg1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 21:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 23; continue; }
                case 22:
                    oA1 = api.android.support.v4.media.MediaDescriptionCompat.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.support.v4.media.MediaDescriptionCompat.class);
                case 23:
                    ((api.android.support.v4.media.session.IMediaSession) self).j(o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 24:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 26; continue; }
                case 25:
                    oA1 = api.android.support.v4.media.MediaDescriptionCompat.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.support.v4.media.MediaDescriptionCompat.class);
                case 26:
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    ((api.android.support.v4.media.session.IMediaSession) self).O(o3, arg1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 27:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 29; continue; }
                case 28:
                    oA1 = api.android.support.v4.media.MediaDescriptionCompat.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.support.v4.media.MediaDescriptionCompat.class);
                case 29:
                    ((api.android.support.v4.media.session.IMediaSession) self).l(o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 30:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 32; continue; }
                case 31:
                    i0 = i1;
                case 32:
                    ((api.android.support.v4.media.session.IMediaSession) self).f0(i0);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 33:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    ((api.android.support.v4.media.session.IMediaSession) self).b0(arg1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 34:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.support.v4.media.session.IMediaSession) self).e();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 35:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.support.v4.media.session.IMediaSession) self).d0();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 36:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 38; continue; }
                case 37:
                    oA1 = api.android.net.Uri.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.android.net.Uri.class);
                    block = 39; continue;
                case 38:
                    oA1 = o3;
                case 39:
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 41; continue; }
                case 40:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 41:
                    ((api.android.support.v4.media.session.IMediaSession) self).i(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 42:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 44; continue; }
                case 43:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 44:
                    ((api.android.support.v4.media.session.IMediaSession) self).p(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 45:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 47; continue; }
                case 46:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 47:
                    ((api.android.support.v4.media.session.IMediaSession) self).w(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 48:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaSession) self).q();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 49:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.support.v4.media.session.IMediaSession) self).n();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 50:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).getExtras();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 52; continue; }
                case 51:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    ((api.android.os.Bundle) oA1).writeToParcel(arg3, i1);
                    block = 53; continue;
                case 52:
                    ((api.android.os.Parcel) arg3).writeInt(i0);
                case 53:
                    return i1;
                case 54:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).u();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 56; continue; }
                case 55:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    api.android.text.TextUtils.writeToParcel(oA1, arg3, i1);
                    block = 57; continue;
                case 56:
                    ((api.android.os.Parcel) arg3).writeInt(i0);
                case 57:
                    return i1;
                case 58:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).a0();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeTypedList(oA1);
                    return i1;
                case 59:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).S();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 61; continue; }
                case 60:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    ((api.android.support.v4.media.session.PlaybackStateCompat) oA1).writeToParcel(arg3, i1);
                    block = 62; continue;
                case 61:
                    ((api.android.os.Parcel) arg3).writeInt(i0);
                case 62:
                    return i1;
                case 63:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).getMetadata();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 65; continue; }
                case 64:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    ((api.android.support.v4.media.MediaMetadataCompat) oA1).writeToParcel(arg3, i1);
                    block = 66; continue;
                case 65:
                    ((api.android.os.Parcel) arg3).writeInt(i0);
                case 66:
                    return i1;
                case 67:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 69; continue; }
                case 68:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 69:
                    ((api.android.support.v4.media.session.IMediaSession) self).b(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 70:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 72; continue; }
                case 71:
                    oA1 = api.android.support.v4.media.RatingCompat.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.support.v4.media.RatingCompat.class);
                case 72:
                    ((api.android.support.v4.media.session.IMediaSession) self).f(o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 73:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    lA1 = ((api.android.os.Parcel) arg2).readLong();
                    ((api.android.support.v4.media.session.IMediaSession) self).E(lA1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 74:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaSession) self).c0();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 75:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaSession) self).B();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 76:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaSession) self).previous();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 77:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaSession) self).next();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 78:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaSession) self).stop();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 79:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaSession) self).a();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 80:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    lA1 = ((api.android.os.Parcel) arg2).readLong();
                    ((api.android.support.v4.media.session.IMediaSession) self).e0(lA1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 81:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 83; continue; }
                case 82:
                    oA1 = api.android.net.Uri.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.android.net.Uri.class);
                    block = 84; continue;
                case 83:
                    oA1 = o3;
                case 84:
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 86; continue; }
                case 85:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 86:
                    ((api.android.support.v4.media.session.IMediaSession) self).D(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 87:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 89; continue; }
                case 88:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 89:
                    ((api.android.support.v4.media.session.IMediaSession) self).A(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 90:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 92; continue; }
                case 91:
                    oA4 = api.android.os.Bundle.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                case 92:
                    ((api.android.support.v4.media.session.IMediaSession) self).z(oA1, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 93:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    ((api.android.support.v4.media.session.IMediaSession) self).Y();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 94:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    arg2 = ((api.android.os.Parcel) arg2).readString();
                    ((api.android.support.v4.media.session.IMediaSession) self).h(arg1, arg4, arg2);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 95:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    arg2 = ((api.android.os.Parcel) arg2).readString();
                    ((api.android.support.v4.media.session.IMediaSession) self).L(arg1, arg4, arg2);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 96:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).g0();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 98; continue; }
                case 97:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    ((api.android.support.v4.media.session.ParcelableVolumeInfo) oA1).writeToParcel(arg3, i1);
                    block = 99; continue;
                case 98:
                    ((api.android.os.Parcel) arg3).writeInt(i0);
                case 99:
                    return i1;
                case 100:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    lA1 = ((api.android.support.v4.media.session.IMediaSession) self).getFlags();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeLong(lA1);
                    return i1;
                case 101:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).m();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    if (oA1 == null) { block = 103; continue; }
                case 102:
                    ((api.android.os.Parcel) arg3).writeInt(i1);
                    ((api.android.app.PendingIntent) oA1).writeToParcel(arg3, i1);
                    block = 104; continue;
                case 103:
                    ((api.android.os.Parcel) arg3).writeInt(i0);
                case 104:
                    return i1;
                case 105:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).getTag();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeString(oA1);
                    return i1;
                case 106:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.support.v4.media.session.IMediaSession) self).getPackageName();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeString(oA1);
                    return i1;
                case 107:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.support.v4.media.session.IMediaSession) self).k();
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 108:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.v4.media.session.IMediaControllerCallback$a.n0(oA1);
                    ((api.android.support.v4.media.session.IMediaSession) self).y(oA1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 109:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readStrongBinder();
                    oA1 = api.android.support.v4.media.session.IMediaControllerCallback$a.n0(oA1);
                    ((api.android.support.v4.media.session.IMediaSession) self).c(oA1);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 110:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    arg1 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg1 == 0) { block = 112; continue; }
                case 111:
                    oA1 = api.android.view.KeyEvent.CREATOR;
                    oA1 = ((api.android.os.Parcelable$Creator) oA1).createFromParcel(arg2);
                    o3 = oA1;
                    o3 = bridge.Runtime.cast(o3, api.android.view.KeyEvent.class);
                case 112:
                    arg1 = ((api.android.support.v4.media.session.IMediaSession) self).H(o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    ((api.android.os.Parcel) arg3).writeInt(arg1);
                    return i1;
                case 113:
                    ((api.android.os.Parcel) arg2).enforceInterface(o2);
                    oA1 = ((api.android.os.Parcel) arg2).readString();
                    arg4 = ((api.android.os.Parcel) arg2).readInt();
                    if (arg4 == 0) { block = 115; continue; }
                case 114:
                    oA4 = api.android.os.Bundle.CREATOR;
                    oA4 = ((api.android.os.Parcelable$Creator) oA4).createFromParcel(arg2);
                    oA4 = bridge.Runtime.cast(oA4, api.android.os.Bundle.class);
                    block = 116; continue;
                case 115:
                    oA4 = o3;
                case 116:
                    i0 = ((api.android.os.Parcel) arg2).readInt();
                    if (i0 == 0) { block = 118; continue; }
                case 117:
                    o0 = api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper.CREATOR;
                    arg2 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg2);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper.class);
                case 118:
                    ((api.android.support.v4.media.session.IMediaSession) self).Z(oA1, oA4, o3);
                    ((api.android.os.Parcel) arg3).writeNoException();
                    return i1;
                case 119:
                    ((api.android.os.Parcel) arg3).writeString(o2);
                    return i1;
            }
        }
    }
}
