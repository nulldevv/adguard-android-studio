package c;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final androidx.fragment.app.strictmode.FragmentStrictMode$Policy e;
    public final androidx.fragment.app.strictmode.Violation i;

    public a(androidx.fragment.app.strictmode.FragmentStrictMode$Policy policy, androidx.fragment.app.strictmode.Violation violation) {
        this.e = policy;
        this.i = violation;
    }

    public final void run() {
        androidx.fragment.app.strictmode.FragmentStrictMode$Policy policy = this.e;
        androidx.fragment.app.strictmode.Violation violation = this.i;
        androidx.fragment.app.strictmode.FragmentStrictMode.b(policy, violation);
    }
}
