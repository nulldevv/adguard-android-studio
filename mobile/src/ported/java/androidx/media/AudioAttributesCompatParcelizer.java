package androidx.media;

/** AudioAttributesCompatParcelizer.java */
public class AudioAttributesCompatParcelizer {
    public AudioAttributesCompatParcelizer() {}

    public static androidx.media.AudioAttributesCompat read(androidx.versionedparcelable.VersionedParcel versionedParcel) {
        androidx.media.AudioAttributesCompat audioAttributesCompat = new androidx.media.AudioAttributesCompat();
        androidx.media.AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.mImpl;
        androidx.versionedparcelable.VersionedParcelable versionedParcelable = versionedParcel.readVersionedParcelable((androidx.versionedparcelable.VersionedParcelable) audioAttributesImpl, 1);
        androidx.media.AudioAttributesImpl audioAttributesImpl2 = (androidx.media.AudioAttributesImpl) versionedParcelable;
        audioAttributesCompat.mImpl = audioAttributesImpl2;
        return audioAttributesCompat;
    }

    public static void write(androidx.media.AudioAttributesCompat audioAttributesCompat, androidx.versionedparcelable.VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(false, false);
        androidx.media.AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.mImpl;
        versionedParcel.writeVersionedParcelable((androidx.versionedparcelable.VersionedParcelable) audioAttributesImpl, 1);
    }
}
