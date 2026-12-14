package Z6;

/** NotificationLite.java */
public final class b$c implements java.io.Serializable {
    public final n9.b e;

    public b$c(n9.b item) {
        this.e = item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NotificationLite.Subscription[");
        n9.b item = this.e;
        stringBuilder.append((Object) item);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
