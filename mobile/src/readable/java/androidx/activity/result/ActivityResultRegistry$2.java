package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;

/** ActivityResultRegistry.java */
class ActivityResultRegistry$2 extends ActivityResultLauncher {
    final ActivityResultRegistry this$0;
    final ActivityResultContract val$contract;
    final String val$key;

    public ActivityResultRegistry$2(ActivityResultRegistry this$0, String val$key, ActivityResultContract val$contract) {
        this.this$0 = this$0;
        this.val$key = val$key;
        this.val$contract = val$contract;
    }

    public ActivityResultContract getContract() {
        return this.val$contract;
    }

    public void launch(Object value, ActivityOptionsCompat activityOptionsCompat) {
        Integer integer = (Integer)this.this$0.mKeyToRc.get(this.val$key);
        if (integer != null) {
            this.this$0.mLaunchedKeys.add(this.val$key);

            try {
                this.this$0.onLaunch(integer, this.val$contract, value, activityOptionsCompat);
            } catch (Exception error) {
                this.this$0.mLaunchedKeys.remove(this.val$key);
                throw error;
            }
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Attempting to launch an unregistered ActivityResultLauncher with contract ");
            builder.append(this.val$contract);
            builder.append(" and input ");
            builder.append(value);
            builder.append(". You must ensure the ActivityResultLauncher is registered before calling launch().");
            throw new IllegalStateException(builder.toString());
        }
    }

    public void unregister() {
        this.this$0.unregister(this.val$key);
    }
}
