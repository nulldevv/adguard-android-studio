package lowered.android.support.v4.media.session;

/** android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a */
public final class MediaSessionCompat$ResultReceiverWrapper$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/os/Parcel;)Landroid/support/v4/media/session/MediaSessionCompat$ResultReceiverWrapper; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper.$allocate();
        ((api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper) o0).$init(arg1);
        return o0;
    }

    /** b(I)[Landroid/support/v4/media/session/MediaSessionCompat$ResultReceiverWrapper; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper[arg1];
        return oA1;
    }

    /** createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
    public static Object createFromParcel(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a) self).a(arg1);
        return arg1;
    }

    /** newArray(I)[Ljava/lang/Object; */
    public static Object newArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a) self).b(arg1);
        return oA1;
    }
}
