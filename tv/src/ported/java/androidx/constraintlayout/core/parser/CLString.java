package androidx.constraintlayout.core.parser;

/** CLString.java */
public class CLString extends androidx.constraintlayout.core.parser.CLElement {
    public CLString(char[] array) {
        super(array);
    }

    public static androidx.constraintlayout.core.parser.CLElement allocate(char[] array) {
        androidx.constraintlayout.core.parser.CLString cLString = new androidx.constraintlayout.core.parser.CLString(array);
        return cLString;
    }

    public String toFormattedJSON(int value, int value2) {
        StringBuilder stringBuilder = new StringBuilder();
        this.addIndent(stringBuilder, value);
        stringBuilder.append("\'");
        String text = this.content();
        stringBuilder.append(text);
        stringBuilder.append("\'");
        return stringBuilder.toString();
    }

    public String toJSON() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'");
        String text = this.content();
        stringBuilder.append(text);
        stringBuilder.append("\'");
        return stringBuilder.toString();
    }
}
