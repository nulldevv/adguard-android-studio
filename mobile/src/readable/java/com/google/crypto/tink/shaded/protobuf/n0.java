package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/** UninitializedMessageException.java */
public class n0 extends RuntimeException {
    public final List e = null;

    public n0(S value) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public B a() {
        return new B(this.getMessage());
    }
}
