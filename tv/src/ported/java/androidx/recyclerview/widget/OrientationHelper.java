package androidx.recyclerview.widget;

/** OrientationHelper.java */
public abstract class OrientationHelper {
    public static final int HORIZONTAL = 0;
    private static final int INVALID_SIZE = -2147483648;
    public static final int VERTICAL = 1;
    private int mLastTotalSpace;
    protected final androidx.recyclerview.widget.RecyclerView$LayoutManager mLayoutManager;
    final android.graphics.Rect mTmpRect;

    private OrientationHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager) {
        this.mLastTotalSpace = -2147483648;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mTmpRect = rect;
        this.mLayoutManager = layoutManager;
    }

    public OrientationHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager, androidx.recyclerview.widget.OrientationHelper$1 item) {
        this(layoutManager);
    }

    public static androidx.recyclerview.widget.OrientationHelper createHorizontalHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager) {
        androidx.recyclerview.widget.OrientationHelper$1 item = new androidx.recyclerview.widget.OrientationHelper$1(layoutManager);
        return item;
    }

    public static androidx.recyclerview.widget.OrientationHelper createOrientationHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager, int value) {
        if (value == 0) {
            return androidx.recyclerview.widget.OrientationHelper.createHorizontalHelper(layoutManager);
        }
        if (value != 1) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("invalid orientation");
            throw illegalArgumentException;
        }
        return androidx.recyclerview.widget.OrientationHelper.createVerticalHelper(layoutManager);
    }

    public static androidx.recyclerview.widget.OrientationHelper createVerticalHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager) {
        androidx.recyclerview.widget.OrientationHelper$2 item = new androidx.recyclerview.widget.OrientationHelper$2(layoutManager);
        return item;
    }

    public abstract int getDecoratedEnd(android.view.View view);

    public abstract int getDecoratedMeasurement(android.view.View view);

    public abstract int getDecoratedMeasurementInOther(android.view.View view);

    public abstract int getDecoratedStart(android.view.View view);

    public abstract int getEnd();

    public abstract int getEndAfterPadding();

    public abstract int getEndPadding();

    public androidx.recyclerview.widget.RecyclerView$LayoutManager getLayoutManager() {
        return this.mLayoutManager;
    }

    public abstract int getMode();

    public abstract int getModeInOther();

    public abstract int getStartAfterPadding();

    public abstract int getTotalSpace();

    public int getTotalSpaceChange() {
        int value = this.mLastTotalSpace;
        if (-2147483648 != value) {
            int value2 = this.getTotalSpace();
            int value3 = this.mLastTotalSpace;
            return (value2 - value3);
        }
        return 0;
    }

    public abstract int getTransformedEndWithDecoration(android.view.View view);

    public abstract int getTransformedStartWithDecoration(android.view.View view);

    public abstract void offsetChild(android.view.View view, int value);

    public abstract void offsetChildren(int value);

    public void onLayoutComplete() {
        int value = this.getTotalSpace();
        this.mLastTotalSpace = value;
    }
}
