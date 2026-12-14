package c8;

/** Scopes.kt */
public final class f implements X7.G {
    public final r6.g e;

    public f(r6.g item) {
        this.e = item;
    }

    public r6.g getCoroutineContext() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CoroutineScope(coroutineContext=");
        r6.g item = this.getCoroutineContext();
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
