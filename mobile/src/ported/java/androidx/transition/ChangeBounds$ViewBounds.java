package androidx.transition;

/** ChangeBounds.java */
class ChangeBounds$ViewBounds {
    private int mBottom;
    private int mBottomRightCalls;
    private int mLeft;
    private int mRight;
    private int mTop;
    private int mTopLeftCalls;
    private android.view.View mView;

    public ChangeBounds$ViewBounds(android.view.View view) {
        this.mView = view;
    }

    private void setLeftTopRightBottom() {
        android.view.View view = this.mView;
        int value = this.mLeft;
        int value2 = this.mTop;
        int value3 = this.mRight;
        int value4 = this.mBottom;
        androidx.transition.ViewUtils.setLeftTopRightBottom(view, value, value2, value3, value4);
        this.mTopLeftCalls = 0;
        this.mBottomRightCalls = 0;
    }

    public void setBottomRight(android.graphics.PointF pointF) {
        float value = pointF.x;
        int value2 = Math.round(value);
        this.mRight = value2;
        float value3 = pointF.y;
        int value4 = Math.round(value3);
        this.mBottom = value4;
        int value5 = this.mBottomRightCalls;
        int value6 = (value5 + 1);
        this.mBottomRightCalls = value6;
        int value7 = this.mTopLeftCalls;
        if (value7 != value6) {
            return;
        }
        this.setLeftTopRightBottom();
    }

    public void setTopLeft(android.graphics.PointF pointF) {
        float value = pointF.x;
        int value2 = Math.round(value);
        this.mLeft = value2;
        float value3 = pointF.y;
        int value4 = Math.round(value3);
        this.mTop = value4;
        int value5 = this.mTopLeftCalls;
        int value6 = (value5 + 1);
        this.mTopLeftCalls = value6;
        int value7 = this.mBottomRightCalls;
        if (value6 != value7) {
            return;
        }
        this.setLeftTopRightBottom();
    }
}
