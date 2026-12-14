package androidx.media;

/** AudioAttributesImplApi21.java */
public class AudioAttributesImplApi21 implements androidx.media.AudioAttributesImpl {
    public android.media.AudioAttributes mAudioAttributes;
    public int mLegacyStreamType;

    public AudioAttributesImplApi21() {
        this.mLegacyStreamType = -1;
    }

    public AudioAttributesImplApi21(android.media.AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    public AudioAttributesImplApi21(android.media.AudioAttributes audioAttributes, int value) {
        this.mAudioAttributes = audioAttributes;
        this.mLegacyStreamType = value;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.media.AudioAttributesImplApi21;
        if (flag) {
            androidx.media.AudioAttributesImplApi21 audioAttributesImplApi21 = (androidx.media.AudioAttributesImplApi21) object;
            android.media.AudioAttributes audioAttributes = this.mAudioAttributes;
            android.media.AudioAttributes audioAttributes2 = audioAttributesImplApi21.mAudioAttributes;
            return audioAttributes.equals((Object) audioAttributes2);
        }
        return false;
    }

    public Object getAudioAttributes() {
        android.media.AudioAttributes audioAttributes = this.mAudioAttributes;
        return audioAttributes;
    }

    public int getContentType() {
        android.media.AudioAttributes audioAttributes = this.mAudioAttributes;
        return audioAttributes.getContentType();
    }

    public int getFlags() {
        android.media.AudioAttributes audioAttributes = this.mAudioAttributes;
        return audioAttributes.getFlags();
    }

    public int getLegacyStreamType() {
        int value = this.mLegacyStreamType;
        if (value == -1) {
            int value2 = this.getFlags();
            int value3 = this.getUsage();
            return androidx.media.AudioAttributesCompat.toVolumeStreamType(false, value2, value3);
        }
        return value;
    }

    public int getRawLegacyStreamType() {
        return this.mLegacyStreamType;
    }

    public int getUsage() {
        android.media.AudioAttributes audioAttributes = this.mAudioAttributes;
        return audioAttributes.getUsage();
    }

    public int getVolumeControlStream() {
        int value = this.getFlags();
        int value2 = this.getUsage();
        return androidx.media.AudioAttributesCompat.toVolumeStreamType(true, value, value2);
    }

    public int hashCode() {
        android.media.AudioAttributes audioAttributes = this.mAudioAttributes;
        return audioAttributes.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AudioAttributesCompat: audioattributes=");
        android.media.AudioAttributes audioAttributes = this.mAudioAttributes;
        stringBuilder.append((Object) audioAttributes);
        return stringBuilder.toString();
    }
}
