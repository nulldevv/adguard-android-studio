package F3;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final F3.b e;
    public final android.net.Network i;
    public final java.util.concurrent.atomic.AtomicBoolean j;

    public a(F3.b item, android.net.Network network, java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
        this.e = item;
        this.i = network;
        this.j = atomicBoolean;
    }

    public final void run() {
        F3.b item = this.e;
        android.net.Network network = this.i;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.j;
        F3.b.b(item, network, atomicBoolean);
    }
}
