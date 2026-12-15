package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.recyclerview.widget.ChildHelper$Callback;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;

/** RecyclerView.java */
class RecyclerView$5 implements ChildHelper$Callback {
    final RecyclerView this$0;

    public RecyclerView$5(RecyclerView this$0) {
        this.this$0 = this$0;
    }

    public void addView(View view, int number) {
        this.this$0.addView(view, number);
        this.this$0.dispatchChildAttached(view);
    }

    public void attachViewToParent(View view, int number, LayoutParams layoutParams) {
        RecyclerView$ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder builder = new StringBuilder();
                builder.append("Called attach on a child which is not detached: ");
                builder.append(childViewHolderInt);
                builder.append(this.this$0.exceptionLabel());
                throw new IllegalArgumentException(builder.toString());
            }

            childViewHolderInt.clearTmpDetachFlag();
        }

        RecyclerView.access$000(this.this$0, view, number, layoutParams);
    }

    public void detachViewFromParent(int number) {
        View childAt = this.getChildAt(number);
        if (childAt != null) {
            RecyclerView$ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null) {
                if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("called detach on an already detached child ");
                    builder.append(childViewHolderInt);
                    builder.append(this.this$0.exceptionLabel());
                    throw new IllegalArgumentException(builder.toString());
                }

                childViewHolderInt.addFlags(256);
            }
        }

        RecyclerView.access$100(this.this$0, number);
    }

    public View getChildAt(int number) {
        return this.this$0.getChildAt(number);
    }

    public int getChildCount() {
        return this.this$0.getChildCount();
    }

    public RecyclerView$ViewHolder getChildViewHolder(View view) {
        return RecyclerView.getChildViewHolderInt(view);
    }

    public int indexOfChild(View view) {
        return this.this$0.indexOfChild(view);
    }

    public void onEnteredHiddenState(View view) {
        RecyclerView$ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(this.this$0);
        }
    }

    public void onLeftHiddenState(View view) {
        RecyclerView$ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onLeftHiddenState(this.this$0);
        }
    }

    public void removeAllViews() {
        int childCount = this.getChildCount();

        for (int index = 0; index < childCount; index++) {
            View childAt = this.getChildAt(index);
            this.this$0.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }

        this.this$0.removeAllViews();
    }

    public void removeViewAt(int number) {
        View childAt = this.this$0.getChildAt(number);
        if (childAt != null) {
            this.this$0.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }

        this.this$0.removeViewAt(number);
    }
}
