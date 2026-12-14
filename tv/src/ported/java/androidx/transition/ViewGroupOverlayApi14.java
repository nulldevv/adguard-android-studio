package androidx.transition;

/** ViewGroupOverlayApi14.java */
class ViewGroupOverlayApi14 extends androidx.transition.ViewOverlayApi14 implements androidx.transition.ViewGroupOverlayImpl {
    public ViewGroupOverlayApi14(android.content.Context context, android.view.ViewGroup viewGroup, android.view.View view) {
        super(context, viewGroup, view);
    }

    public static androidx.transition.ViewGroupOverlayApi14 createFrom(android.view.ViewGroup viewGroup) {
        androidx.transition.ViewOverlayApi14 viewOverlayApi14 = androidx.transition.ViewOverlayApi14.createFrom((android.view.View) viewGroup);
        return (androidx.transition.ViewGroupOverlayApi14) viewOverlayApi14;
    }

    public void add(android.view.View view) {
        androidx.transition.ViewOverlayApi14$OverlayViewGroup overlayViewGroup = this.mOverlayViewGroup;
        overlayViewGroup.add(view);
    }

    public void remove(android.view.View view) {
        androidx.transition.ViewOverlayApi14$OverlayViewGroup overlayViewGroup = this.mOverlayViewGroup;
        overlayViewGroup.remove(view);
    }
}
