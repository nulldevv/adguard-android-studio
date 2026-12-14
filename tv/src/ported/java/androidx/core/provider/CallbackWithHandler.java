package androidx.core.provider;

/** CallbackWithHandler.java */
class CallbackWithHandler {
    private final androidx.core.provider.FontsContractCompat$FontRequestCallback mCallback;
    private final android.os.Handler mCallbackHandler;

    public CallbackWithHandler(androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback) {
        this.mCallback = fontRequestCallback;
        android.os.Handler handler = androidx.core.provider.CalleeHandler.create();
        this.mCallbackHandler = handler;
    }

    public CallbackWithHandler(androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback, android.os.Handler handler) {
        this.mCallback = fontRequestCallback;
        this.mCallbackHandler = handler;
    }

    private void onTypefaceRequestFailed(int value) {
        androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback = this.mCallback;
        android.os.Handler handler = this.mCallbackHandler;
        androidx.core.provider.CallbackWithHandler$2 item = new androidx.core.provider.CallbackWithHandler$2(this, fontRequestCallback, value);
        handler.post((Runnable) item);
    }

    private void onTypefaceRetrieved(android.graphics.Typeface typeface) {
        androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback = this.mCallback;
        android.os.Handler handler = this.mCallbackHandler;
        androidx.core.provider.CallbackWithHandler$1 item = new androidx.core.provider.CallbackWithHandler$1(this, fontRequestCallback, typeface);
        handler.post((Runnable) item);
    }

    public void onTypefaceResult(androidx.core.provider.FontRequestWorker$TypefaceResult typefaceResult) {
        boolean flag = typefaceResult.isSuccess();
        if (!flag) {
            int value = typefaceResult.mResult;
            this.onTypefaceRequestFailed(value);
            return;
        }
        android.graphics.Typeface typeface = typefaceResult.mTypeface;
        this.onTypefaceRetrieved(typeface);
    }
}
