package androidx.constraintlayout.core.parser;

/** CLParsingException.java */
public class CLParsingException extends Exception {
    private final String mElementClass;
    private final int mLineNumber;
    private final String mReason;

    public CLParsingException(String text, androidx.constraintlayout.core.parser.CLElement cLElement) {
        super();
        this.mReason = text;
        if (cLElement == null) {
            this.mElementClass = "unknown";
            this.mLineNumber = 0;
            return;
        }
        String text2 = cLElement.getStrClass();
        this.mElementClass = text2;
        int value = cLElement.getLine();
        this.mLineNumber = value;
    }

    public String reason() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = this.mReason;
        stringBuilder.append(text);
        stringBuilder.append(" (");
        String text2 = this.mElementClass;
        stringBuilder.append(text2);
        stringBuilder.append(" at line ");
        int value = this.mLineNumber;
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CLParsingException (");
        int value = this.hashCode();
        stringBuilder.append(value);
        stringBuilder.append(") : ");
        String text = this.reason();
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
