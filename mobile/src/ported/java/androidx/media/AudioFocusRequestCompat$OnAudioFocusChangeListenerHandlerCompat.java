package androidx.media;

/** AudioFocusRequestCompat.java */
class AudioFocusRequestCompat$OnAudioFocusChangeListenerHandlerCompat implements android.os.Handler.Callback, android.media.AudioManager.OnAudioFocusChangeListener {
    private static final int FOCUS_CHANGE = 0x2a74b2;
    private final android.os.Handler mHandler;
    private final android.media.AudioManager.OnAudioFocusChangeListener mListener;

    public AudioFocusRequestCompat$OnAudioFocusChangeListenerHandlerCompat(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.os.Handler handler) {
        this.mListener = onAudioFocusChangeListener;
        android.os.Looper looper = handler.getLooper();
        android.os.Handler handler2 = new android.os.Handler(looper, (android.os.Handler.Callback) this);
        this.mHandler = handler2;
    }

    public boolean handleMessage(android.os.Message message) {
        int value = message.what;
        if (value != 0x2a74b2) {
            return false;
        }
        android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.mListener;
        int value2 = message.arg1;
        onAudioFocusChangeListener.onAudioFocusChange(value2);
        return true;
    }

    public void onAudioFocusChange(int value) {
        android.os.Handler handler = this.mHandler;
        android.os.Message message = android.os.Message.obtain(handler, 0x2a74b2, value, 0);
        handler.sendMessage(message);
    }
}
