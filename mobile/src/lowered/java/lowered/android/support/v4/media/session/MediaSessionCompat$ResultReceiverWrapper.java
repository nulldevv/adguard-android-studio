package lowered.android.support.v4.media.session;

/** android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper */
public final class MediaSessionCompat$ResultReceiverWrapper {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Landroid/os/ResultReceiver; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a.$allocate();
        ((api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a) o0).$init();
        api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.ResultReceiver.CREATOR;
        arg1 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.os.ResultReceiver.class);
        ((api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper) self).e = arg1;
        return;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper) self).e;
        ((api.android.os.ResultReceiver) o0).writeToParcel(arg1, arg2);
        return;
    }
}
