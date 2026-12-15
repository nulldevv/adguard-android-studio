package androidx.fragment.app;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;
import java.util.concurrent.atomic.AtomicReference;

/** Fragment.java */
class Fragment$10 extends ActivityResultLauncher {
    final Fragment this$0;
    final ActivityResultContract val$contract;
    final AtomicReference val$ref;

    public Fragment$10(Fragment this$0, AtomicReference val$ref, ActivityResultContract val$contract) {
        this.this$0 = this$0;
        this.val$ref = val$ref;
        this.val$contract = val$contract;
    }

    public ActivityResultContract getContract() {
        return this.val$contract;
    }

    public void launch(Object value, ActivityOptionsCompat activityOptionsCompat) {
        ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher)this.val$ref.get();
        if (activityResultLauncher != null) {
            activityResultLauncher.launch(value, activityOptionsCompat);
        } else {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
    }

    public void unregister() {
        ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher)this.val$ref.getAndSet(null);
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
    }
}
