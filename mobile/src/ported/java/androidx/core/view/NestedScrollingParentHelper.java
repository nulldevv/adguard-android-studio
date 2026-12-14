package androidx.core.view;

/** NestedScrollingParentHelper.java */
public class NestedScrollingParentHelper {
    private int mNestedScrollAxesNonTouch;
    private int mNestedScrollAxesTouch;

    public NestedScrollingParentHelper(android.view.ViewGroup viewGroup) {}

    public int getNestedScrollAxes() {
        int value = this.mNestedScrollAxesTouch;
        int value2 = this.mNestedScrollAxesNonTouch;
        return (value | value2);
    }

    public void onNestedScrollAccepted(android.view.View view, android.view.View view2, int value) {
        this.onNestedScrollAccepted(view, view2, value, 0);
    }

    public void onNestedScrollAccepted(android.view.View view, android.view.View view2, int value, int value2) {
        if (value2 != 1) {
            this.mNestedScrollAxesTouch = value;
            return;
        }
        this.mNestedScrollAxesNonTouch = value;
    }

    public void onStopNestedScroll(android.view.View view) {
        this.onStopNestedScroll(view, 0);
    }

    public void onStopNestedScroll(android.view.View view, int value) {
        if (value != 1) {
            this.mNestedScrollAxesTouch = 0;
            return;
        }
        this.mNestedScrollAxesNonTouch = 0;
    }
}
