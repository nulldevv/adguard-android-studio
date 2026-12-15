package u9;

import java.io.IOException;

/** WireParseException.java */
public class f1 extends IOException {
    public f1() {
    }

    public f1(String text) {
        super(text);
    }

    public f1(String text, Throwable error) {
        super(text);
        this.initCause(error);
    }
}
