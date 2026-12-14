package androidx.activity;

/** ComponentActivity.java */
class ComponentActivity$1$1 implements Runnable {
    final androidx.activity.ComponentActivity$1 this$1;
    final int val$requestCode;
    final androidx.activity.result.contract.ActivityResultContract$SynchronousResult val$synchronousResult;

    public ComponentActivity$1$1(androidx.activity.ComponentActivity$1 item, int value, androidx.activity.result.contract.ActivityResultContract$SynchronousResult synchronousResult) {
        this.this$1 = item;
        this.val$requestCode = value;
        this.val$synchronousResult = synchronousResult;
    }

    public void run() {
        androidx.activity.ComponentActivity$1 item = this.this$1;
        int value = this.val$requestCode;
        androidx.activity.result.contract.ActivityResultContract$SynchronousResult synchronousResult = this.val$synchronousResult;
        Object object = synchronousResult.getValue();
        ((androidx.activity.result.ActivityResultRegistry) item).dispatchResult(value, object);
    }
}
