package androidx.emoji2.text;

/** FontRequestEmojiCompatConfig.java */
public class FontRequestEmojiCompatConfig$ExponentialBackoffRetryPolicy extends androidx.emoji2.text.FontRequestEmojiCompatConfig$RetryPolicy {
    private long mRetryOrigin;
    private final long mTotalMs;

    public FontRequestEmojiCompatConfig$ExponentialBackoffRetryPolicy(long value) {
        super();
        this.mTotalMs = value;
    }

    public long getRetryDelay() {
        long value = this.mRetryOrigin;
        int value2 = Long.compare(value, 0L);
        if (value2 != 0) {
            long value3 = android.os.SystemClock.uptimeMillis();
            long value4 = this.mRetryOrigin;
            long value5 = (value3 - value4);
            long value6 = this.mTotalMs;
            int value7 = Long.compare(value5, value6);
            if (value7 <= 0) {
                long value8 = Math.max(value5, 1000L);
                long value9 = this.mTotalMs;
                long value10 = (value9 - value5);
                return Math.min(value8, value10);
            }
            return -1L;
        }
        long value11 = android.os.SystemClock.uptimeMillis();
        this.mRetryOrigin = value11;
        return 0L;
    }
}
