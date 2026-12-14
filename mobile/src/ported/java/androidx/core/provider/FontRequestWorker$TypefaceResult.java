package androidx.core.provider;

/** FontRequestWorker.java */
final class FontRequestWorker$TypefaceResult {
    final int mResult;
    final android.graphics.Typeface mTypeface;

    public FontRequestWorker$TypefaceResult(int value) {
        this.mTypeface = null;
        this.mResult = value;
    }

    public FontRequestWorker$TypefaceResult(android.graphics.Typeface typeface) {
        this.mTypeface = typeface;
        this.mResult = 0;
    }

    public boolean isSuccess() {
        int value = this.mResult;
        if (value != 0) {
            return false;
        }
        return true;
    }
}
