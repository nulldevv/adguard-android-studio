package androidx.media;

/** AudioAttributesImplApi21Parcelizer.java */
public class AudioAttributesImplApi21Parcelizer {
    public AudioAttributesImplApi21Parcelizer() {}

    public static androidx.media.AudioAttributesImplApi21 read(androidx.versionedparcelable.VersionedParcel versionedParcel) {
        androidx.media.AudioAttributesImplApi21 audioAttributesImplApi21 = new androidx.media.AudioAttributesImplApi21();
        android.media.AudioAttributes audioAttributes = audioAttributesImplApi21.mAudioAttributes;
        android.os.Parcelable parcelable = versionedParcel.readParcelable((android.os.Parcelable) audioAttributes, 1);
        android.media.AudioAttributes audioAttributes2 = (android.media.AudioAttributes) parcelable;
        audioAttributesImplApi21.mAudioAttributes = audioAttributes2;
        int value = audioAttributesImplApi21.mLegacyStreamType;
        int value2 = versionedParcel.readInt(value, 2);
        audioAttributesImplApi21.mLegacyStreamType = value2;
        return audioAttributesImplApi21;
    }

    public static void write(androidx.media.AudioAttributesImplApi21 audioAttributesImplApi21, androidx.versionedparcelable.VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(false, false);
        android.media.AudioAttributes audioAttributes = audioAttributesImplApi21.mAudioAttributes;
        versionedParcel.writeParcelable((android.os.Parcelable) audioAttributes, 1);
        int value = audioAttributesImplApi21.mLegacyStreamType;
        versionedParcel.writeInt(value, 2);
    }
}
