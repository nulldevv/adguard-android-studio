package androidx.core.view;

public interface NestedScrollingChild2 extends NestedScrollingChild {
    boolean dispatchNestedPreScroll(int number, int number2, int[] indices, int[] indices2, int number3);

    boolean dispatchNestedScroll(int number, int number2, int number3, int number4, int[] indices, int number5);

    boolean hasNestedScrollingParent(int number);

    boolean startNestedScroll(int number, int number2);

    void stopNestedScroll(int number);
}
