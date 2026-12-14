package com.google.android.material.internal;

/** ViewGroupOverlayApi14.java */
class ViewGroupOverlayApi14 extends com.google.android.material.internal.ViewOverlayApi14 implements com.google.android.material.internal.ViewGroupOverlayImpl {
    public ViewGroupOverlayApi14(android.content.Context context, android.view.ViewGroup viewGroup, android.view.View view) {
        super(context, viewGroup, view);
    }

    public static com.google.android.material.internal.ViewGroupOverlayApi14 createFrom(android.view.ViewGroup viewGroup) {
        com.google.android.material.internal.ViewOverlayApi14 viewOverlayApi14 = com.google.android.material.internal.ViewOverlayApi14.createFrom((android.view.View) viewGroup);
        return (com.google.android.material.internal.ViewGroupOverlayApi14) viewOverlayApi14;
    }

    public void add(android.view.View view) {
        com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup overlayViewGroup2 = this.overlayViewGroup;
        overlayViewGroup2.add(view);
    }

    public void remove(android.view.View view) {
        com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup overlayViewGroup2 = this.overlayViewGroup;
        overlayViewGroup2.remove(view);
    }
}
