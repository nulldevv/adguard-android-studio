package g5;

/** R8$$SyntheticClass */
public final class o implements Runnable {
    public final g5.q e;
    public final android.view.View i;

    public o(g5.q item, android.view.View view) {
        this.e = item;
        this.i = view;
    }

    public final void run() {
        g5.q item = this.e;
        android.view.View view = this.i;
        g5.q.d(item, view);
    }
}
