package androidx.recyclerview.widget;

/** LinearLayoutManager.java */
class LinearLayoutManager$AnchorInfo {
    int mCoordinate;
    boolean mLayoutFromEnd;
    androidx.recyclerview.widget.OrientationHelper mOrientationHelper;
    int mPosition;
    boolean mValid;

    public LinearLayoutManager$AnchorInfo() {
        this.reset();
    }

    public void assignCoordinateFromPadding() {
        boolean flag = this.mLayoutFromEnd;
        if (!flag) {
            androidx.recyclerview.widget.OrientationHelper orientationHelper = this.mOrientationHelper;
            int value = orientationHelper.getStartAfterPadding();
            this.mCoordinate = value;
            return;
        }
        androidx.recyclerview.widget.OrientationHelper orientationHelper2 = this.mOrientationHelper;
        int value2 = orientationHelper2.getEndAfterPadding();
        this.mCoordinate = value2;
    }

    public void assignFromView(android.view.View view, int value) {
        boolean flag = this.mLayoutFromEnd;
        if (!flag) {
            androidx.recyclerview.widget.OrientationHelper orientationHelper = this.mOrientationHelper;
            int value2 = orientationHelper.getDecoratedStart(view);
            this.mCoordinate = value2;
            this.mPosition = value;
            return;
        }
        androidx.recyclerview.widget.OrientationHelper orientationHelper2 = this.mOrientationHelper;
        int value3 = orientationHelper2.getDecoratedEnd(view);
        androidx.recyclerview.widget.OrientationHelper orientationHelper3 = this.mOrientationHelper;
        int value4 = orientationHelper3.getTotalSpaceChange();
        int value5 = (value3 + value4);
        this.mCoordinate = value5;
        this.mPosition = value;
    }

    public void assignFromViewAndKeepVisibleRect(android.view.View view, int value) {
        androidx.recyclerview.widget.OrientationHelper orientationHelper = this.mOrientationHelper;
        int value2 = orientationHelper.getTotalSpaceChange();
        if (value2 < 0) {
            this.mPosition = value;
            boolean flag = this.mLayoutFromEnd;
            if (!flag) {
                androidx.recyclerview.widget.OrientationHelper orientationHelper2 = this.mOrientationHelper;
                int value3 = orientationHelper2.getDecoratedStart(view);
                androidx.recyclerview.widget.OrientationHelper orientationHelper3 = this.mOrientationHelper;
                int value4 = orientationHelper3.getStartAfterPadding();
                int value5 = (value3 - value4);
                this.mCoordinate = value3;
                if (value5 <= 0) {
                    return;
                }
                androidx.recyclerview.widget.OrientationHelper orientationHelper4 = this.mOrientationHelper;
                int value6 = orientationHelper4.getDecoratedMeasurement(view);
                int value7 = (value3 + value6);
                androidx.recyclerview.widget.OrientationHelper orientationHelper5 = this.mOrientationHelper;
                int value8 = orientationHelper5.getEndAfterPadding();
                int value9 = (value8 - value2);
                androidx.recyclerview.widget.OrientationHelper orientationHelper6 = this.mOrientationHelper;
                int value10 = orientationHelper6.getDecoratedEnd(view);
                int value11 = (value9 - value10);
                androidx.recyclerview.widget.OrientationHelper orientationHelper7 = this.mOrientationHelper;
                int value12 = orientationHelper7.getEndAfterPadding();
                int value13 = Math.min(0, value11);
                int value14 = (value12 - value13);
                int value15 = (value14 - value7);
                if (value15 >= 0) {
                    return;
                }
                int value16 = this.mCoordinate;
                int value17 = -value15;
                int value18 = Math.min(value5, value17);
                int value19 = (value16 - value18);
                this.mCoordinate = value19;
                return;
            }
            androidx.recyclerview.widget.OrientationHelper orientationHelper8 = this.mOrientationHelper;
            int value20 = orientationHelper8.getEndAfterPadding();
            int value21 = (value20 - value2);
            androidx.recyclerview.widget.OrientationHelper orientationHelper9 = this.mOrientationHelper;
            int value22 = orientationHelper9.getDecoratedEnd(view);
            int value23 = (value21 - value22);
            androidx.recyclerview.widget.OrientationHelper orientationHelper10 = this.mOrientationHelper;
            int value24 = orientationHelper10.getEndAfterPadding();
            int value25 = (value24 - value23);
            this.mCoordinate = value25;
            if (value23 <= 0) {
                return;
            }
            androidx.recyclerview.widget.OrientationHelper orientationHelper11 = this.mOrientationHelper;
            int value26 = orientationHelper11.getDecoratedMeasurement(view);
            int value27 = this.mCoordinate;
            int value28 = (value27 - value26);
            androidx.recyclerview.widget.OrientationHelper orientationHelper12 = this.mOrientationHelper;
            int value29 = orientationHelper12.getStartAfterPadding();
            androidx.recyclerview.widget.OrientationHelper orientationHelper13 = this.mOrientationHelper;
            int value30 = orientationHelper13.getDecoratedStart(view);
            int value31 = (value30 - value29);
            int value32 = Math.min(value31, 0);
            int value33 = (value29 + value32);
            int value34 = (value28 - value33);
            if (value34 >= 0) {
                return;
            }
            int value35 = this.mCoordinate;
            int value36 = -value34;
            int value37 = Math.min(value23, value36);
            int value38 = (value35 + value37);
            this.mCoordinate = value38;
            return;
        }
        this.assignFromView(view, value);
    }

    public boolean isViewValidAsAnchor(android.view.View view, androidx.recyclerview.widget.RecyclerView$State state) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        boolean flag = layoutParams2.isItemRemoved();
        if (flag) {
            return false;
        }
        int value = layoutParams2.getViewLayoutPosition();
        if (value < 0) {
            return false;
        }
        int value2 = layoutParams2.getViewLayoutPosition();
        int value3 = state.getItemCount();
        if (value2 >= value3) {
            return false;
        }
        return true;
    }

    public void reset() {
        this.mPosition = -1;
        this.mCoordinate = -2147483648;
        this.mLayoutFromEnd = false;
        this.mValid = false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnchorInfo{mPosition=");
        int value = this.mPosition;
        stringBuilder.append(value);
        stringBuilder.append(", mCoordinate=");
        int value2 = this.mCoordinate;
        stringBuilder.append(value2);
        stringBuilder.append(", mLayoutFromEnd=");
        boolean flag = this.mLayoutFromEnd;
        stringBuilder.append(flag);
        stringBuilder.append(", mValid=");
        boolean flag2 = this.mValid;
        stringBuilder.append(flag2);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
