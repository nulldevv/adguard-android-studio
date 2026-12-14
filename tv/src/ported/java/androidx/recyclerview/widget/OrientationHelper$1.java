package androidx.recyclerview.widget;

/** OrientationHelper.java */
final class OrientationHelper$1 extends androidx.recyclerview.widget.OrientationHelper {
    public OrientationHelper$1(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager) {
        super(layoutManager, (androidx.recyclerview.widget.OrientationHelper$1) null);
    }

    public int getDecoratedEnd(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getDecoratedRight(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        return (value + value2);
    }

    public int getDecoratedMeasurement(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getDecoratedMeasuredWidth(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
        int value3 = (value + value2);
        int value4 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        return (value3 + value4);
    }

    public int getDecoratedMeasurementInOther(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getDecoratedMeasuredHeight(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        int value3 = (value + value2);
        int value4 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        return (value3 + value4);
    }

    public int getDecoratedStart(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getDecoratedLeft(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
        return (value - value2);
    }

    public int getEnd() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getWidth();
    }

    public int getEndAfterPadding() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getWidth();
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = this.mLayoutManager;
        int value2 = layoutManager2.getPaddingRight();
        return (value - value2);
    }

    public int getEndPadding() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getPaddingRight();
    }

    public int getMode() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getWidthMode();
    }

    public int getModeInOther() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getHeightMode();
    }

    public int getStartAfterPadding() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getPaddingLeft();
    }

    public int getTotalSpace() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getWidth();
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = this.mLayoutManager;
        int value2 = layoutManager2.getPaddingLeft();
        int value3 = (value - value2);
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager3 = this.mLayoutManager;
        int value4 = layoutManager3.getPaddingRight();
        return (value3 - value4);
    }

    public int getTransformedEndWithDecoration(android.view.View view) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        android.graphics.Rect rect = this.mTmpRect;
        layoutManager.getTransformedBoundingBox(view, true, rect);
        android.graphics.Rect rect2 = this.mTmpRect;
        return rect2.right;
    }

    public int getTransformedStartWithDecoration(android.view.View view) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        android.graphics.Rect rect = this.mTmpRect;
        layoutManager.getTransformedBoundingBox(view, true, rect);
        android.graphics.Rect rect2 = this.mTmpRect;
        return rect2.left;
    }

    public void offsetChild(android.view.View view, int value) {
        view.offsetLeftAndRight(value);
    }

    public void offsetChildren(int value) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        layoutManager.offsetChildrenHorizontal(value);
    }
}
