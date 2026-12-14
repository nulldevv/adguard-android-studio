package androidx.activity;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final androidx.activity.ComponentActivity e;

    public a(androidx.activity.ComponentActivity componentActivity) {
        this.e = componentActivity;
    }

    public final void run() {
        androidx.activity.ComponentActivity componentActivity = this.e;
        componentActivity.invalidateMenu();
    }
}
