package androidx.media;

/** AudioFocusRequestCompat.java */
public class AudioFocusRequestCompat {
    static final androidx.media.AudioAttributesCompat FOCUS_DEFAULT_ATTR;
    private final androidx.media.AudioAttributesCompat mAudioAttributesCompat;
    private final android.os.Handler mFocusChangeHandler;
    private final int mFocusGain;
    private final Object mFrameworkAudioFocusRequest;
    private final android.media.AudioManager.OnAudioFocusChangeListener mOnAudioFocusChangeListener;
    private final boolean mPauseOnDuck;

    static {
        androidx.media.AudioAttributesCompat$Builder builder = new androidx.media.AudioAttributesCompat$Builder();
        androidx.media.AudioAttributesCompat$Builder builder2 = builder.setUsage(1);
        androidx.media.AudioAttributesCompat audioAttributesCompat = builder2.build();
        FOCUS_DEFAULT_ATTR = audioAttributesCompat;
    }

    public AudioFocusRequestCompat(int value, android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.os.Handler handler, androidx.media.AudioAttributesCompat audioAttributesCompat, boolean flag) {
        this.mFocusGain = value;
        this.mFocusChangeHandler = handler;
        this.mAudioAttributesCompat = audioAttributesCompat;
        this.mPauseOnDuck = flag;
        this.mOnAudioFocusChangeListener = onAudioFocusChangeListener;
        android.media.AudioFocusRequest.Builder builder = new android.media.AudioFocusRequest.Builder(value);
        android.media.AudioAttributes audioAttributes = this.getAudioAttributes();
        android.media.AudioFocusRequest.Builder builder2 = builder.setAudioAttributes(audioAttributes);
        android.media.AudioFocusRequest.Builder builder3 = builder2.setWillPauseWhenDucked(flag);
        android.media.AudioFocusRequest.Builder builder4 = builder3.setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler);
        android.media.AudioFocusRequest audioFocusRequest = builder4.build();
        this.mFrameworkAudioFocusRequest = audioFocusRequest;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.media.AudioFocusRequestCompat;
            if (flag) {
                androidx.media.AudioFocusRequestCompat audioFocusRequestCompat = (androidx.media.AudioFocusRequestCompat) object;
                int value = this.mFocusGain;
                int value2 = audioFocusRequestCompat.mFocusGain;
                if (value != value2) {
                    return false;
                }
                boolean flag2 = this.mPauseOnDuck;
                boolean flag3 = audioFocusRequestCompat.mPauseOnDuck;
                if (flag2 != flag3) {
                    return false;
                }
                android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.mOnAudioFocusChangeListener;
                android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener2 = audioFocusRequestCompat.mOnAudioFocusChangeListener;
                boolean flag4 = androidx.core.util.ObjectsCompat.equals((Object) onAudioFocusChangeListener, (Object) onAudioFocusChangeListener2);
                if (!flag4) {
                    return false;
                }
                android.os.Handler handler = this.mFocusChangeHandler;
                android.os.Handler handler2 = audioFocusRequestCompat.mFocusChangeHandler;
                boolean flag5 = androidx.core.util.ObjectsCompat.equals((Object) handler, (Object) handler2);
                if (!flag5) {
                    return false;
                }
                androidx.media.AudioAttributesCompat audioAttributesCompat = this.mAudioAttributesCompat;
                androidx.media.AudioAttributesCompat audioAttributesCompat2 = audioFocusRequestCompat.mAudioAttributesCompat;
                boolean flag6 = androidx.core.util.ObjectsCompat.equals((Object) audioAttributesCompat, (Object) audioAttributesCompat2);
                if (!flag6) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public android.media.AudioAttributes getAudioAttributes() {
        androidx.media.AudioAttributesCompat audioAttributesCompat = this.mAudioAttributesCompat;
        if (audioAttributesCompat == null) {
            return null;
        }
        Object object = audioAttributesCompat.unwrap();
        android.media.AudioAttributes audioAttributes = (android.media.AudioAttributes) object;
        return audioAttributes;
    }

    public androidx.media.AudioAttributesCompat getAudioAttributesCompat() {
        return this.mAudioAttributesCompat;
    }

    public android.media.AudioFocusRequest getAudioFocusRequest() {
        Object object = this.mFrameworkAudioFocusRequest;
        return (android.media.AudioFocusRequest) object;
    }

    public android.os.Handler getFocusChangeHandler() {
        return this.mFocusChangeHandler;
    }

    public int getFocusGain() {
        return this.mFocusGain;
    }

    public android.media.AudioManager.OnAudioFocusChangeListener getOnAudioFocusChangeListener() {
        return this.mOnAudioFocusChangeListener;
    }

    public int hashCode() {
        int value = this.mFocusGain;
        Integer integer = Integer.valueOf(value);
        android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.mOnAudioFocusChangeListener;
        android.os.Handler handler = this.mFocusChangeHandler;
        androidx.media.AudioAttributesCompat audioAttributesCompat = this.mAudioAttributesCompat;
        boolean flag = this.mPauseOnDuck;
        Boolean item = Boolean.valueOf(flag);
        Object[] array = new Object[] {integer, onAudioFocusChangeListener, handler, audioAttributesCompat, item};
        return androidx.core.util.ObjectsCompat.hash(array);
    }

    public boolean willPauseWhenDucked() {
        return this.mPauseOnDuck;
    }
}
