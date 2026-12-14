package androidx.recyclerview.widget;

/** OrientationHelper.java */
final class OrientationHelper$2 extends androidx.recyclerview.widget.OrientationHelper {
    public OrientationHelper$2(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager) {
        super(layoutManager, (androidx.recyclerview.widget.OrientationHelper$1) null);
    }

    public int getDecoratedEnd(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getDecoratedBottom(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        return (value + value2);
    }

    public int getDecoratedMeasurement(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getDecoratedMeasuredHeight(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        int value3 = (value + value2);
        int value4 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        return (value3 + value4);
    }

    public int getDecoratedMeasurementInOther(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getDecoratedMeasuredWidth(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
        int value3 = (value + value2);
        int value4 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        return (value3 + value4);
    }

    public int getDecoratedStart(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getDecoratedTop(view);
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        return (value - value2);
    }

    public int getEnd() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getHeight();
    }

    public int getEndAfterPadding() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getHeight();
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = this.mLayoutManager;
        int value2 = layoutManager2.getPaddingBottom();
        return (value - value2);
    }

    public int getEndPadding() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getPaddingBottom();
    }

    public int getMode() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getHeightMode();
    }

    public int getModeInOther() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getWidthMode();
    }

    public int getStartAfterPadding() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        return layoutManager.getPaddingTop();
    }

    public int getTotalSpace() {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        int value = layoutManager.getHeight();
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = this.mLayoutManager;
        int value2 = layoutManager2.getPaddingTop();
        int value3 = (value - value2);
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager3 = this.mLayoutManager;
        int value4 = layoutManager3.getPaddingBottom();
        return (value3 - value4);
    }

    public int getTransformedEndWithDecoration(android.view.View view) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        android.graphics.Rect rect = this.mTmpRect;
        layoutManager.getTransformedBoundingBox(view, true, rect);
        android.graphics.Rect rect2 = this.mTmpRect;
        return rect2.bottom;
    }

    public int getTransformedStartWithDecoration(android.view.View view) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        android.graphics.Rect rect = this.mTmpRect;
        layoutManager.getTransformedBoundingBox(view, true, rect);
        android.graphics.Rect rect2 = this.mTmpRect;
        return rect2.top;
    }

    public void offsetChild(android.view.View view, int value) {
        view.offsetTopAndBottom(value);
    }

    public void offsetChildren(int value) {
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.mLayoutManager;
        layoutManager.offsetChildrenVertical(value);
    }
}
