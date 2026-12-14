package lowered.android.support.v4.media.session;

/** android.support.v4.media.session.MediaControllerCompat$c */
public final class MediaControllerCompat$c {
    public int a;
    /** Landroidx/media/AudioAttributesCompat; */
    public Object b;
    public int c;
    public int d;
    public int e;

    /** <init>(IIIII)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.androidx.media.AudioAttributesCompat$Builder.$allocate();
        ((api.androidx.media.AudioAttributesCompat$Builder) o0).$init();
        oA2 = ((api.androidx.media.AudioAttributesCompat$Builder) o0).setLegacyStreamType(arg2);
        o2 = ((api.androidx.media.AudioAttributesCompat$Builder) oA2).build();
        o0 = self;
        i1 = arg1;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        ((api.android.support.v4.media.session.MediaControllerCompat$c) o0).$init(i1, o2, i3, i4, i5);
        return;
    }

    /** <init>(ILandroidx/media/AudioAttributesCompat;III)V */
    public static void initialize$2(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.media.session.MediaControllerCompat$c) self).a = arg1;
        ((api.android.support.v4.media.session.MediaControllerCompat$c) self).b = arg2;
        ((api.android.support.v4.media.session.MediaControllerCompat$c) self).c = arg3;
        ((api.android.support.v4.media.session.MediaControllerCompat$c) self).d = arg4;
        ((api.android.support.v4.media.session.MediaControllerCompat$c) self).e = arg5;
        return;
    }
}
