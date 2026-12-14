package U8;

/** Scopes.kt */
public final class f implements P8.G {
    public final j7.g e;

    public f(j7.g item) {
        this.e = item;
    }

    public j7.g getCoroutineContext() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CoroutineScope(coroutineContext=");
        j7.g item = this.getCoroutineContext();
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
