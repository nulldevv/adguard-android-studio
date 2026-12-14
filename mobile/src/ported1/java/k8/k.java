package k8;

/** InvalidProtocolBufferException.java */
public class k extends java.io.IOException {
    public k8.q e;

    public k(String text) {
        super(text);
        this.e = null;
    }

    public static k8.k b() {
        return new k8.k("Protocol message end-group tag did not match expected tag.");
    }

    public static k8.k c() {
        return new k8.k("Protocol message contained an invalid tag (zero).");
    }

    public static k8.k d() {
        return new k8.k("Protocol message had invalid UTF-8.");
    }

    public static k8.k e() {
        return new k8.k("Protocol message tag had invalid wire type.");
    }

    public static k8.k f() {
        return new k8.k("CodedInputStream encountered a malformed varint.");
    }

    public static k8.k g() {
        return new k8.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static k8.k h() {
        return new k8.k("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public static k8.k j() {
        return new k8.k("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static k8.k k() {
        return new k8.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    public k8.q a() {
        return this.e;
    }

    public k8.k i(k8.q item) {
        this.e = item;
        return this;
    }
}
