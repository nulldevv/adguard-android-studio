package androidx.recyclerview.widget;

/** LayoutState.java */
class LayoutState {
    static final int INVALID_LAYOUT = -2147483648;
    static final int ITEM_DIRECTION_HEAD = -1;
    static final int ITEM_DIRECTION_TAIL = 1;
    static final int LAYOUT_END = 1;
    static final int LAYOUT_START = -1;
    int mAvailable;
    int mCurrentPosition;
    int mEndLine;
    boolean mInfinite;
    int mItemDirection;
    int mLayoutDirection;
    boolean mRecycle;
    int mStartLine;
    boolean mStopInFocusable;

    public LayoutState() {
        this.mRecycle = true;
        this.mStartLine = 0;
        this.mEndLine = 0;
    }

    public boolean hasMore(androidx.recyclerview.widget.RecyclerView$State state) {
        int value = this.mCurrentPosition;
        if (value < 0) {
            return false;
        }
        int value2 = state.getItemCount();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public android.view.View next(androidx.recyclerview.widget.RecyclerView$Recycler recycler) {
        int value = this.mCurrentPosition;
        android.view.View view = recycler.getViewForPosition(value);
        int value2 = this.mCurrentPosition;
        int value3 = this.mItemDirection;
        int value4 = (value2 + value3);
        this.mCurrentPosition = value4;
        return view;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LayoutState{mAvailable=");
        int value = this.mAvailable;
        stringBuilder.append(value);
        stringBuilder.append(", mCurrentPosition=");
        int value2 = this.mCurrentPosition;
        stringBuilder.append(value2);
        stringBuilder.append(", mItemDirection=");
        int value3 = this.mItemDirection;
        stringBuilder.append(value3);
        stringBuilder.append(", mLayoutDirection=");
        int value4 = this.mLayoutDirection;
        stringBuilder.append(value4);
        stringBuilder.append(", mStartLine=");
        int value5 = this.mStartLine;
        stringBuilder.append(value5);
        stringBuilder.append(", mEndLine=");
        int value6 = this.mEndLine;
        stringBuilder.append(value6);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
