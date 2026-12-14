package lowered.android.support.v4.media;

/** android.support.v4.media.AudioAttributesImplBaseParcelizer */
public final class AudioAttributesImplBaseParcelizer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.media.AudioAttributesImplBaseParcelizer) self).$init();
        return;
    }

    /** read(Landroidx/versionedparcelable/VersionedParcel;)Landroidx/media/AudioAttributesImplBase; */
    public static Object read(Object arg1) throws Throwable {
        arg1 = api.androidx.media.AudioAttributesImplBaseParcelizer.read(arg1);
        return arg1;
    }

    /** write(Landroidx/media/AudioAttributesImplBase;Landroidx/versionedparcelable/VersionedParcel;)V */
    public static void write(Object arg1, Object arg2) throws Throwable {
        api.androidx.media.AudioAttributesImplBaseParcelizer.write(arg1, arg2);
        return;
    }
}
