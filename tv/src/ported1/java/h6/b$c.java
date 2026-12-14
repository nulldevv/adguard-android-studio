package h6;

/** NotificationLite.java */
public final class b$c implements java.io.Serializable {
    public final q8.b e;

    public b$c(q8.b item) {
        this.e = item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NotificationLite.Subscription[");
        q8.b item = this.e;
        stringBuilder.append((Object) item);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
