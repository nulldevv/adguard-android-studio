package androidx.fragment.app;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.arch.core.util.Function;
import androidx.fragment.app.Fragment$OnPreAttachedListener;
import java.util.concurrent.atomic.AtomicReference;

/** Fragment.java */
class Fragment$9 extends Fragment$OnPreAttachedListener {
    final Fragment this$0;
    final ActivityResultCallback val$callback;
    final ActivityResultContract val$contract;
    final AtomicReference val$ref;
    final Function val$registryProvider;

    public Fragment$9(Fragment this$0, Function val$registryProvider, AtomicReference val$ref, ActivityResultContract val$contract, ActivityResultCallback val$callback) {
        super(null);
        this.this$0 = this$0;
        this.val$registryProvider = val$registryProvider;
        this.val$ref = val$ref;
        this.val$contract = val$contract;
        this.val$callback = val$callback;
    }

    public void onPreAttached() {
        String text = this.this$0.generateActivityResultKey();
        ActivityResultRegistry activityResultRegistry = (ActivityResultRegistry)this.val$registryProvider.apply(null);
        this.val$ref.set(activityResultRegistry.register(text, this.this$0, this.val$contract, this.val$callback));
    }
}
