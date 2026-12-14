package lowered.android.support.v4.media;

/** android.support.v4.media.AudioAttributesCompatParcelizer */
public final class AudioAttributesCompatParcelizer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.media.AudioAttributesCompatParcelizer) self).$init();
        return;
    }

    /** read(Landroidx/versionedparcelable/VersionedParcel;)Landroidx/media/AudioAttributesCompat; */
    public static Object read(Object arg1) throws Throwable {
        arg1 = api.androidx.media.AudioAttributesCompatParcelizer.read(arg1);
        return arg1;
    }

    /** write(Landroidx/media/AudioAttributesCompat;Landroidx/versionedparcelable/VersionedParcel;)V */
    public static void write(Object arg1, Object arg2) throws Throwable {
        api.androidx.media.AudioAttributesCompatParcelizer.write(arg1, arg2);
        return;
    }
}
