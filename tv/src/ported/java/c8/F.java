package c8;

/** Symbol.kt */
public final class F {
    public final String a;

    public F(String text) {
        this.a = text;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 60);
        String text = this.a;
        stringBuilder.append(text);
        stringBuilder.append((char) 62);
        return stringBuilder.toString();
    }
}
