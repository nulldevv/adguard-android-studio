package com.google.android.material.internal;

/** ViewOverlayApi18.java */
class ViewOverlayApi18 implements com.google.android.material.internal.ViewOverlayImpl {
    private final android.view.ViewOverlay viewOverlay;

    public ViewOverlayApi18(android.view.View view) {
        android.view.ViewOverlay viewOverlay = view.getOverlay();
        this.viewOverlay = viewOverlay;
    }

    public void add(android.graphics.drawable.Drawable drawable) {
        android.view.ViewOverlay viewOverlay2 = this.viewOverlay;
        viewOverlay2.add(drawable);
    }

    public void remove(android.graphics.drawable.Drawable drawable) {
        android.view.ViewOverlay viewOverlay2 = this.viewOverlay;
        viewOverlay2.remove(drawable);
    }
}
