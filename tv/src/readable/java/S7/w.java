package s7;

import java.util.List;

/** UninitializedMessageException.java */
public class w extends RuntimeException {
    public final List e = null;

    public w(q value) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public k a() {
        return new k(this.getMessage());
    }
}
