package androidx.room;

/** R8$$SyntheticClass */
public final class e implements Runnable {
    public final androidx.room.MultiInstanceInvalidationClient e;

    public e(androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient) {
        this.e = multiInstanceInvalidationClient;
    }

    public final void run() {
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.e;
        androidx.room.MultiInstanceInvalidationClient.a(multiInstanceInvalidationClient);
    }
}
