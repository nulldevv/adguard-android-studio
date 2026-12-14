package i9;

/** HttpStatusException.java */
public class b extends java.io.IOException {
    public int e;
    public String i;

    public b(String text, int value, String text2) {
        super(text);
        this.e = value;
        this.i = text2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = super.toString();
        stringBuilder.append(text);
        stringBuilder.append(". Status=");
        int value = this.e;
        stringBuilder.append(value);
        stringBuilder.append(", URL=");
        String text2 = this.i;
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }
}
