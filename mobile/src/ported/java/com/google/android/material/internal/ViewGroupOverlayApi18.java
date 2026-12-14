package com.google.android.material.internal;

/** ViewGroupOverlayApi18.java */
class ViewGroupOverlayApi18 implements com.google.android.material.internal.ViewGroupOverlayImpl {
    private final android.view.ViewGroupOverlay viewGroupOverlay;

    public ViewGroupOverlayApi18(android.view.ViewGroup viewGroup) {
        android.view.ViewGroupOverlay viewGroupOverlay = viewGroup.getOverlay();
        this.viewGroupOverlay = viewGroupOverlay;
    }

    public void add(android.graphics.drawable.Drawable drawable) {
        android.view.ViewGroupOverlay viewGroupOverlay2 = this.viewGroupOverlay;
        ((android.view.ViewOverlay) viewGroupOverlay2).add(drawable);
    }

    public void add(android.view.View view) {
        android.view.ViewGroupOverlay viewGroupOverlay2 = this.viewGroupOverlay;
        viewGroupOverlay2.add(view);
    }

    public void remove(android.graphics.drawable.Drawable drawable) {
        android.view.ViewGroupOverlay viewGroupOverlay2 = this.viewGroupOverlay;
        ((android.view.ViewOverlay) viewGroupOverlay2).remove(drawable);
    }

    public void remove(android.view.View view) {
        android.view.ViewGroupOverlay viewGroupOverlay2 = this.viewGroupOverlay;
        viewGroupOverlay2.remove(view);
    }
}
