package lowered.android.support.v4.media;

/** android.support.v4.media.MediaDescriptionCompat$a */
public final class MediaDescriptionCompat$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/os/Parcel;)Landroid/support/v4/media/MediaDescriptionCompat; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.media.MediaDescription.CREATOR;
        arg1 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg1);
        arg1 = api.android.support.v4.media.MediaDescriptionCompat.a(arg1);
        return arg1;
    }

    /** b(I)[Landroid/support/v4/media/MediaDescriptionCompat; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new api.android.support.v4.media.MediaDescriptionCompat[arg1];
        return oA1;
    }

    /** createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
    public static Object createFromParcel(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.support.v4.media.MediaDescriptionCompat$a) self).a(arg1);
        return arg1;
    }

    /** newArray(I)[Ljava/lang/Object; */
    public static Object newArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.android.support.v4.media.MediaDescriptionCompat$a) self).b(arg1);
        return oA1;
    }
}
