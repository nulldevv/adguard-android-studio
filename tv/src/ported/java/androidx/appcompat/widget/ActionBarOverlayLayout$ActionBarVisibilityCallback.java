package androidx.appcompat.widget;

/** ActionBarOverlayLayout.java */
public interface ActionBarOverlayLayout$ActionBarVisibilityCallback {
    void enableContentAnimations(boolean flag);

    void hideForSystem();

    void onContentScrollStarted();

    void onContentScrollStopped();

    void onWindowVisibilityChanged(int value);

    void showForSystem();
}
