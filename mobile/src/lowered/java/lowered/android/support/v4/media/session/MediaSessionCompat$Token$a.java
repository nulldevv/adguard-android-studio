package lowered.android.support.v4.media.session;

/** android.support.v4.media.session.MediaSessionCompat$Token$a */
public final class MediaSessionCompat$Token$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/os/Parcel;)Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.os.Parcel) arg1).readParcelable(o0);
        o0 = api.android.support.v4.media.session.MediaSessionCompat$Token.$allocate();
        ((api.android.support.v4.media.session.MediaSessionCompat$Token) o0).$init(arg1);
        return o0;
    }

    /** b(I)[Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new api.android.support.v4.media.session.MediaSessionCompat$Token[arg1];
        return oA1;
    }

    /** createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
    public static Object createFromParcel(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token$a) self).a(arg1);
        return arg1;
    }

    /** newArray(I)[Ljava/lang/Object; */
    public static Object newArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.android.support.v4.media.session.MediaSessionCompat$Token$a) self).b(arg1);
        return oA1;
    }
}
