package p437s7;

import java.io.IOException;

/* JADX INFO: renamed from: s7.k, reason: use source file name */
/* JADX INFO: compiled from: InvalidProtocolBufferException.java */
/* JADX INFO: loaded from: classes3.dex */
public class InvalidProtocolBufferException2 extends IOException {

    /* JADX INFO: renamed from: e */
    public MessageLite2 f20313e;

    public InvalidProtocolBufferException2(String str) {
        super(str);
        this.f20313e = null;
    }

    /* JADX INFO: renamed from: b */
    public static InvalidProtocolBufferException2 m24152b() {
        return new InvalidProtocolBufferException2("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    public static InvalidProtocolBufferException2 m24153c() {
        return new InvalidProtocolBufferException2("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    public static InvalidProtocolBufferException2 m24154d() {
        return new InvalidProtocolBufferException2("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    public static InvalidProtocolBufferException2 m24155e() {
        return new InvalidProtocolBufferException2("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    public static InvalidProtocolBufferException2 m24156f() {
        return new InvalidProtocolBufferException2("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    public static InvalidProtocolBufferException2 m24157g() {
        return new InvalidProtocolBufferException2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: h */
    public static InvalidProtocolBufferException2 m24158h() {
        return new InvalidProtocolBufferException2("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* JADX INFO: renamed from: j */
    public static InvalidProtocolBufferException2 m24159j() {
        return new InvalidProtocolBufferException2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: k */
    public static InvalidProtocolBufferException2 m24160k() {
        return new InvalidProtocolBufferException2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    public MessageLite2 m24161a() {
        return this.f20313e;
    }

    /* JADX INFO: renamed from: i */
    public InvalidProtocolBufferException2 m24162i(MessageLite2 messageLite2) {
        this.f20313e = messageLite2;
        return this;
    }
}
