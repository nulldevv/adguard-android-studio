package c8;

/** LockFreeLinkedList.kt */
public final class z {
    public final c8.q a;

    public z(c8.q item) {
        this.a = item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Removed[");
        c8.q item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
