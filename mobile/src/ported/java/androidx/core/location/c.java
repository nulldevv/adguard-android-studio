package androidx.core.location;

/** R8$$SyntheticClass */
public final class c implements java.util.function.Consumer {
    public final androidx.core.util.Consumer e;

    public c(androidx.core.util.Consumer consumer) {
        this.e = consumer;
    }

    public final void accept(Object object) {
        androidx.core.util.Consumer consumer = this.e;
        android.location.Location location = (android.location.Location) object;
        consumer.accept((Object) location);
    }
}
