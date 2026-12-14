package P8;

/** CancellableContinuation.kt */
public final class V extends P8.j {
    public final P8.U e;

    public V(P8.U item) {
        super();
        this.e = item;
    }

    public void d(Throwable throwable) {
        P8.U item = this.e;
        item.dispose();
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.d(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DisposeOnCancel[");
        P8.U item = this.e;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
