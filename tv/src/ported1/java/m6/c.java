package m6;

/** Lazy.kt */
public final class c implements m6.g, java.io.Serializable {
    public final Object e;

    public c(Object object) {
        this.e = object;
    }

    public Object getValue() {
        return this.e;
    }

    public boolean isInitialized() {
        return true;
    }

    public String toString() {
        Object object = this.getValue();
        return String.valueOf(object);
    }
}
