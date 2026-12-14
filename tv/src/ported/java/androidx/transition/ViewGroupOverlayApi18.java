package androidx.transition;

/** ViewGroupOverlayApi18.java */
class ViewGroupOverlayApi18 implements androidx.transition.ViewGroupOverlayImpl {
    private final android.view.ViewGroupOverlay mViewGroupOverlay;

    public ViewGroupOverlayApi18(android.view.ViewGroup viewGroup) {
        android.view.ViewGroupOverlay viewGroupOverlay = viewGroup.getOverlay();
        this.mViewGroupOverlay = viewGroupOverlay;
    }

    public void add(android.graphics.drawable.Drawable drawable) {
        android.view.ViewGroupOverlay viewGroupOverlay = this.mViewGroupOverlay;
        ((android.view.ViewOverlay) viewGroupOverlay).add(drawable);
    }

    public void add(android.view.View view) {
        android.view.ViewGroupOverlay viewGroupOverlay = this.mViewGroupOverlay;
        viewGroupOverlay.add(view);
    }

    public void remove(android.graphics.drawable.Drawable drawable) {
        android.view.ViewGroupOverlay viewGroupOverlay = this.mViewGroupOverlay;
        ((android.view.ViewOverlay) viewGroupOverlay).remove(drawable);
    }

    public void remove(android.view.View view) {
        android.view.ViewGroupOverlay viewGroupOverlay = this.mViewGroupOverlay;
        viewGroupOverlay.remove(view);
    }
}
