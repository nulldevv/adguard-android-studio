package androidx.recyclerview.widget;

import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;

/** ItemTouchHelper.java */
class ItemTouchHelper$3 extends ItemTouchHelper$RecoverAnimation {
    final ItemTouchHelper this$0;
    final RecyclerView$ViewHolder val$prevSelected;
    final int val$swipeDir;

    public ItemTouchHelper$3(
        ItemTouchHelper var1, RecyclerView$ViewHolder var2, int var3, int var4, float var5, float var6, float var7, float var8, int var9, RecyclerView$ViewHolder var10
    ) {
        super(var2, var3, var4, var5, var6, var7, var8);
        this.this$0 = var1;
        this.val$swipeDir = var9;
        this.val$prevSelected = var10;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        if (!super.mOverridden) {
            if (this.val$swipeDir <= 0) {
                ItemTouchHelper itemTouchHelper = this.this$0;
                itemTouchHelper.mCallback.clearView(itemTouchHelper.mRecyclerView, this.val$prevSelected);
            } else {
                this.this$0.mPendingCleanup.add(this.val$prevSelected.itemView);
                super.mIsPendingCleanup = true;
                int number = this.val$swipeDir;
                if (number > 0) {
                    this.this$0.postDispatchSwipe(this, number);
                }
            }

            ItemTouchHelper itemTouchHelper2 = this.this$0;
            View view = itemTouchHelper2.mOverdrawChild;
            View view2 = this.val$prevSelected.itemView;
            if (view == view2) {
                itemTouchHelper2.removeChildDrawingOrderCallbackIfNecessary(view2);
            }
        }
    }
}
