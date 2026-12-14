package androidx.media;

/** AudioManagerCompat.java */
public final class AudioManagerCompat {
    public static final int AUDIOFOCUS_GAIN = 1;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT = 2;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = 4;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = 3;
    private static final String TAG = "AudioManCompat";

    private AudioManagerCompat() {}

    public static int abandonAudioFocusRequest(android.media.AudioManager audioManager, androidx.media.AudioFocusRequestCompat audioFocusRequestCompat) {
        if (audioManager == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("AudioManager must not be null");
            throw illegalArgumentException;
        }
        if (audioFocusRequestCompat == null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("AudioFocusRequestCompat must not be null");
            throw illegalArgumentException2;
        }
        android.media.AudioFocusRequest audioFocusRequest = audioFocusRequestCompat.getAudioFocusRequest();
        return audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    public static int getStreamMaxVolume(android.media.AudioManager audioManager, int value) {
        return audioManager.getStreamMaxVolume(value);
    }

    public static int getStreamMinVolume(android.media.AudioManager audioManager, int value) {
        return audioManager.getStreamMinVolume(value);
    }

    public static int requestAudioFocus(android.media.AudioManager audioManager, androidx.media.AudioFocusRequestCompat audioFocusRequestCompat) {
        if (audioManager == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("AudioManager must not be null");
            throw illegalArgumentException;
        }
        if (audioFocusRequestCompat == null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("AudioFocusRequestCompat must not be null");
            throw illegalArgumentException2;
        }
        android.media.AudioFocusRequest audioFocusRequest = audioFocusRequestCompat.getAudioFocusRequest();
        return audioManager.requestAudioFocus(audioFocusRequest);
    }
}
