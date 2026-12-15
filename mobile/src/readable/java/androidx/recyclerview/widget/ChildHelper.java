package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.recyclerview.widget.ChildHelper$Bucket;
import androidx.recyclerview.widget.ChildHelper$Callback;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;
import java.util.ArrayList;
import java.util.List;

class ChildHelper {
    private static final boolean DEBUG = false;
    private static final String TAG = "ChildrenHelper";
    final ChildHelper$Bucket mBucket;
    final ChildHelper$Callback mCallback;
    final List mHiddenViews;

    public ChildHelper(ChildHelper$Callback mCallback) {
        this.mCallback = mCallback;
        this.mBucket = new ChildHelper$Bucket();
        this.mHiddenViews = new ArrayList();
    }

    private int getOffset(int number) {
        if (number < 0) {
            return -1;
        } else {
            int childCount = this.mCallback.getChildCount();
            int number2 = number;

            while (number2 < childCount) {
                int number3 = number - (number2 - this.mBucket.countOnesBefore(number2));
                if (number3 == 0) {
                    while (this.mBucket.get(number2)) {
                        number2++;
                    }

                    return number2;
                }

                number2 += number3;
            }

            return -1;
        }
    }

    private void hideViewInternal(View view) {
        this.mHiddenViews.add(view);
        this.mCallback.onEnteredHiddenState(view);
    }

    private boolean unhideViewInternal(View view) {
        if (this.mHiddenViews.remove(view)) {
            this.mCallback.onLeftHiddenState(view);
            return true;
        } else {
            return false;
        }
    }

    public void addView(View view, int childCount, boolean flag) {
        if (childCount < 0) {
            childCount = this.mCallback.getChildCount();
        } else {
            childCount = this.getOffset(childCount);
        }

        this.mBucket.insert(childCount, flag);
        if (flag) {
            this.hideViewInternal(view);
        }

        this.mCallback.addView(view, childCount);
    }

    public void addView(View view, boolean flag) {
        this.addView(view, -1, flag);
    }

    public void attachViewToParent(View view, int childCount, LayoutParams layoutParams, boolean flag) {
        if (childCount < 0) {
            childCount = this.mCallback.getChildCount();
        } else {
            childCount = this.getOffset(childCount);
        }

        this.mBucket.insert(childCount, flag);
        if (flag) {
            this.hideViewInternal(view);
        }

        this.mCallback.attachViewToParent(view, childCount, layoutParams);
    }

    public void detachViewFromParent(int offset) {
        offset = this.getOffset(offset);
        this.mBucket.remove(offset);
        this.mCallback.detachViewFromParent(offset);
    }

    public View findHiddenNonRemovedView(int number) {
        int number2 = this.mHiddenViews.size();

        for (int index = 0; index < number2; index++) {
            View view = (View)this.mHiddenViews.get(index);
            RecyclerView$ViewHolder childViewHolder = this.mCallback.getChildViewHolder(view);
            if (childViewHolder.getLayoutPosition() == number && !childViewHolder.isInvalid() && !childViewHolder.isRemoved()) {
                return view;
            }
        }

        return null;
    }

    public View getChildAt(int offset) {
        offset = this.getOffset(offset);
        return this.mCallback.getChildAt(offset);
    }

    public int getChildCount() {
        return this.mCallback.getChildCount() - this.mHiddenViews.size();
    }

    public View getUnfilteredChildAt(int number) {
        return this.mCallback.getChildAt(number);
    }

    public int getUnfilteredChildCount() {
        return this.mCallback.getChildCount();
    }

    public void hide(View view) {
        int number = this.mCallback.indexOfChild(view);
        if (number >= 0) {
            this.mBucket.set(number);
            this.hideViewInternal(view);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("view is not a child, cannot hide ");
            builder.append(view);
            throw new IllegalArgumentException(builder.toString());
        }
    }

    public int indexOfChild(View view) {
        int number = this.mCallback.indexOfChild(view);
        if (number == -1) {
            return -1;
        } else {
            return this.mBucket.get(number) ? -1 : number - this.mBucket.countOnesBefore(number);
        }
    }

    public boolean isHidden(View view) {
        return this.mHiddenViews.contains(view);
    }

    public void removeAllViewsUnfiltered() {
        this.mBucket.reset();

        for (int index = this.mHiddenViews.size() - 1; index >= 0; index--) {
            this.mCallback.onLeftHiddenState((View)this.mHiddenViews.get(index));
            this.mHiddenViews.remove(index);
        }

        this.mCallback.removeAllViews();
    }

    public void removeView(View view) {
        int number = this.mCallback.indexOfChild(view);
        if (number >= 0) {
            if (this.mBucket.remove(number)) {
                this.unhideViewInternal(view);
            }

            this.mCallback.removeViewAt(number);
        }
    }

    public void removeViewAt(int offset) {
        offset = this.getOffset(offset);
        View childAt = this.mCallback.getChildAt(offset);
        if (childAt != null) {
            if (this.mBucket.remove(offset)) {
                this.unhideViewInternal(childAt);
            }

            this.mCallback.removeViewAt(offset);
        }
    }

    public boolean removeViewIfHidden(View view) {
        int number = this.mCallback.indexOfChild(view);
        if (number == -1) {
            this.unhideViewInternal(view);
            return true;
        } else if (this.mBucket.get(number)) {
            this.mBucket.remove(number);
            this.unhideViewInternal(view);
            this.mCallback.removeViewAt(number);
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.mBucket.toString());
        builder.append(", hidden list:");
        builder.append(this.mHiddenViews.size());
        return builder.toString();
    }

    public void unhide(View view) {
        int number = this.mCallback.indexOfChild(view);
        if (number >= 0) {
            if (this.mBucket.get(number)) {
                this.mBucket.clear(number);
                this.unhideViewInternal(view);
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append("trying to unhide a view that was not hidden");
                builder.append(view);
                throw new RuntimeException(builder.toString());
            }
        } else {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("view is not a child, cannot hide ");
            builder2.append(view);
            throw new IllegalArgumentException(builder2.toString());
        }
    }
}
