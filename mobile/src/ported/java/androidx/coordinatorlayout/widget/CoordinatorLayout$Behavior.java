package androidx.coordinatorlayout.widget;

/** CoordinatorLayout.java */
public abstract class CoordinatorLayout$Behavior {
    public CoordinatorLayout$Behavior() {}

    public CoordinatorLayout$Behavior(android.content.Context context, android.util.AttributeSet attributeSet) {}

    public static Object getTag(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams2 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) layoutParams;
        return layoutParams2.mBehaviorTag;
    }

    public static void setTag(android.view.View view, Object object) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams2 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) layoutParams;
        layoutParams2.mBehaviorTag = object;
    }

    public boolean blocksInteractionBelow(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
        float value = this.getScrimOpacity(coordinatorLayout, view);
        int value2 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
        if (value2 <= 0) {
            return false;
        }
        return true;
    }

    public boolean getInsetDodgeRect(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.graphics.Rect rect) {
        return false;
    }

    public int getScrimColor(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
        return -16777216;
    }

    public float getScrimOpacity(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
        return 0.0f;
    }

    public boolean layoutDependsOn(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        return false;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        return windowInsetsCompat;
    }

    public void onAttachedToLayoutParams(androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams) {

    }

    public boolean onDependentViewChanged(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        return false;
    }

    public void onDependentViewRemoved(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {

    }

    public void onDetachedFromLayoutParams() {

    }

    public boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
        return false;
    }

    public boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int value) {
        return false;
    }

    public boolean onMeasureChild(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int value, int value2, int value3, int value4) {
        return false;
    }

    public boolean onNestedFling(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, float value, float value2, boolean flag) {
        return false;
    }

    public boolean onNestedPreFling(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, float value, float value2) {
        return false;
    }

    public void onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int value, int value2, int[] array) {

    }

    public void onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int value, int value2, int[] array, int value3) {
        if (value3 != 0) {
            return;
        }
        this.onNestedPreScroll(coordinatorLayout, view, view2, value, value2, array);
    }

    public void onNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int value, int value2, int value3, int value4) {

    }

    public void onNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int value, int value2, int value3, int value4, int value5) {
        if (value5 != 0) {
            return;
        }
        this.onNestedScroll(coordinatorLayout, view, view2, value, value2, value3, value4);
    }

    public void onNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int value, int value2, int value3, int value4, int value5, int[] array) {
        int value6 = array[0];
        int value7 = (value6 + value3);
        array[0] = value7;
        int value8 = array[1];
        int value9 = (value8 + value4);
        array[1] = value9;
        this.onNestedScroll(coordinatorLayout, view, view2, value, value2, value3, value4, value5);
    }

    public void onNestedScrollAccepted(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int value) {

    }

    public void onNestedScrollAccepted(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int value, int value2) {
        if (value2 != 0) {
            return;
        }
        this.onNestedScrollAccepted(coordinatorLayout, view, view2, view3, value);
    }

    public boolean onRequestChildRectangleOnScreen(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.graphics.Rect rect, boolean flag) {
        return false;
    }

    public void onRestoreInstanceState(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.os.Parcelable parcelable) {

    }

    public android.os.Parcelable onSaveInstanceState(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
        android.view.AbsSavedState absSavedState = android.view.View.BaseSavedState.EMPTY_STATE;
        return absSavedState;
    }

    public boolean onStartNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int value) {
        return false;
    }

    public boolean onStartNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, android.view.View view3, int value, int value2) {
        if (value2 != 0) {
            return false;
        }
        return this.onStartNestedScroll(coordinatorLayout, view, view2, view3, value);
    }

    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {

    }

    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2, int value) {
        if (value != 0) {
            return;
        }
        this.onStopNestedScroll(coordinatorLayout, view, view2);
    }

    public boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
        return false;
    }
}
