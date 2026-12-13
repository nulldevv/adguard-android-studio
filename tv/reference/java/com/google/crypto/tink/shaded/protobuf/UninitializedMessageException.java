package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.n0, reason: use source file name */
/* JADX INFO: compiled from: UninitializedMessageException.java */
/* JADX INFO: loaded from: classes2.dex */
public class UninitializedMessageException extends RuntimeException {

    /* JADX INFO: renamed from: e */
    public final List<String> f11898e;

    public UninitializedMessageException(MessageLite messageLite) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f11898e = null;
    }

    /* JADX INFO: renamed from: a */
    public InvalidProtocolBufferException m13668a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
