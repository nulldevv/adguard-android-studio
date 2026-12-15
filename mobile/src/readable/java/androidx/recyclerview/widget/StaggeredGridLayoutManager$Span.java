package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
import java.util.ArrayList;

/** StaggeredGridLayoutManager.java */
class StaggeredGridLayoutManager$Span {
    static final int INVALID_LINE = Integer.MIN_VALUE;
    int mCachedEnd;
    int mCachedStart;
    int mDeletedSize;
    final int mIndex;
    ArrayList mViews;
    final StaggeredGridLayoutManager this$0;

    public StaggeredGridLayoutManager$Span(StaggeredGridLayoutManager this$0, int mIndex) {
        this.this$0 = this$0;
        this.mViews = new ArrayList();
        this.mCachedStart = Integer.MIN_VALUE;
        this.mCachedEnd = Integer.MIN_VALUE;
        this.mDeletedSize = 0;
        this.mIndex = mIndex;
    }

    public void appendToSpan(View view) {
        StaggeredGridLayoutManager$LayoutParams layoutParams = this.getLayoutParams(view);
        layoutParams.mSpan = this;
        this.mViews.add(view);
        this.mCachedEnd = Integer.MIN_VALUE;
        if (this.mViews.size() == 1) {
            this.mCachedStart = Integer.MIN_VALUE;
        }

        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            this.mDeletedSize = this.mDeletedSize + this.this$0.mPrimaryOrientation.getDecoratedMeasurement(view);
        }
    }

    public void cacheReferenceLineAndClear(boolean flag, int number) {
        int endLine;
        if (flag) {
            endLine = this.getEndLine(Integer.MIN_VALUE);
        } else {
            endLine = this.getStartLine(Integer.MIN_VALUE);
        }

        this.clear();
        if (endLine != Integer.MIN_VALUE) {
            if ((!flag || endLine >= this.this$0.mPrimaryOrientation.getEndAfterPadding())
                && (flag || endLine <= this.this$0.mPrimaryOrientation.getStartAfterPadding())) {
                int number2 = endLine;
                if (number != Integer.MIN_VALUE) {
                    number2 = endLine + number;
                }

                this.mCachedEnd = number2;
                this.mCachedStart = number2;
            }
        }
    }

    public void calculateCachedEnd() {
        ArrayList mViews = this.mViews;
        View view = (View)mViews.get(mViews.size() - 1);
        StaggeredGridLayoutManager$LayoutParams layoutParams = this.getLayoutParams(view);
        this.mCachedEnd = this.this$0.mPrimaryOrientation.getDecoratedEnd(view);
        if (layoutParams.mFullSpan) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem = this.this$0.mLazySpanLookup.getFullSpanItem(layoutParams.getViewLayoutPosition());
            if (fullSpanItem != null && fullSpanItem.mGapDir == 1) {
                this.mCachedEnd = this.mCachedEnd + fullSpanItem.getGapForSpan(this.mIndex);
            }
        }
    }

    public void calculateCachedStart() {
        View view = (View)this.mViews.get(0);
        StaggeredGridLayoutManager$LayoutParams layoutParams = this.getLayoutParams(view);
        this.mCachedStart = this.this$0.mPrimaryOrientation.getDecoratedStart(view);
        if (layoutParams.mFullSpan) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem = this.this$0.mLazySpanLookup.getFullSpanItem(layoutParams.getViewLayoutPosition());
            if (fullSpanItem != null && fullSpanItem.mGapDir == -1) {
                this.mCachedStart = this.mCachedStart - fullSpanItem.getGapForSpan(this.mIndex);
            }
        }
    }

    public void clear() {
        this.mViews.clear();
        this.invalidateCache();
        this.mDeletedSize = 0;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        int number;
        if (this.this$0.mReverseLayout) {
            number = this.findOneVisibleChild(this.mViews.size() - 1, -1, true);
        } else {
            number = this.findOneVisibleChild(0, this.mViews.size(), true);
        }

        return number;
    }

    public int findFirstPartiallyVisibleItemPosition() {
        int number;
        if (this.this$0.mReverseLayout) {
            number = this.findOnePartiallyVisibleChild(this.mViews.size() - 1, -1, true);
        } else {
            number = this.findOnePartiallyVisibleChild(0, this.mViews.size(), true);
        }

        return number;
    }

    public int findFirstVisibleItemPosition() {
        int number;
        if (this.this$0.mReverseLayout) {
            number = this.findOneVisibleChild(this.mViews.size() - 1, -1, false);
        } else {
            number = this.findOneVisibleChild(0, this.mViews.size(), false);
        }

        return number;
    }

    public int findLastCompletelyVisibleItemPosition() {
        int number;
        if (this.this$0.mReverseLayout) {
            number = this.findOneVisibleChild(0, this.mViews.size(), true);
        } else {
            number = this.findOneVisibleChild(this.mViews.size() - 1, -1, true);
        }

        return number;
    }

    public int findLastPartiallyVisibleItemPosition() {
        int number;
        if (this.this$0.mReverseLayout) {
            number = this.findOnePartiallyVisibleChild(0, this.mViews.size(), true);
        } else {
            number = this.findOnePartiallyVisibleChild(this.mViews.size() - 1, -1, true);
        }

        return number;
    }

    public int findLastVisibleItemPosition() {
        int number;
        if (this.this$0.mReverseLayout) {
            number = this.findOneVisibleChild(0, this.mViews.size(), false);
        } else {
            number = this.findOneVisibleChild(this.mViews.size() - 1, -1, false);
        }

        return number;
    }

    public int findOnePartiallyOrCompletelyVisibleChild(int number, int number2, boolean flag, boolean flag2, boolean flag3) {
        int startAfterPadding = this.this$0.mPrimaryOrientation.getStartAfterPadding();
        int endAfterPadding = this.this$0.mPrimaryOrientation.getEndAfterPadding();
        byte octet;
        if (number2 > number) {
            octet = 1;
        } else {
            octet = -1;
        }

        for (; number != number2; number += octet) {
            View view = (View)this.mViews.get(number);
            int decoratedStart = this.this$0.mPrimaryOrientation.getDecoratedStart(view);
            int decoratedEnd = this.this$0.mPrimaryOrientation.getDecoratedEnd(view);
            boolean flag4 = false;
            boolean flag5;
            if (flag3 ? decoratedStart > endAfterPadding : decoratedStart >= endAfterPadding) {
                flag5 = false;
            } else {
                flag5 = true;
            }

            if (flag3 ? decoratedEnd >= startAfterPadding : decoratedEnd > startAfterPadding) {
                flag4 = true;
            }

            if (flag5 && flag4) {
                if (flag && flag2) {
                    if (decoratedStart >= startAfterPadding && decoratedEnd <= endAfterPadding) {
                        return this.this$0.getPosition(view);
                    }
                } else {
                    if (flag2) {
                        return this.this$0.getPosition(view);
                    }

                    if (decoratedStart < startAfterPadding || decoratedEnd > endAfterPadding) {
                        return this.this$0.getPosition(view);
                    }
                }
            }
        }

        return -1;
    }

    public int findOnePartiallyVisibleChild(int number, int number2, boolean flag) {
        return this.findOnePartiallyOrCompletelyVisibleChild(number, number2, false, false, flag);
    }

    public int findOneVisibleChild(int number, int number2, boolean flag) {
        return this.findOnePartiallyOrCompletelyVisibleChild(number, number2, flag, true, false);
    }

    public int getDeletedSize() {
        return this.mDeletedSize;
    }

    public int getEndLine() {
        int mCachedEnd = this.mCachedEnd;
        if (mCachedEnd != Integer.MIN_VALUE) {
            return mCachedEnd;
        } else {
            this.calculateCachedEnd();
            return this.mCachedEnd;
        }
    }

    public int getEndLine(int number) {
        int mCachedEnd = this.mCachedEnd;
        if (mCachedEnd != Integer.MIN_VALUE) {
            return mCachedEnd;
        } else if (this.mViews.size() == 0) {
            return number;
        } else {
            this.calculateCachedEnd();
            return this.mCachedEnd;
        }
    }

    public View getFocusableViewAfter(int number, int number2) {
        View view = null;
        View view2 = null;
        if (number2 == -1) {
            int number3 = this.mViews.size();
            number2 = 0;
            view = view2;

            while (true) {
                view2 = view;
                if (number2 >= number3) {
                    break;
                }

                View view3 = (View)this.mViews.get(number2);
                StaggeredGridLayoutManager staggeredGridLayoutManager = this.this$0;
                if (staggeredGridLayoutManager.mReverseLayout) {
                    view2 = view;
                    if (staggeredGridLayoutManager.getPosition(view3) <= number) {
                        break;
                    }
                }

                StaggeredGridLayoutManager staggeredGridLayoutManager2 = this.this$0;
                if (!staggeredGridLayoutManager2.mReverseLayout && staggeredGridLayoutManager2.getPosition(view3) >= number) {
                    view2 = view;
                    break;
                }

                view2 = view;
                if (!view3.hasFocusable()) {
                    break;
                }

                number2++;
                view = view3;
            }
        } else {
            number2 = this.mViews.size() - 1;

            while (true) {
                view2 = view;
                if (number2 < 0) {
                    break;
                }

                View view4 = (View)this.mViews.get(number2);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = this.this$0;
                if (staggeredGridLayoutManager3.mReverseLayout) {
                    view2 = view;
                    if (staggeredGridLayoutManager3.getPosition(view4) >= number) {
                        break;
                    }
                }

                StaggeredGridLayoutManager staggeredGridLayoutManager4 = this.this$0;
                if (!staggeredGridLayoutManager4.mReverseLayout && staggeredGridLayoutManager4.getPosition(view4) <= number) {
                    view2 = view;
                    break;
                }

                view2 = view;
                if (!view4.hasFocusable()) {
                    break;
                }

                number2--;
                view = view4;
            }
        }

        return view2;
    }

    public StaggeredGridLayoutManager$LayoutParams getLayoutParams(View view) {
        return (StaggeredGridLayoutManager$LayoutParams)view.getLayoutParams();
    }

    public int getStartLine() {
        int mCachedStart = this.mCachedStart;
        if (mCachedStart != Integer.MIN_VALUE) {
            return mCachedStart;
        } else {
            this.calculateCachedStart();
            return this.mCachedStart;
        }
    }

    public int getStartLine(int number) {
        int mCachedStart = this.mCachedStart;
        if (mCachedStart != Integer.MIN_VALUE) {
            return mCachedStart;
        } else if (this.mViews.size() == 0) {
            return number;
        } else {
            this.calculateCachedStart();
            return this.mCachedStart;
        }
    }

    public void invalidateCache() {
        this.mCachedStart = Integer.MIN_VALUE;
        this.mCachedEnd = Integer.MIN_VALUE;
    }

    public void onOffset(int number) {
        int mCachedStart = this.mCachedStart;
        if (mCachedStart != Integer.MIN_VALUE) {
            this.mCachedStart = mCachedStart + number;
        }

        mCachedStart = this.mCachedEnd;
        if (mCachedStart != Integer.MIN_VALUE) {
            this.mCachedEnd = mCachedStart + number;
        }
    }

    public void popEnd() {
        int number = this.mViews.size();
        View view = (View)this.mViews.remove(number - 1);
        StaggeredGridLayoutManager$LayoutParams layoutParams = this.getLayoutParams(view);
        layoutParams.mSpan = null;
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            this.mDeletedSize = this.mDeletedSize - this.this$0.mPrimaryOrientation.getDecoratedMeasurement(view);
        }

        if (number == 1) {
            this.mCachedStart = Integer.MIN_VALUE;
        }

        this.mCachedEnd = Integer.MIN_VALUE;
    }

    public void popStart() {
        View view = (View)this.mViews.remove(0);
        StaggeredGridLayoutManager$LayoutParams layoutParams = this.getLayoutParams(view);
        layoutParams.mSpan = null;
        if (this.mViews.size() == 0) {
            this.mCachedEnd = Integer.MIN_VALUE;
        }

        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            this.mDeletedSize = this.mDeletedSize - this.this$0.mPrimaryOrientation.getDecoratedMeasurement(view);
        }

        this.mCachedStart = Integer.MIN_VALUE;
    }

    public void prependToSpan(View view) {
        StaggeredGridLayoutManager$LayoutParams layoutParams = this.getLayoutParams(view);
        layoutParams.mSpan = this;
        this.mViews.add(0, view);
        this.mCachedStart = Integer.MIN_VALUE;
        if (this.mViews.size() == 1) {
            this.mCachedEnd = Integer.MIN_VALUE;
        }

        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            this.mDeletedSize = this.mDeletedSize + this.this$0.mPrimaryOrientation.getDecoratedMeasurement(view);
        }
    }

    public void setLine(int mCachedStart) {
        this.mCachedStart = mCachedStart;
        this.mCachedEnd = mCachedStart;
    }
}
