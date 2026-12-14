package androidx.room;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final androidx.room.MultiInstanceInvalidationClient e;

    public d(androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient) {
        this.e = multiInstanceInvalidationClient;
    }

    public final void run() {
        androidx.room.MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.e;
        androidx.room.MultiInstanceInvalidationClient.b(multiInstanceInvalidationClient);
    }
}
