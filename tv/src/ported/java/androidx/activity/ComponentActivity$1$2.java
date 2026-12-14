package androidx.activity;

/** ComponentActivity.java */
class ComponentActivity$1$2 implements Runnable {
    final androidx.activity.ComponentActivity$1 this$1;
    final android.content.IntentSender.SendIntentException val$e;
    final int val$requestCode;

    public ComponentActivity$1$2(androidx.activity.ComponentActivity$1 item, int value, android.content.IntentSender.SendIntentException sendIntentException) {
        this.this$1 = item;
        this.val$requestCode = value;
        this.val$e = sendIntentException;
    }

    public void run() {
        androidx.activity.ComponentActivity$1 item = this.this$1;
        int value = this.val$requestCode;
        android.content.Intent intent = new android.content.Intent();
        android.content.Intent intent2 = intent.setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        android.content.IntentSender.SendIntentException sendIntentException = this.val$e;
        android.content.Intent intent3 = intent2.putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (java.io.Serializable) sendIntentException);
        ((androidx.activity.result.ActivityResultRegistry) item).dispatchResult(value, 0, intent3);
    }
}
