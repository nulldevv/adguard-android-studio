package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$ItemAnimator;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;
import androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo;

public abstract class SimpleItemAnimator extends RecyclerView$ItemAnimator {
    private static final boolean DEBUG = false;
    private static final String TAG = "SimpleItemAnimator";
    boolean mSupportsChangeAnimations = true;

    public abstract boolean animateAdd(RecyclerView$ViewHolder viewHolder);

    public boolean animateAppearance(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2) {
        if (itemHolderInfo != null) {
            int number = itemHolderInfo.left;
            int number2 = itemHolderInfo2.left;
            if (number != number2 || itemHolderInfo.top != itemHolderInfo2.top) {
                return this.animateMove(viewHolder, number, itemHolderInfo.top, number2, itemHolderInfo2.top);
            }
        }

        return this.animateAdd(viewHolder);
    }

    public abstract boolean animateChange(RecyclerView$ViewHolder viewHolder, RecyclerView$ViewHolder viewHolder2, int number, int number2, int number3, int number4);

    public boolean animateChange(RecyclerView$ViewHolder viewHolder, RecyclerView$ViewHolder viewHolder2, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2) {
        int number = itemHolderInfo.left;
        int number2 = itemHolderInfo.top;
        int number3;
        int number4;
        if (viewHolder2.shouldIgnore()) {
            number3 = itemHolderInfo.left;
            number4 = itemHolderInfo.top;
        } else {
            number3 = itemHolderInfo2.left;
            number4 = itemHolderInfo2.top;
        }

        return this.animateChange(viewHolder, viewHolder2, number, number2, number3, number4);
    }

    public boolean animateDisappearance(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2) {
        int number = itemHolderInfo.left;
        int number2 = itemHolderInfo.top;
        View view = viewHolder.itemView;
        int left;
        if (itemHolderInfo2 == null) {
            left = view.getLeft();
        } else {
            left = itemHolderInfo2.left;
        }

        int top;
        if (itemHolderInfo2 == null) {
            top = view.getTop();
        } else {
            top = itemHolderInfo2.top;
        }

        if (viewHolder.isRemoved() || number == left && number2 == top) {
            return this.animateRemove(viewHolder);
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            return this.animateMove(viewHolder, number, number2, left, top);
        }
    }

    public abstract boolean animateMove(RecyclerView$ViewHolder viewHolder, int number, int number2, int number3, int number4);

    public boolean animatePersistence(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2) {
        int number = itemHolderInfo.left;
        int number2 = itemHolderInfo2.left;
        if (number == number2 && itemHolderInfo.top == itemHolderInfo2.top) {
            this.dispatchMoveFinished(viewHolder);
            return false;
        } else {
            return this.animateMove(viewHolder, number, itemHolderInfo.top, number2, itemHolderInfo2.top);
        }
    }

    public abstract boolean animateRemove(RecyclerView$ViewHolder viewHolder);

    public boolean canReuseUpdatedViewHolder(RecyclerView$ViewHolder viewHolder) {
        boolean flag;
        if (this.mSupportsChangeAnimations && !viewHolder.isInvalid()) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public final void dispatchAddFinished(RecyclerView$ViewHolder viewHolder) {
        this.onAddFinished(viewHolder);
        this.dispatchAnimationFinished(viewHolder);
    }

    public final void dispatchAddStarting(RecyclerView$ViewHolder viewHolder) {
        this.onAddStarting(viewHolder);
    }

    public final void dispatchChangeFinished(RecyclerView$ViewHolder viewHolder, boolean flag) {
        this.onChangeFinished(viewHolder, flag);
        this.dispatchAnimationFinished(viewHolder);
    }

    public final void dispatchChangeStarting(RecyclerView$ViewHolder viewHolder, boolean flag) {
        this.onChangeStarting(viewHolder, flag);
    }

    public final void dispatchMoveFinished(RecyclerView$ViewHolder viewHolder) {
        this.onMoveFinished(viewHolder);
        this.dispatchAnimationFinished(viewHolder);
    }

    public final void dispatchMoveStarting(RecyclerView$ViewHolder viewHolder) {
        this.onMoveStarting(viewHolder);
    }

    public final void dispatchRemoveFinished(RecyclerView$ViewHolder viewHolder) {
        this.onRemoveFinished(viewHolder);
        this.dispatchAnimationFinished(viewHolder);
    }

    public final void dispatchRemoveStarting(RecyclerView$ViewHolder viewHolder) {
        this.onRemoveStarting(viewHolder);
    }

    public boolean getSupportsChangeAnimations() {
        return this.mSupportsChangeAnimations;
    }

    public void onAddFinished(RecyclerView$ViewHolder viewHolder) {
    }

    public void onAddStarting(RecyclerView$ViewHolder viewHolder) {
    }

    public void onChangeFinished(RecyclerView$ViewHolder viewHolder, boolean flag) {
    }

    public void onChangeStarting(RecyclerView$ViewHolder viewHolder, boolean flag) {
    }

    public void onMoveFinished(RecyclerView$ViewHolder viewHolder) {
    }

    public void onMoveStarting(RecyclerView$ViewHolder viewHolder) {
    }

    public void onRemoveFinished(RecyclerView$ViewHolder viewHolder) {
    }

    public void onRemoveStarting(RecyclerView$ViewHolder viewHolder) {
    }

    public void setSupportsChangeAnimations(boolean mSupportsChangeAnimations) {
        this.mSupportsChangeAnimations = mSupportsChangeAnimations;
    }
}
