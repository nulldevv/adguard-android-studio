package i9;

/** UnsupportedMimeTypeException.java */
public class f extends java.io.IOException {
    public String e;
    public String i;

    public f(String text, String text2, String text3) {
        super(text);
        this.e = text2;
        this.i = text3;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = super.toString();
        stringBuilder.append(text);
        stringBuilder.append(". Mimetype=");
        String text2 = this.e;
        stringBuilder.append(text2);
        stringBuilder.append(", URL=");
        String text3 = this.i;
        stringBuilder.append(text3);
        return stringBuilder.toString();
    }
}
