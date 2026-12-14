package androidx.core.view;

/** NestedScrollingParent.java */
public interface NestedScrollingParent {
    int getNestedScrollAxes();

    boolean onNestedFling(android.view.View view, float value, float value2, boolean flag);

    boolean onNestedPreFling(android.view.View view, float value, float value2);

    void onNestedPreScroll(android.view.View view, int value, int value2, int[] array);

    void onNestedScroll(android.view.View view, int value, int value2, int value3, int value4);

    void onNestedScrollAccepted(android.view.View view, android.view.View view2, int value);

    boolean onStartNestedScroll(android.view.View view, android.view.View view2, int value);

    void onStopNestedScroll(android.view.View view);
}
