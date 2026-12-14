package androidx.media;

/** AudioFocusRequestCompat.java */
public final class AudioFocusRequestCompat$Builder {
    private androidx.media.AudioAttributesCompat mAudioAttributesCompat;
    private android.os.Handler mFocusChangeHandler;
    private int mFocusGain;
    private android.media.AudioManager.OnAudioFocusChangeListener mOnAudioFocusChangeListener;
    private boolean mPauseOnDuck;

    public AudioFocusRequestCompat$Builder(int value) {
        androidx.media.AudioAttributesCompat audioAttributesCompat = androidx.media.AudioFocusRequestCompat.FOCUS_DEFAULT_ATTR;
        this.mAudioAttributesCompat = audioAttributesCompat;
        this.setFocusGain(value);
    }

    public AudioFocusRequestCompat$Builder(androidx.media.AudioFocusRequestCompat audioFocusRequestCompat) {
        androidx.media.AudioAttributesCompat audioAttributesCompat = androidx.media.AudioFocusRequestCompat.FOCUS_DEFAULT_ATTR;
        this.mAudioAttributesCompat = audioAttributesCompat;
        if (audioFocusRequestCompat == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("AudioFocusRequestCompat to copy must not be null");
            throw illegalArgumentException;
        }
        int value = audioFocusRequestCompat.getFocusGain();
        this.mFocusGain = value;
        android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = audioFocusRequestCompat.getOnAudioFocusChangeListener();
        this.mOnAudioFocusChangeListener = onAudioFocusChangeListener;
        android.os.Handler handler = audioFocusRequestCompat.getFocusChangeHandler();
        this.mFocusChangeHandler = handler;
        androidx.media.AudioAttributesCompat audioAttributesCompat2 = audioFocusRequestCompat.getAudioAttributesCompat();
        this.mAudioAttributesCompat = audioAttributesCompat2;
        boolean flag = audioFocusRequestCompat.willPauseWhenDucked();
        this.mPauseOnDuck = flag;
    }

    private static boolean isValidFocusGain(int value) {
        if (value == 1) {
            return true;
        }
        if (value == 2) {
            return true;
        }
        if (value == 3) {
            return true;
        }
        if (value == 4) {
            return true;
        }
        return false;
    }

    public androidx.media.AudioFocusRequestCompat build() {
        android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.mOnAudioFocusChangeListener;
        if (onAudioFocusChangeListener == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Can\'t build an AudioFocusRequestCompat instance without a listener");
            throw illegalStateException;
        }
        int value = this.mFocusGain;
        android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener2 = this.mOnAudioFocusChangeListener;
        android.os.Handler handler = this.mFocusChangeHandler;
        androidx.media.AudioAttributesCompat audioAttributesCompat = this.mAudioAttributesCompat;
        boolean flag = this.mPauseOnDuck;
        androidx.media.AudioFocusRequestCompat audioFocusRequestCompat = new androidx.media.AudioFocusRequestCompat(value, onAudioFocusChangeListener2, handler, audioAttributesCompat, flag);
        return audioFocusRequestCompat;
    }

    public androidx.media.AudioFocusRequestCompat$Builder setAudioAttributes(androidx.media.AudioAttributesCompat audioAttributesCompat) {
        if (audioAttributesCompat == null) {
            NullPointerException nullPointerException = new NullPointerException("Illegal null AudioAttributes");
            throw nullPointerException;
        }
        this.mAudioAttributesCompat = audioAttributesCompat;
        return this;
    }

    public androidx.media.AudioFocusRequestCompat$Builder setFocusGain(int value) {
        boolean flag = androidx.media.AudioFocusRequestCompat$Builder.isValidFocusGain(value);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Illegal audio focus gain type ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        this.mFocusGain = value;
        return this;
    }

    public androidx.media.AudioFocusRequestCompat$Builder setOnAudioFocusChangeListener(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        return this.setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler);
    }

    public androidx.media.AudioFocusRequestCompat$Builder setOnAudioFocusChangeListener(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.os.Handler handler) {
        if (onAudioFocusChangeListener == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("OnAudioFocusChangeListener must not be null");
            throw illegalArgumentException;
        }
        if (handler == null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Handler must not be null");
            throw illegalArgumentException2;
        }
        this.mOnAudioFocusChangeListener = onAudioFocusChangeListener;
        this.mFocusChangeHandler = handler;
        return this;
    }

    public androidx.media.AudioFocusRequestCompat$Builder setWillPauseWhenDucked(boolean flag) {
        this.mPauseOnDuck = flag;
        return this;
    }
}
