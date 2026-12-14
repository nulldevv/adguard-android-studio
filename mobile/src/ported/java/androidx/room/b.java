package androidx.room;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final androidx.room.AutoCloser e;

    public b(androidx.room.AutoCloser autoCloser) {
        this.e = autoCloser;
    }

    public final void run() {
        androidx.room.AutoCloser autoCloser = this.e;
        androidx.room.AutoCloser.b(autoCloser);
    }
}
