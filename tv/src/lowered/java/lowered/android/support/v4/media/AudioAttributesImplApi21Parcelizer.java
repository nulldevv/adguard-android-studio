package lowered.android.support.v4.media;

/** android.support.v4.media.AudioAttributesImplApi21Parcelizer */
public final class AudioAttributesImplApi21Parcelizer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.media.AudioAttributesImplApi21Parcelizer) self).$init();
        return;
    }

    /** read(Landroidx/versionedparcelable/VersionedParcel;)Landroidx/media/AudioAttributesImplApi21; */
    public static Object read(Object arg1) throws Throwable {
        arg1 = api.androidx.media.AudioAttributesImplApi21Parcelizer.read(arg1);
        return arg1;
    }

    /** write(Landroidx/media/AudioAttributesImplApi21;Landroidx/versionedparcelable/VersionedParcel;)V */
    public static void write(Object arg1, Object arg2) throws Throwable {
        api.androidx.media.AudioAttributesImplApi21Parcelizer.write(arg1, arg2);
        return;
    }
}
