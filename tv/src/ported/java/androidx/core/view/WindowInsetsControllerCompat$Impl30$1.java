package androidx.core.view;

/** WindowInsetsControllerCompat.java */
class WindowInsetsControllerCompat$Impl30$1 implements android.view.WindowInsetsAnimationControlListener {
    private androidx.core.view.WindowInsetsAnimationControllerCompat mCompatAnimController;
    final androidx.core.view.WindowInsetsControllerCompat$Impl30 this$0;
    final androidx.core.view.WindowInsetsAnimationControlListenerCompat val$listener;

    public WindowInsetsControllerCompat$Impl30$1(androidx.core.view.WindowInsetsControllerCompat$Impl30 impl30, androidx.core.view.WindowInsetsAnimationControlListenerCompat windowInsetsAnimationControlListenerCompat) {
        this.this$0 = impl30;
        this.val$listener = windowInsetsAnimationControlListenerCompat;
        this.mCompatAnimController = null;
    }

    public void onCancelled(android.view.WindowInsetsAnimationController windowInsetsAnimationController) {
        androidx.core.view.WindowInsetsAnimationControlListenerCompat windowInsetsAnimationControlListenerCompat = this.val$listener;
        if (windowInsetsAnimationController != null) {
            androidx.core.view.WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat = this.mCompatAnimController;
            windowInsetsAnimationControlListenerCompat.onCancelled(windowInsetsAnimationControllerCompat);
            return;
        }
        windowInsetsAnimationControlListenerCompat.onCancelled((androidx.core.view.WindowInsetsAnimationControllerCompat) null);
    }

    public void onFinished(android.view.WindowInsetsAnimationController windowInsetsAnimationController) {
        androidx.core.view.WindowInsetsAnimationControlListenerCompat windowInsetsAnimationControlListenerCompat = this.val$listener;
        androidx.core.view.WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat = this.mCompatAnimController;
        windowInsetsAnimationControlListenerCompat.onFinished(windowInsetsAnimationControllerCompat);
    }

    public void onReady(android.view.WindowInsetsAnimationController windowInsetsAnimationController, int value) {
        androidx.core.view.WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat = new androidx.core.view.WindowInsetsAnimationControllerCompat(windowInsetsAnimationController);
        this.mCompatAnimController = windowInsetsAnimationControllerCompat;
        androidx.core.view.WindowInsetsAnimationControlListenerCompat windowInsetsAnimationControlListenerCompat = this.val$listener;
        windowInsetsAnimationControlListenerCompat.onReady(windowInsetsAnimationControllerCompat, value);
    }
}
