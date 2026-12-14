package androidx.appcompat.widget;

/** ActionBarOverlayLayout.java */
final class ActionBarOverlayLayout$NoSystemUiLayoutFlagView extends android.view.View {
    public ActionBarOverlayLayout$NoSystemUiLayoutFlagView(android.content.Context context) {
        super(context);
        this.setWillNotDraw(true);
    }

    public int getWindowSystemUiVisibility() {
        return 0;
    }
}
