package androidx.media;

/** AudioAttributesImplBaseParcelizer.java */
public class AudioAttributesImplBaseParcelizer {
    public AudioAttributesImplBaseParcelizer() {}

    public static androidx.media.AudioAttributesImplBase read(androidx.versionedparcelable.VersionedParcel versionedParcel) {
        androidx.media.AudioAttributesImplBase audioAttributesImplBase = new androidx.media.AudioAttributesImplBase();
        int value = audioAttributesImplBase.mUsage;
        int value2 = versionedParcel.readInt(value, 1);
        audioAttributesImplBase.mUsage = value2;
        int value3 = audioAttributesImplBase.mContentType;
        int value4 = versionedParcel.readInt(value3, 2);
        audioAttributesImplBase.mContentType = value4;
        int value5 = audioAttributesImplBase.mFlags;
        int value6 = versionedParcel.readInt(value5, 3);
        audioAttributesImplBase.mFlags = value6;
        int value7 = audioAttributesImplBase.mLegacyStream;
        int value8 = versionedParcel.readInt(value7, 4);
        audioAttributesImplBase.mLegacyStream = value8;
        return audioAttributesImplBase;
    }

    public static void write(androidx.media.AudioAttributesImplBase audioAttributesImplBase, androidx.versionedparcelable.VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(false, false);
        int value = audioAttributesImplBase.mUsage;
        versionedParcel.writeInt(value, 1);
        int value2 = audioAttributesImplBase.mContentType;
        versionedParcel.writeInt(value2, 2);
        int value3 = audioAttributesImplBase.mFlags;
        versionedParcel.writeInt(value3, 3);
        int value4 = audioAttributesImplBase.mLegacyStream;
        versionedParcel.writeInt(value4, 4);
    }
}
