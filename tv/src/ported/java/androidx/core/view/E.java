package androidx.core.view;

/** R8$$SyntheticClass */
public final class E implements android.view.View.OnUnhandledKeyEventListener {
    public final androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat a;

    public E(androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat onUnhandledKeyEventListenerCompat) {
        this.a = onUnhandledKeyEventListenerCompat;
    }

    public final boolean onUnhandledKeyEvent(android.view.View view, android.view.KeyEvent keyEvent) {
        androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat onUnhandledKeyEventListenerCompat = this.a;
        return onUnhandledKeyEventListenerCompat.onUnhandledKeyEvent(view, keyEvent);
    }
}
