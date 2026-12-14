package androidx.core.provider;

/** CallbackWithHandler.java */
class CallbackWithHandler$1 implements Runnable {
    final androidx.core.provider.CallbackWithHandler this$0;
    final androidx.core.provider.FontsContractCompat$FontRequestCallback val$callback;
    final android.graphics.Typeface val$typeface;

    public CallbackWithHandler$1(androidx.core.provider.CallbackWithHandler callbackWithHandler, androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback, android.graphics.Typeface typeface) {
        this.this$0 = callbackWithHandler;
        this.val$callback = fontRequestCallback;
        this.val$typeface = typeface;
    }

    public void run() {
        androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback = this.val$callback;
        android.graphics.Typeface typeface = this.val$typeface;
        fontRequestCallback.onTypefaceRetrieved(typeface);
    }
}
