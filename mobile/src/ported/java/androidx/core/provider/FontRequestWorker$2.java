package androidx.core.provider;

/** FontRequestWorker.java */
class FontRequestWorker$2 implements androidx.core.util.Consumer {
    final androidx.core.provider.CallbackWithHandler val$callback;

    public FontRequestWorker$2(androidx.core.provider.CallbackWithHandler callbackWithHandler) {
        this.val$callback = callbackWithHandler;
    }

    public void accept(androidx.core.provider.FontRequestWorker$TypefaceResult typefaceResult) {
        if (typefaceResult != null) {
            androidx.core.provider.CallbackWithHandler callbackWithHandler = this.val$callback;
            callbackWithHandler.onTypefaceResult(typefaceResult);
            return;
        }
        androidx.core.provider.FontRequestWorker$TypefaceResult typefaceResult2 = new androidx.core.provider.FontRequestWorker$TypefaceResult(-3);
        androidx.core.provider.CallbackWithHandler callbackWithHandler2 = this.val$callback;
        callbackWithHandler2.onTypefaceResult(typefaceResult2);
    }

    public void accept(Object object) {
        androidx.core.provider.FontRequestWorker$TypefaceResult typefaceResult = (androidx.core.provider.FontRequestWorker$TypefaceResult) object;
        this.accept(typefaceResult);
    }
}
