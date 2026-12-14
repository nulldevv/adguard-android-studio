package androidx.core.graphics;

/** TypefaceCompat.java */
public class TypefaceCompat$ResourcesCallbackAdapter extends androidx.core.provider.FontsContractCompat$FontRequestCallback {
    private androidx.core.content.res.ResourcesCompat$FontCallback mFontCallback;

    public TypefaceCompat$ResourcesCallbackAdapter(androidx.core.content.res.ResourcesCompat$FontCallback fontCallback) {
        super();
        this.mFontCallback = fontCallback;
    }

    public void onTypefaceRequestFailed(int value) {
        androidx.core.content.res.ResourcesCompat$FontCallback fontCallback = this.mFontCallback;
        if (fontCallback == null) {
            return;
        }
        fontCallback.onFontRetrievalFailed(value);
    }

    public void onTypefaceRetrieved(android.graphics.Typeface typeface) {
        androidx.core.content.res.ResourcesCompat$FontCallback fontCallback = this.mFontCallback;
        if (fontCallback == null) {
            return;
        }
        fontCallback.onFontRetrieved(typeface);
    }
}
