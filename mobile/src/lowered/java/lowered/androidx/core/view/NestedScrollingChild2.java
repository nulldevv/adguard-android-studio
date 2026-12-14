package lowered.androidx.core.view;

/** androidx.core.view.NestedScrollingChild2 */
public abstract class NestedScrollingChild2 {

    /** dispatchNestedPreScroll(II[I[II)Z */
    public abstract boolean dispatchNestedPreScroll(int arg1, int arg2, int[] arg3, int[] arg4, int arg5);

    /** dispatchNestedScroll(IIII[II)Z */
    public abstract boolean dispatchNestedScroll(int arg1, int arg2, int arg3, int arg4, int[] arg5, int arg6);

    /** hasNestedScrollingParent(I)Z */
    public abstract boolean hasNestedScrollingParent(int arg1);

    /** startNestedScroll(II)Z */
    public abstract boolean startNestedScroll(int arg1, int arg2);

    /** stopNestedScroll(I)V */
    public abstract void stopNestedScroll(int arg1);
}
