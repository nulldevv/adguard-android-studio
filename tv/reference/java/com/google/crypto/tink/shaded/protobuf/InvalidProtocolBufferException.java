package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.B, reason: use source file name */
/* JADX INFO: compiled from: InvalidProtocolBufferException.java */
/* JADX INFO: loaded from: classes2.dex */
public class InvalidProtocolBufferException extends IOException {

    /* JADX INFO: renamed from: e */
    public MessageLite f11740e;

    /* JADX INFO: renamed from: i */
    public boolean f11741i;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.B$a */
    /* JADX INFO: compiled from: InvalidProtocolBufferException.java */
    public static class a extends InvalidProtocolBufferException {
        public a(String str) {
            super(str);
        }
    }

    public InvalidProtocolBufferException(String str) {
        super(str);
        this.f11740e = null;
    }

    /* JADX INFO: renamed from: b */
    public static InvalidProtocolBufferException m12990b() {
        return new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    public static InvalidProtocolBufferException m12991c() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    public static InvalidProtocolBufferException m12992d() {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    public static a m12993e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    public static InvalidProtocolBufferException m12994f() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    public static InvalidProtocolBufferException m12995g() {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: h */
    public static InvalidProtocolBufferException m12996h() {
        return new InvalidProtocolBufferException("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: i */
    public static InvalidProtocolBufferException m12997i() {
        return new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* JADX INFO: renamed from: l */
    public static InvalidProtocolBufferException m12998l() {
        return new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: m */
    public static InvalidProtocolBufferException m12999m() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    public boolean m13000a() {
        return this.f11741i;
    }

    /* JADX INFO: renamed from: j */
    public void m13001j() {
        this.f11741i = true;
    }

    /* JADX INFO: renamed from: k */
    public InvalidProtocolBufferException m13002k(MessageLite messageLite) {
        this.f11740e = messageLite;
        return this;
    }

    public InvalidProtocolBufferException(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f11740e = null;
    }
}
