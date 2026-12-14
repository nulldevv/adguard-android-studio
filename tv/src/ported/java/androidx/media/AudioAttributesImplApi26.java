package androidx.media;

/** AudioAttributesImplApi26.java */
public class AudioAttributesImplApi26 extends androidx.media.AudioAttributesImplApi21 {
    public AudioAttributesImplApi26() {
        super();
    }

    public AudioAttributesImplApi26(android.media.AudioAttributes audioAttributes) {
        super(audioAttributes, -1);
    }

    public int getVolumeControlStream() {
        android.media.AudioAttributes audioAttributes = this.mAudioAttributes;
        return audioAttributes.getVolumeControlStream();
    }
}
