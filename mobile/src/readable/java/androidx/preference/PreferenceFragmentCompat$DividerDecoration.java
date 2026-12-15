package androidx.preference;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$ItemDecoration;
import androidx.recyclerview.widget.RecyclerView$State;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;

/** PreferenceFragmentCompat.java */
class PreferenceFragmentCompat$DividerDecoration extends RecyclerView$ItemDecoration {
    private boolean mAllowDividerAfterLastItem;
    private Drawable mDivider;
    private int mDividerHeight;
    final PreferenceFragmentCompat this$0;

    public PreferenceFragmentCompat$DividerDecoration(PreferenceFragmentCompat this$0) {
        this.this$0 = this$0;
        this.mAllowDividerAfterLastItem = true;
    }

    private boolean shouldDrawDividerBelow(View view, RecyclerView recyclerView) {
        RecyclerView$ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
        boolean mAllowDividerAfterLastItem = childViewHolder instanceof PreferenceViewHolder;
        boolean flag = false;
        if (mAllowDividerAfterLastItem && ((PreferenceViewHolder)childViewHolder).isDividerAllowedBelow()) {
            mAllowDividerAfterLastItem = this.mAllowDividerAfterLastItem;
            int number = recyclerView.indexOfChild(view);
            if (number < recyclerView.getChildCount() - 1) {
                RecyclerView$ViewHolder childViewHolder2 = recyclerView.getChildViewHolder(recyclerView.getChildAt(number + 1));
                mAllowDividerAfterLastItem = flag;
                if (childViewHolder2 instanceof PreferenceViewHolder) {
                    mAllowDividerAfterLastItem = flag;
                    if (((PreferenceViewHolder)childViewHolder2).isDividerAllowedAbove()) {
                        mAllowDividerAfterLastItem = true;
                    }
                }
            }

            return mAllowDividerAfterLastItem;
        } else {
            return false;
        }
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$State state) {
        if (this.shouldDrawDividerBelow(view, recyclerView)) {
            rect.bottom = this.mDividerHeight;
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView$State state) {
        if (this.mDivider != null) {
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();

            for (int index = 0; index < childCount; index++) {
                View childAt = recyclerView.getChildAt(index);
                if (this.shouldDrawDividerBelow(childAt, recyclerView)) {
                    int number = (int)childAt.getY() + childAt.getHeight();
                    this.mDivider.setBounds(0, number, width, this.mDividerHeight + number);
                    this.mDivider.draw(canvas);
                }
            }
        }
    }

    public void setAllowDividerAfterLastItem(boolean mAllowDividerAfterLastItem) {
        this.mAllowDividerAfterLastItem = mAllowDividerAfterLastItem;
    }

    public void setDivider(Drawable mDivider) {
        if (mDivider != null) {
            this.mDividerHeight = mDivider.getIntrinsicHeight();
        } else {
            this.mDividerHeight = 0;
        }

        this.mDivider = mDivider;
        this.this$0.mList.invalidateItemDecorations();
    }

    public void setDividerHeight(int mDividerHeight) {
        this.mDividerHeight = mDividerHeight;
        this.this$0.mList.invalidateItemDecorations();
    }
}
