package androidx.fragment.app;

import android.os.Bundle;
import androidx.fragment.app.Fragment$OnPreAttachedListener;
import androidx.lifecycle.SavedStateHandleSupport;

/** Fragment.java */
class Fragment$2 extends Fragment$OnPreAttachedListener {
    final Fragment this$0;

    public Fragment$2(Fragment this$0) {
        super(null);
        this.this$0 = this$0;
    }

    public void onPreAttached() {
        this.this$0.mSavedStateRegistryController.performAttach();
        SavedStateHandleSupport.enableSavedStateHandles(this.this$0);
        Bundle bundle = this.this$0.mSavedFragmentState;
        if (bundle != null) {
            bundle = bundle.getBundle("registryState");
        } else {
            bundle = null;
        }

        this.this$0.mSavedStateRegistryController.performRestore(bundle);
    }
}
