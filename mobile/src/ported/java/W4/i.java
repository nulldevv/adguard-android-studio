package W4;

/** R8$$SyntheticClass */
public final class i implements Runnable {
    public final android.widget.EditText e;
    public final boolean i;

    public i(android.widget.EditText editText, boolean flag) {
        this.e = editText;
        this.i = flag;
    }

    public final void run() {
        android.widget.EditText editText = this.e;
        boolean flag = this.i;
        W4.k.b(editText, flag);
    }
}
