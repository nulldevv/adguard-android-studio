package androidx.lifecycle;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final androidx.lifecycle.ProcessLifecycleOwner e;

    public f(androidx.lifecycle.ProcessLifecycleOwner processLifecycleOwner) {
        this.e = processLifecycleOwner;
    }

    public final void run() {
        androidx.lifecycle.ProcessLifecycleOwner processLifecycleOwner = this.e;
        androidx.lifecycle.ProcessLifecycleOwner.a(processLifecycleOwner);
    }
}
