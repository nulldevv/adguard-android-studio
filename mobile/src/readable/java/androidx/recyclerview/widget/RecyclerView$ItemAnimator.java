package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView$State;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;
import androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorFinishedListener;
import androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorListener;
import androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo;
import java.util.ArrayList;
import java.util.List;

/** RecyclerView.java */
public abstract class RecyclerView$ItemAnimator {
    public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
    public static final int FLAG_CHANGED = 2;
    public static final int FLAG_INVALIDATED = 4;
    public static final int FLAG_MOVED = 2048;
    public static final int FLAG_REMOVED = 8;
    private long mAddDuration;
    private long mChangeDuration;
    private ArrayList mFinishedListeners;
    private RecyclerView$ItemAnimator$ItemAnimatorListener mListener = null;
    private long mMoveDuration;
    private long mRemoveDuration;

    public RecyclerView$ItemAnimator() {
        this.mFinishedListeners = new ArrayList();
        this.mAddDuration = 120L;
        this.mRemoveDuration = 120L;
        this.mMoveDuration = 250L;
        this.mChangeDuration = 250L;
    }

    public static int buildAdapterChangeFlagsForAnimations(RecyclerView$ViewHolder viewHolder) {
        int adapterPosition = viewHolder.mFlags;
        int number = adapterPosition & 14;
        if (viewHolder.isInvalid()) {
            return 4;
        } else {
            int number2 = number;
            if ((adapterPosition & 4) == 0) {
                int oldPosition = viewHolder.getOldPosition();
                adapterPosition = viewHolder.getAdapterPosition();
                number2 = number;
                if (oldPosition != -1) {
                    number2 = number;
                    if (adapterPosition != -1) {
                        number2 = number;
                        if (oldPosition != adapterPosition) {
                            number2 = number | 2048;
                        }
                    }
                }
            }

            return number2;
        }
    }

    public abstract boolean animateAppearance(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2);

    public abstract boolean animateChange(RecyclerView$ViewHolder viewHolder, RecyclerView$ViewHolder viewHolder2, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2);

    public abstract boolean animateDisappearance(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2);

    public abstract boolean animatePersistence(RecyclerView$ViewHolder viewHolder, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2);

    public boolean canReuseUpdatedViewHolder(RecyclerView$ViewHolder viewHolder) {
        return true;
    }

    public boolean canReuseUpdatedViewHolder(RecyclerView$ViewHolder viewHolder, List list) {
        return this.canReuseUpdatedViewHolder(viewHolder);
    }

    public final void dispatchAnimationFinished(RecyclerView$ViewHolder viewHolder) {
        this.onAnimationFinished(viewHolder);
        RecyclerView$ItemAnimator$ItemAnimatorListener mListener = this.mListener;
        if (mListener != null) {
            mListener.onAnimationFinished(viewHolder);
        }
    }

    public final void dispatchAnimationStarted(RecyclerView$ViewHolder viewHolder) {
        this.onAnimationStarted(viewHolder);
    }

    public final void dispatchAnimationsFinished() {
        int number = this.mFinishedListeners.size();

        for (int index = 0; index < number; index++) {
            ((RecyclerView$ItemAnimator$ItemAnimatorFinishedListener)this.mFinishedListeners.get(index)).onAnimationsFinished();
        }

        this.mFinishedListeners.clear();
    }

    public abstract void endAnimation(RecyclerView$ViewHolder viewHolder);

    public abstract void endAnimations();

    public long getAddDuration() {
        return this.mAddDuration;
    }

    public long getChangeDuration() {
        return this.mChangeDuration;
    }

    public long getMoveDuration() {
        return this.mMoveDuration;
    }

    public long getRemoveDuration() {
        return this.mRemoveDuration;
    }

    public abstract boolean isRunning();

    public final boolean isRunning(RecyclerView$ItemAnimator$ItemAnimatorFinishedListener itemAnimatorFinishedListener) {
        boolean flag = this.isRunning();
        if (itemAnimatorFinishedListener != null) {
            if (!flag) {
                itemAnimatorFinishedListener.onAnimationsFinished();
            } else {
                this.mFinishedListeners.add(itemAnimatorFinishedListener);
            }
        }

        return flag;
    }

    public RecyclerView$ItemAnimator$ItemHolderInfo obtainHolderInfo() {
        return new RecyclerView$ItemAnimator$ItemHolderInfo();
    }

    public void onAnimationFinished(RecyclerView$ViewHolder viewHolder) {
    }

    public void onAnimationStarted(RecyclerView$ViewHolder viewHolder) {
    }

    public RecyclerView$ItemAnimator$ItemHolderInfo recordPostLayoutInformation(RecyclerView$State state, RecyclerView$ViewHolder viewHolder) {
        return this.obtainHolderInfo().setFrom(viewHolder);
    }

    public RecyclerView$ItemAnimator$ItemHolderInfo recordPreLayoutInformation(RecyclerView$State state, RecyclerView$ViewHolder viewHolder, int number, List list) {
        return this.obtainHolderInfo().setFrom(viewHolder);
    }

    public abstract void runPendingAnimations();

    public void setAddDuration(long mAddDuration) {
        this.mAddDuration = mAddDuration;
    }

    public void setChangeDuration(long mChangeDuration) {
        this.mChangeDuration = mChangeDuration;
    }

    public void setListener(RecyclerView$ItemAnimator$ItemAnimatorListener mListener) {
        this.mListener = mListener;
    }

    public void setMoveDuration(long mMoveDuration) {
        this.mMoveDuration = mMoveDuration;
    }

    public void setRemoveDuration(long mRemoveDuration) {
        this.mRemoveDuration = mRemoveDuration;
    }
}
