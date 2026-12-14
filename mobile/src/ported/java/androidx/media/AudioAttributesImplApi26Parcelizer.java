package androidx.media;

/** AudioAttributesImplApi26Parcelizer.java */
public class AudioAttributesImplApi26Parcelizer {
    public AudioAttributesImplApi26Parcelizer() {}

    public static androidx.media.AudioAttributesImplApi26 read(androidx.versionedparcelable.VersionedParcel versionedParcel) {
        androidx.media.AudioAttributesImplApi26 audioAttributesImplApi26 = new androidx.media.AudioAttributesImplApi26();
        android.media.AudioAttributes audioAttributes = ((androidx.media.AudioAttributesImplApi21) audioAttributesImplApi26).mAudioAttributes;
        android.os.Parcelable parcelable = versionedParcel.readParcelable((android.os.Parcelable) audioAttributes, 1);
        android.media.AudioAttributes audioAttributes2 = (android.media.AudioAttributes) parcelable;
        ((androidx.media.AudioAttributesImplApi21) audioAttributesImplApi26).mAudioAttributes = audioAttributes2;
        int value = ((androidx.media.AudioAttributesImplApi21) audioAttributesImplApi26).mLegacyStreamType;
        int value2 = versionedParcel.readInt(value, 2);
        ((androidx.media.AudioAttributesImplApi21) audioAttributesImplApi26).mLegacyStreamType = value2;
        return audioAttributesImplApi26;
    }

    public static void write(androidx.media.AudioAttributesImplApi26 audioAttributesImplApi26, androidx.versionedparcelable.VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(false, false);
        android.media.AudioAttributes audioAttributes = ((androidx.media.AudioAttributesImplApi21) audioAttributesImplApi26).mAudioAttributes;
        versionedParcel.writeParcelable((android.os.Parcelable) audioAttributes, 1);
        int value = ((androidx.media.AudioAttributesImplApi21) audioAttributesImplApi26).mLegacyStreamType;
        versionedParcel.writeInt(value, 2);
    }
}
