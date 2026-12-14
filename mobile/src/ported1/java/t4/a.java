package t4;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final float e;
    public final android.view.View i;

    public a(float value, android.view.View view) {
        this.e = value;
        this.i = view;
    }

    public final void run() {
        float value = this.e;
        android.view.View view = this.i;
        com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c.a(value, view);
    }
}
