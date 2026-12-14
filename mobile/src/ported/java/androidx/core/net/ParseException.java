package androidx.core.net;

/** ParseException.java */
public class ParseException extends RuntimeException {
    public final String response;

    public ParseException(String text) {
        super(text);
        this.response = text;
    }
}
