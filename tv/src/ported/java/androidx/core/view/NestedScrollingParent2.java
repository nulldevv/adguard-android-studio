package androidx.core.view;

/** NestedScrollingParent2.java */
public interface NestedScrollingParent2 extends androidx.core.view.NestedScrollingParent {
    void onNestedPreScroll(android.view.View view, int value, int value2, int[] array, int value3);

    void onNestedScroll(android.view.View view, int value, int value2, int value3, int value4, int value5);

    void onNestedScrollAccepted(android.view.View view, android.view.View view2, int value, int value2);

    boolean onStartNestedScroll(android.view.View view, android.view.View view2, int value, int value2);

    void onStopNestedScroll(android.view.View view, int value);
}
