package I2;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final I2.b e;
    public final android.net.Network i;
    public final java.util.concurrent.atomic.AtomicBoolean j;

    public a(I2.b item, android.net.Network network, java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
        this.e = item;
        this.i = network;
        this.j = atomicBoolean;
    }

    public final void run() {
        I2.b item = this.e;
        android.net.Network network = this.i;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.j;
        I2.b.b(item, network, atomicBoolean);
    }
}
