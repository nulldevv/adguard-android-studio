package androidx.core.view;

public interface NestedScrollingChild {
    boolean dispatchNestedFling(float amount, float amount2, boolean flag);

    boolean dispatchNestedPreFling(float amount, float amount2);

    boolean dispatchNestedPreScroll(int number, int number2, int[] indices, int[] indices2);

    boolean dispatchNestedScroll(int number, int number2, int number3, int number4, int[] indices);

    boolean hasNestedScrollingParent();

    boolean isNestedScrollingEnabled();

    void setNestedScrollingEnabled(boolean flag);

    boolean startNestedScroll(int number);

    void stopNestedScroll();
}
