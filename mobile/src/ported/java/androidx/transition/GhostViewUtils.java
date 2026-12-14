package androidx.transition;

/** GhostViewUtils.java */
class GhostViewUtils {
    private GhostViewUtils() {}

    public static androidx.transition.GhostView addGhost(android.view.View view, android.view.ViewGroup viewGroup, android.graphics.Matrix matrix) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value != 28) {
            androidx.transition.GhostViewPort ghostViewPort = androidx.transition.GhostViewPort.addGhost(view, viewGroup, matrix);
            return ghostViewPort;
        }
        return androidx.transition.GhostViewPlatform.addGhost(view, viewGroup, matrix);
    }

    public static void removeGhost(android.view.View view) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value != 28) {
            androidx.transition.GhostViewPort.removeGhost(view);
            return;
        }
        androidx.transition.GhostViewPlatform.removeGhost(view);
    }
}
