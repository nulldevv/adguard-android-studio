package androidx.recyclerview.widget;

import androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo;
import java.util.ArrayList;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$2 implements Runnable {
    final DefaultItemAnimator this$0;
    final ArrayList val$changes;

    public DefaultItemAnimator$2(DefaultItemAnimator this$0, ArrayList val$changes) {
        this.this$0 = this$0;
        this.val$changes = val$changes;
    }

    public void run() {
        for (Object elementOfvar2 : this.val$changes) {
            DefaultItemAnimator$ChangeInfo changeInfo = (DefaultItemAnimator$ChangeInfo) elementOfvar2;
            this.this$0.animateChangeImpl(changeInfo);
        }

        this.val$changes.clear();
        this.this$0.mChangesList.remove(this.val$changes);
    }
}
