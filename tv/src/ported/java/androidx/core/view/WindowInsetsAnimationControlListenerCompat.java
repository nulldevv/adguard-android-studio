package androidx.core.view;

/** WindowInsetsAnimationControlListenerCompat.java */
public interface WindowInsetsAnimationControlListenerCompat {
    void onCancelled(androidx.core.view.WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat);

    void onFinished(androidx.core.view.WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat);

    void onReady(androidx.core.view.WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat, int value);
}
