package androidx.transition;

/** ViewOverlayApi18.java */
class ViewOverlayApi18 implements androidx.transition.ViewOverlayImpl {
    private final android.view.ViewOverlay mViewOverlay;

    public ViewOverlayApi18(android.view.View view) {
        android.view.ViewOverlay viewOverlay = view.getOverlay();
        this.mViewOverlay = viewOverlay;
    }

    public void add(android.graphics.drawable.Drawable drawable) {
        android.view.ViewOverlay viewOverlay = this.mViewOverlay;
        viewOverlay.add(drawable);
    }

    public void remove(android.graphics.drawable.Drawable drawable) {
        android.view.ViewOverlay viewOverlay = this.mViewOverlay;
        viewOverlay.remove(drawable);
    }
}
