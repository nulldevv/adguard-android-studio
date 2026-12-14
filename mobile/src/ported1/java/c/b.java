package c;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final String e;
    public final androidx.fragment.app.strictmode.Violation i;

    public b(String text, androidx.fragment.app.strictmode.Violation violation) {
        this.e = text;
        this.i = violation;
    }

    public final void run() {
        String text = this.e;
        androidx.fragment.app.strictmode.Violation violation = this.i;
        androidx.fragment.app.strictmode.FragmentStrictMode.a(text, violation);
    }
}
