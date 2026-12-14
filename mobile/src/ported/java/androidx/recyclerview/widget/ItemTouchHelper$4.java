package androidx.recyclerview.widget;

/** ItemTouchHelper.java */
class ItemTouchHelper$4 implements Runnable {
    final androidx.recyclerview.widget.ItemTouchHelper this$0;
    final androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation val$anim;
    final int val$swipeDir;

    public ItemTouchHelper$4(androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper, androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation recoverAnimation, int value) {
        this.this$0 = itemTouchHelper;
        this.val$anim = recoverAnimation;
        this.val$swipeDir = value;
    }

    public void run() {
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView = itemTouchHelper.mRecyclerView;
        if (recyclerView == null) {
            return;
        }
        boolean flag = recyclerView.isAttachedToWindow();
        if (!flag) {
            return;
        }
        androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation recoverAnimation = this.val$anim;
        boolean flag2 = recoverAnimation.mOverridden;
        if (flag2) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = recoverAnimation.mViewHolder;
        int value = viewHolder.getAdapterPosition();
        if (value == -1) {
            return;
        }
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper2 = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView2 = itemTouchHelper2.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$ItemAnimator itemAnimator = recyclerView2.getItemAnimator();
        if (itemAnimator == null) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper3 = this.this$0;
            boolean flag3 = itemTouchHelper3.hasRunningRecoverAnim();
            if (flag3) {
                androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper4 = this.this$0;
                androidx.recyclerview.widget.RecyclerView recyclerView3 = itemTouchHelper4.mRecyclerView;
                ((android.view.View) recyclerView3).post((Runnable) this);
                return;
            }
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper5 = this.this$0;
            androidx.recyclerview.widget.ItemTouchHelper$Callback callback = itemTouchHelper5.mCallback;
            androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation recoverAnimation2 = this.val$anim;
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2 = recoverAnimation2.mViewHolder;
            int value2 = this.val$swipeDir;
            callback.onSwiped(viewHolder2, value2);
            return;
        }
        boolean flag4 = itemAnimator.isRunning((androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorFinishedListener) null);
        if (flag4) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper6 = this.this$0;
            androidx.recyclerview.widget.RecyclerView recyclerView4 = itemTouchHelper6.mRecyclerView;
            ((android.view.View) recyclerView4).post((Runnable) this);
            return;
        }
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper7 = this.this$0;
        boolean flag5 = itemTouchHelper7.hasRunningRecoverAnim();
        if (flag5) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper8 = this.this$0;
            androidx.recyclerview.widget.RecyclerView recyclerView5 = itemTouchHelper8.mRecyclerView;
            ((android.view.View) recyclerView5).post((Runnable) this);
            return;
        }
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper9 = this.this$0;
        androidx.recyclerview.widget.ItemTouchHelper$Callback callback2 = itemTouchHelper9.mCallback;
        androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation recoverAnimation3 = this.val$anim;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder3 = recoverAnimation3.mViewHolder;
        int value3 = this.val$swipeDir;
        callback2.onSwiped(viewHolder3, value3);
    }
}
