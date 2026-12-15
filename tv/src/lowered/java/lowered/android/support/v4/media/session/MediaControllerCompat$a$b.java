package lowered.android.support.v4.media.session;

/** MediaControllerCompat.java (android.support.v4.media.session.MediaControllerCompat$a$b) */
public final class MediaControllerCompat$a$b {
    /** Ljava/lang/ref/WeakReference; */
    public Object c;

    /** <init>(Landroid/support/v4/media/session/MediaControllerCompat$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.support.v4.media.session.IMediaControllerCallback$a) self).$init();
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c = o0;
        return;
    }

    /** F(Z)V */
    public static void F(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 11;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i2, oA1, o1);
                case 2:
                    return;
            }
        }
    }

    /** I(Z)V */
    public static void I(Object self, int arg1) throws Throwable {
        return;
    }

    /** K(Ljava/lang/CharSequence;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    i2 = 0;
                    o2 = null;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i1, arg1, o2);
                case 2:
                    return;
            }
        }
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i1, o2, o2);
                case 2:
                    return;
            }
        }
    }

    /** P(Landroid/support/v4/media/MediaMetadataCompat;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i1, arg1, o2);
                case 2:
                    return;
            }
        }
    }

    /** R(I)V */
    public static void R(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 9;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i2, oA1, o1);
                case 2:
                    return;
            }
        }
    }

    /** X(I)V */
    public static void X(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 12;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i2, oA1, o1);
                case 2:
                    return;
            }
        }
    }

    /** j0(Landroid/support/v4/media/session/PlaybackStateCompat;)V */
    public static void j0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i1, arg1, o2);
                case 2:
                    return;
            }
        }
    }

    /** k0(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void k0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i1, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** m0(Landroid/support/v4/media/session/ParcelableVolumeInfo;)V */
    public static void m0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o8 = api.android.support.v4.media.session.MediaControllerCompat$c.$allocate();
                    i3 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) arg1).e;
                    i4 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) arg1).i;
                    i5 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) arg1).j;
                    i6 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) arg1).k;
                    i7 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) arg1).l;
                    o2 = o8;
                    ((api.android.support.v4.media.session.MediaControllerCompat$c) o2).$init(i3, i4, i5, i6, i7);
                    block = 4; continue;
                case 3:
                    o8 = o1;
                case 4:
                    iA1 = 4;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(iA1, o8, o1);
                case 5:
                    return;
            }
        }
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 13;
                    i2 = 0;
                    o2 = null;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i1, o2, o2);
                case 2:
                    return;
            }
        }
    }

    /** s(Landroid/os/Bundle;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    i2 = 0;
                    o2 = null;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i1, arg1, o2);
                case 2:
                    return;
            }
        }
    }

    /** t(Ljava/util/List;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.MediaControllerCompat$a$b) self).c;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.session.MediaControllerCompat$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    i2 = 0;
                    o2 = null;
                    ((api.android.support.v4.media.session.MediaControllerCompat$a) o0).i(i1, arg1, o2);
                case 2:
                    return;
            }
        }
    }
}
