package androidx.customview.widget;

/** FocusStrategy.java */
class FocusStrategy$SequentialComparator implements java.util.Comparator {
    private final androidx.customview.widget.FocusStrategy$BoundsAdapter mAdapter;
    private final boolean mIsLayoutRtl;
    private final android.graphics.Rect mTemp1;
    private final android.graphics.Rect mTemp2;

    public FocusStrategy$SequentialComparator(boolean flag, androidx.customview.widget.FocusStrategy$BoundsAdapter boundsAdapter) {
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mTemp1 = rect;
        android.graphics.Rect rect2 = new android.graphics.Rect();
        this.mTemp2 = rect2;
        this.mIsLayoutRtl = flag;
        this.mAdapter = boundsAdapter;
    }

    public int compare(Object object, Object object2) {
        android.graphics.Rect rect = this.mTemp1;
        android.graphics.Rect rect2 = this.mTemp2;
        androidx.customview.widget.FocusStrategy$BoundsAdapter boundsAdapter = this.mAdapter;
        boundsAdapter.obtainBounds(object, rect);
        androidx.customview.widget.FocusStrategy$BoundsAdapter boundsAdapter2 = this.mAdapter;
        boundsAdapter2.obtainBounds(object2, rect2);
        int value = rect.top;
        int value2 = rect2.top;
        if (value >= value2) {
            if (value <= value2) {
                int value3 = rect.left;
                int value4 = rect2.left;
                if (value3 >= value4) {
                    if (value3 <= value4) {
                        int value5 = rect.bottom;
                        int value6 = rect2.bottom;
                        if (value5 >= value6) {
                            if (value5 <= value6) {
                                int value7 = rect.right;
                                int value8 = rect2.right;
                                if (value7 >= value8) {
                                    if (value7 <= value8) {
                                        return 0;
                                    }
                                    boolean flag = this.mIsLayoutRtl;
                                    if (!flag) {
                                        return 1;
                                    }
                                    return -1;
                                }
                                boolean flag2 = this.mIsLayoutRtl;
                                if (!flag2) {
                                    return -1;
                                }
                                return 1;
                            }
                            return 1;
                        }
                        return -1;
                    }
                    boolean flag3 = this.mIsLayoutRtl;
                    if (!flag3) {
                        return 1;
                    }
                    return -1;
                }
                boolean flag4 = this.mIsLayoutRtl;
                if (!flag4) {
                    return -1;
                }
                return 1;
            }
            return 1;
        }
        return -1;
    }
}
