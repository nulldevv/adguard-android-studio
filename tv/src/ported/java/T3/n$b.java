package T3;

/** ShadowExtensions.kt */
public final class n$b implements android.view.View.OnLayoutChangeListener {
    public final android.view.View a;

    public n$b(android.view.View view) {
        this.a = view;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        android.view.View view2 = this.a;
        view2.invalidate();
    }
}
