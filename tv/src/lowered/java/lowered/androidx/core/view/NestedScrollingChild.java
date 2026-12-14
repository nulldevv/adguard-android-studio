package lowered.androidx.core.view;

/** androidx.core.view.NestedScrollingChild */
public abstract class NestedScrollingChild {

    /** dispatchNestedFling(FFZ)Z */
    public abstract boolean dispatchNestedFling(float arg1, float arg2, boolean arg3);

    /** dispatchNestedPreFling(FF)Z */
    public abstract boolean dispatchNestedPreFling(float arg1, float arg2);

    /** dispatchNestedPreScroll(II[I[I)Z */
    public abstract boolean dispatchNestedPreScroll(int arg1, int arg2, int[] arg3, int[] arg4);

    /** dispatchNestedScroll(IIII[I)Z */
    public abstract boolean dispatchNestedScroll(int arg1, int arg2, int arg3, int arg4, int[] arg5);

    /** hasNestedScrollingParent()Z */
    public abstract boolean hasNestedScrollingParent();

    /** isNestedScrollingEnabled()Z */
    public abstract boolean isNestedScrollingEnabled();

    /** setNestedScrollingEnabled(Z)V */
    public abstract void setNestedScrollingEnabled(boolean arg1);

    /** startNestedScroll(I)Z */
    public abstract boolean startNestedScroll(int arg1);

    /** stopNestedScroll()V */
    public abstract void stopNestedScroll();
}
