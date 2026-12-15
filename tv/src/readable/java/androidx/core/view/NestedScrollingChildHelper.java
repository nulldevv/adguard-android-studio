package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

public class NestedScrollingChildHelper {
    private boolean mIsNestedScrollingEnabled;
    private ViewParent mNestedScrollingParentNonTouch;
    private ViewParent mNestedScrollingParentTouch;
    private int[] mTempNestedScrollConsumed;
    private final View mView;

    public NestedScrollingChildHelper(View mView) {
        this.mView = mView;
    }

    private boolean dispatchNestedScrollInternal(int number, int number2, int number3, int number4, int[] indices, int number5, int[] tempNestedScrollConsumed) {
        if (this.isNestedScrollingEnabled()) {
            ViewParent nestedScrollingParentForType = this.getNestedScrollingParentForType(number5);
            if (nestedScrollingParentForType == null) {
                return false;
            }

            if (number != 0 || number2 != 0 || number3 != 0 || number4 != 0) {
                int number6;
                int number7;
                if (indices != null) {
                    this.mView.getLocationInWindow(indices);
                    number7 = indices[0];
                    int number8 = indices[1];
                    number6 = number7;
                    number7 = number8;
                } else {
                    number6 = 0;
                    number7 = 0;
                }

                if (tempNestedScrollConsumed == null) {
                    tempNestedScrollConsumed = this.getTempNestedScrollConsumed();
                    tempNestedScrollConsumed[0] = 0;
                    tempNestedScrollConsumed[1] = 0;
                }

                ViewParentCompat.onNestedScroll(nestedScrollingParentForType, this.mView, number, number2, number3, number4, number5, tempNestedScrollConsumed);
                if (indices != null) {
                    this.mView.getLocationInWindow(indices);
                    indices[0] -= number6;
                    indices[1] -= number7;
                }

                return true;
            }

            if (indices != null) {
                indices[0] = 0;
                indices[1] = 0;
            }
        }

        return false;
    }

    private ViewParent getNestedScrollingParentForType(int number) {
        if (number != 0) {
            return number != 1 ? null : this.mNestedScrollingParentNonTouch;
        } else {
            return this.mNestedScrollingParentTouch;
        }
    }

    private int[] getTempNestedScrollConsumed() {
        if (this.mTempNestedScrollConsumed == null) {
            this.mTempNestedScrollConsumed = new int[2];
        }

        return this.mTempNestedScrollConsumed;
    }

    private void setNestedScrollingParentForType(int number, ViewParent mNestedScrollingParentNonTouch) {
        if (number != 0) {
            if (number == 1) {
                this.mNestedScrollingParentNonTouch = mNestedScrollingParentNonTouch;
            }
        } else {
            this.mNestedScrollingParentTouch = mNestedScrollingParentNonTouch;
        }
    }

    public boolean dispatchNestedFling(float amount, float amount2, boolean flag) {
        if (this.isNestedScrollingEnabled()) {
            ViewParent nestedScrollingParentForType = this.getNestedScrollingParentForType(0);
            if (nestedScrollingParentForType != null) {
                return ViewParentCompat.onNestedFling(nestedScrollingParentForType, this.mView, amount, amount2, flag);
            }
        }

        return false;
    }

    public boolean dispatchNestedPreFling(float amount, float amount2) {
        if (this.isNestedScrollingEnabled()) {
            ViewParent nestedScrollingParentForType = this.getNestedScrollingParentForType(0);
            if (nestedScrollingParentForType != null) {
                return ViewParentCompat.onNestedPreFling(nestedScrollingParentForType, this.mView, amount, amount2);
            }
        }

        return false;
    }

    public boolean dispatchNestedPreScroll(int number, int number2, int[] indices, int[] indices2) {
        return this.dispatchNestedPreScroll(number, number2, indices, indices2, 0);
    }

    public boolean dispatchNestedPreScroll(int number, int number2, int[] indices, int[] indices2, int number3) {
        boolean flag = this.isNestedScrollingEnabled();
        boolean flag2 = false;
        boolean flag3 = flag2;
        if (flag) {
            ViewParent nestedScrollingParentForType = this.getNestedScrollingParentForType(number3);
            if (nestedScrollingParentForType == null) {
                return false;
            }

            if (number == 0 && number2 == 0) {
                flag3 = flag2;
                if (indices2 != null) {
                    indices2[0] = 0;
                    indices2[1] = 0;
                    flag3 = flag2;
                }
            } else {
                int number4;
                int number5;
                if (indices2 != null) {
                    this.mView.getLocationInWindow(indices2);
                    number5 = indices2[0];
                    int number6 = indices2[1];
                    number4 = number5;
                    number5 = number6;
                } else {
                    number4 = 0;
                    number5 = 0;
                }

                int[] tempNestedScrollConsumed = indices;
                if (indices == null) {
                    tempNestedScrollConsumed = this.getTempNestedScrollConsumed();
                }

                tempNestedScrollConsumed[0] = 0;
                tempNestedScrollConsumed[1] = 0;
                ViewParentCompat.onNestedPreScroll(nestedScrollingParentForType, this.mView, number, number2, tempNestedScrollConsumed, number3);
                if (indices2 != null) {
                    this.mView.getLocationInWindow(indices2);
                    indices2[0] -= number4;
                    indices2[1] -= number5;
                }

                if (tempNestedScrollConsumed[0] == 0 && tempNestedScrollConsumed[1] == 0) {
                    return flag2;
                }

                flag3 = true;
            }
        }

        return flag3;
    }

    public void dispatchNestedScroll(int number, int number2, int number3, int number4, int[] indices, int number5, int[] indices2) {
        this.dispatchNestedScrollInternal(number, number2, number3, number4, indices, number5, indices2);
    }

    public boolean dispatchNestedScroll(int number, int number2, int number3, int number4, int[] indices) {
        return this.dispatchNestedScrollInternal(number, number2, number3, number4, indices, 0, null);
    }

    public boolean dispatchNestedScroll(int number, int number2, int number3, int number4, int[] indices, int number5) {
        return this.dispatchNestedScrollInternal(number, number2, number3, number4, indices, number5, null);
    }

    public boolean hasNestedScrollingParent() {
        return this.hasNestedScrollingParent(0);
    }

    public boolean hasNestedScrollingParent(int number) {
        boolean flag = this.getNestedScrollingParentForType(number) != null;

        return flag;
    }

    public boolean isNestedScrollingEnabled() {
        return this.mIsNestedScrollingEnabled;
    }

    public void onDetachedFromWindow() {
        ViewCompat.stopNestedScroll(this.mView);
    }

    public void onStopNestedScroll(View view) {
        ViewCompat.stopNestedScroll(this.mView);
    }

    public void setNestedScrollingEnabled(boolean mIsNestedScrollingEnabled) {
        if (this.mIsNestedScrollingEnabled) {
            ViewCompat.stopNestedScroll(this.mView);
        }

        this.mIsNestedScrollingEnabled = mIsNestedScrollingEnabled;
    }

    public boolean startNestedScroll(int number) {
        return this.startNestedScroll(number, 0);
    }

    public boolean startNestedScroll(int number, int number2) {
        if (this.hasNestedScrollingParent(number2)) {
            return true;
        } else {
            if (this.isNestedScrollingEnabled()) {
                ViewParent parent = this.mView.getParent();

                for (View mView = this.mView; parent != null; parent = parent.getParent()) {
                    if (ViewParentCompat.onStartNestedScroll(parent, mView, this.mView, number, number2)) {
                        this.setNestedScrollingParentForType(number2, parent);
                        ViewParentCompat.onNestedScrollAccepted(parent, mView, this.mView, number, number2);
                        return true;
                    }

                    if (parent instanceof View) {
                        mView = (View)parent;
                    }
                }
            }

            return false;
        }
    }

    public void stopNestedScroll() {
        this.stopNestedScroll(0);
    }

    public void stopNestedScroll(int number) {
        ViewParent nestedScrollingParentForType = this.getNestedScrollingParentForType(number);
        if (nestedScrollingParentForType != null) {
            ViewParentCompat.onStopNestedScroll(nestedScrollingParentForType, this.mView, number);
            this.setNestedScrollingParentForType(number, null);
        }
    }
}
