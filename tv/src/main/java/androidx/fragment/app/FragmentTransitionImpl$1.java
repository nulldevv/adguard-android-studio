package androidx.fragment.app;

import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/** FragmentTransitionImpl.java */
class FragmentTransitionImpl$1 implements Runnable {
    final FragmentTransitionImpl this$0;
    final ArrayList val$inNames;
    final int val$numSharedElements;
    final ArrayList val$outNames;
    final ArrayList val$sharedElementsIn;
    final ArrayList val$sharedElementsOut;

    public FragmentTransitionImpl$1(FragmentTransitionImpl this$0, int val$numSharedElements, ArrayList val$sharedElementsIn, ArrayList val$inNames, ArrayList val$sharedElementsOut, ArrayList val$outNames) {
        this.this$0 = this$0;
        this.val$numSharedElements = val$numSharedElements;
        this.val$sharedElementsIn = val$sharedElementsIn;
        this.val$inNames = val$inNames;
        this.val$sharedElementsOut = val$sharedElementsOut;
        this.val$outNames = val$outNames;
    }

    public void run() {
        for (int index = 0; index < this.val$numSharedElements; index++) {
            ViewCompat.setTransitionName((View)this.val$sharedElementsIn.get(index), (String)this.val$inNames.get(index));
            ViewCompat.setTransitionName((View)this.val$sharedElementsOut.get(index), (String)this.val$outNames.get(index));
        }
    }
}
