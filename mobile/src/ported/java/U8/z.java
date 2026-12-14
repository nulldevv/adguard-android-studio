package U8;

/** LockFreeLinkedList.kt */
public final class z {
    public final U8.q a;

    public z(U8.q item) {
        this.a = item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Removed[");
        U8.q item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
