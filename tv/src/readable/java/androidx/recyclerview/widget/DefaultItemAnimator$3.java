package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView$ViewHolder;
import java.util.ArrayList;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$3 implements Runnable {
    final DefaultItemAnimator this$0;
    final ArrayList val$additions;

    public DefaultItemAnimator$3(DefaultItemAnimator this$0, ArrayList val$additions) {
        this.this$0 = this$0;
        this.val$additions = val$additions;
    }

    public void run() {
        for (Object elementOfvar1 : this.val$additions) {
            RecyclerView$ViewHolder viewHolder = (RecyclerView$ViewHolder) elementOfvar1;
            this.this$0.animateAddImpl(viewHolder);
        }

        this.val$additions.clear();
        this.this$0.mAdditionsList.remove(this.val$additions);
    }
}
