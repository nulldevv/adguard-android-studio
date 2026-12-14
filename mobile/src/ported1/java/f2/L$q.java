package f2;

/** View.kt */
public final class L$q implements Runnable {
    public final android.view.View e;
    public final android.view.View i;

    public L$q(android.view.View view, android.view.View view2) {
        this.e = view;
        this.i = view2;
    }

    public final void run() {
        android.view.View view = this.i;
        view.requestFocus();
        android.view.View view2 = this.i;
        view2.sendAccessibilityEvent(32);
        android.view.View view3 = this.i;
        view3.performAccessibilityAction(64, (android.os.Bundle) null);
        android.view.View view4 = this.i;
        view4.sendAccessibilityEvent(8);
    }
}
