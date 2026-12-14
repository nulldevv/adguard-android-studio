package androidx.media;

/** VolumeProviderCompat.java */
public abstract class VolumeProviderCompat {
    public static final int VOLUME_CONTROL_ABSOLUTE = 2;
    public static final int VOLUME_CONTROL_FIXED = 0;
    public static final int VOLUME_CONTROL_RELATIVE = 1;
    private androidx.media.VolumeProviderCompat$Callback mCallback;
    private final String mControlId;
    private final int mControlType;
    private int mCurrentVolume;
    private final int mMaxVolume;
    private android.media.VolumeProvider mVolumeProviderFwk;

    public VolumeProviderCompat(int value, int value2, int value3) {
        this(value, value2, value3, (String) null);
    }

    public VolumeProviderCompat(int value, int value2, int value3, String text) {
        this.mControlType = value;
        this.mMaxVolume = value2;
        this.mCurrentVolume = value3;
        this.mControlId = text;
    }

    public final int getCurrentVolume() {
        return this.mCurrentVolume;
    }

    public final int getMaxVolume() {
        return this.mMaxVolume;
    }

    public final int getVolumeControl() {
        return this.mControlType;
    }

    public final String getVolumeControlId() {
        return this.mControlId;
    }

    public Object getVolumeProvider() {
        android.media.VolumeProvider volumeProvider = this.mVolumeProviderFwk;
        if (volumeProvider != null) {
            android.media.VolumeProvider volumeProvider2 = this.mVolumeProviderFwk;
            return volumeProvider2;
        }
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            int value2 = this.mControlType;
            int value3 = this.mMaxVolume;
            int value4 = this.mCurrentVolume;
            androidx.media.VolumeProviderCompat$2 item = new androidx.media.VolumeProviderCompat$2(this, value2, value3, value4);
            this.mVolumeProviderFwk = item;
            android.media.VolumeProvider volumeProvider3 = this.mVolumeProviderFwk;
            return volumeProvider3;
        }
        int value5 = this.mControlType;
        int value6 = this.mMaxVolume;
        int value7 = this.mCurrentVolume;
        String text = this.mControlId;
        androidx.media.VolumeProviderCompat$1 item2 = new androidx.media.VolumeProviderCompat$1(this, value5, value6, value7, text);
        this.mVolumeProviderFwk = item2;
        android.media.VolumeProvider volumeProvider4 = this.mVolumeProviderFwk;
        return volumeProvider4;
    }

    public void onAdjustVolume(int value) {

    }

    public void onSetVolumeTo(int value) {

    }

    public void setCallback(androidx.media.VolumeProviderCompat$Callback callback) {
        this.mCallback = callback;
    }

    public final void setCurrentVolume(int value) {
        this.mCurrentVolume = value;
        Object object = this.getVolumeProvider();
        android.media.VolumeProvider volumeProvider = (android.media.VolumeProvider) object;
        volumeProvider.setCurrentVolume(value);
        androidx.media.VolumeProviderCompat$Callback callback = this.mCallback;
        if (callback == null) {
            return;
        }
        callback.onVolumeChanged(this);
    }
}
