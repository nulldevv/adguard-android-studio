package X7;

/** CancellableContinuation.kt */
public final class V extends X7.j {
    public final X7.U e;

    public V(X7.U item) {
        super();
        this.e = item;
    }

    public void c(Throwable throwable) {
        X7.U item = this.e;
        item.dispose();
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.c(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DisposeOnCancel[");
        X7.U item = this.e;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
