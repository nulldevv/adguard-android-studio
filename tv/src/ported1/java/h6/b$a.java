package h6;

/** NotificationLite.java */
public final class b$a implements java.io.Serializable {
    public final Y5.b e;

    public b$a(Y5.b item) {
        this.e = item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NotificationLite.Disposable[");
        Y5.b item = this.e;
        stringBuilder.append((Object) item);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
