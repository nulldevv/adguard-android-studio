package lowered.android.support.v4.media.session;

/** IMediaControllerCallback.java (android.support.v4.media.session.a$a$a) */
public final class IMediaControllerCallback$a$a {
    /** Landroid/support/v4/media/session/a; */
    public static Object d;
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) self).c = arg1;
        return;
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = "android.support.v4.media.session.IMediaControllerCallback";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        o1 = ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) self).c;
                        i2 = 0;
                        o2 = null;
                        i3 = 1;
                        i4 = 2;
                        i1 = ((api.android.os.IBinder) o1).transact(i4, o0, o2, i3);
                        if (i1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = api.android.support.v4.media.session.IMediaControllerCallback$a.o0();
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = api.android.support.v4.media.session.IMediaControllerCallback$a.o0();
                        ((api.android.support.v4.media.session.IMediaControllerCallback) o1).P();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 7:
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) o1;
            }
        }
    }

    /** R(Landroid/support/v4/media/MediaMetadataCompat;)V */
    public static void R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = "android.support.v4.media.session.IMediaControllerCallback";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        i1 = 0;
                        o1 = null;
                        i2 = 1;
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.support.v4.media.MediaMetadataCompat) arg1).writeToParcel(o0, i1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) self).c;
                        i3 = 4;
                        i4 = 0;
                        o4 = null;
                        i1 = ((api.android.os.IBinder) o1).transact(i3, o0, o4, i2);
                        if (i1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = api.android.support.v4.media.session.IMediaControllerCallback$a.o0();
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.android.support.v4.media.session.IMediaControllerCallback$a.o0();
                        ((api.android.support.v4.media.session.IMediaControllerCallback) o1).R(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 9:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 10:
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) self).c;
        return o0;
    }

    /** j0(Landroid/support/v4/media/session/PlaybackStateCompat;)V */
    public static void j0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = "android.support.v4.media.session.IMediaControllerCallback";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        i1 = 0;
                        o1 = null;
                        i2 = 1;
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.support.v4.media.session.PlaybackStateCompat) arg1).writeToParcel(o0, i1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) self).c;
                        i3 = 3;
                        i4 = 0;
                        o4 = null;
                        i1 = ((api.android.os.IBinder) o1).transact(i3, o0, o4, i2);
                        if (i1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = api.android.support.v4.media.session.IMediaControllerCallback$a.o0();
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.android.support.v4.media.session.IMediaControllerCallback$a.o0();
                        ((api.android.support.v4.media.session.IMediaControllerCallback) o1).j0(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 9:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 10:
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** m0(Landroid/support/v4/media/session/ParcelableVolumeInfo;)V */
    public static void m0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Parcel.obtain();
                case 1:
                    try {
                        o1 = "android.support.v4.media.session.IMediaControllerCallback";
                        ((api.android.os.Parcel) o0).writeInterfaceToken(o1);
                        i1 = 0;
                        o1 = null;
                        i2 = 1;
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i2);
                        ((api.android.support.v4.media.session.ParcelableVolumeInfo) arg1).writeToParcel(o0, i1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.android.os.Parcel) o0).writeInt(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) self).c;
                        i3 = 8;
                        i4 = 0;
                        o4 = null;
                        i1 = ((api.android.os.IBinder) o1).transact(i3, o0, o4, i2);
                        if (i1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = api.android.support.v4.media.session.IMediaControllerCallback$a.o0();
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = api.android.support.v4.media.session.IMediaControllerCallback$a.o0();
                        ((api.android.support.v4.media.session.IMediaControllerCallback) o1).m0(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 9:
                    ((api.android.os.Parcel) o0).recycle();
                    return;
                case 10:
                    ((api.android.os.Parcel) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }
}
