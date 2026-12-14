package androidx.room;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final androidx.room.MultiInstanceInvalidationClient e;
    public final String[] i;

    public f(androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient, String[] array) {
        this.e = multiInstanceInvalidationClient;
        this.i = array;
    }

    public final void run() {
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.e;
        String[] array = this.i;
        androidx.room.MultiInstanceInvalidationClient$callback$1.n0(multiInstanceInvalidationClient, array);
    }
}
