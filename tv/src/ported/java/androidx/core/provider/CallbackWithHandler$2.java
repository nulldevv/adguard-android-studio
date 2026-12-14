package androidx.core.provider;

/** CallbackWithHandler.java */
class CallbackWithHandler$2 implements Runnable {
    final androidx.core.provider.CallbackWithHandler this$0;
    final androidx.core.provider.FontsContractCompat$FontRequestCallback val$callback;
    final int val$reason;

    public CallbackWithHandler$2(androidx.core.provider.CallbackWithHandler callbackWithHandler, androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback, int value) {
        this.this$0 = callbackWithHandler;
        this.val$callback = fontRequestCallback;
        this.val$reason = value;
    }

    public void run() {
        androidx.core.provider.FontsContractCompat$FontRequestCallback fontRequestCallback = this.val$callback;
        int value = this.val$reason;
        fontRequestCallback.onTypefaceRequestFailed(value);
    }
}
