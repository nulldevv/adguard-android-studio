package s7;

/** InvalidProtocolBufferException.java */
public class k extends java.io.IOException {
    public s7.q e;

    public k(String text) {
        super(text);
        this.e = null;
    }

    public static s7.k b() {
        return new s7.k("Protocol message end-group tag did not match expected tag.");
    }

    public static s7.k c() {
        return new s7.k("Protocol message contained an invalid tag (zero).");
    }

    public static s7.k d() {
        return new s7.k("Protocol message had invalid UTF-8.");
    }

    public static s7.k e() {
        return new s7.k("Protocol message tag had invalid wire type.");
    }

    public static s7.k f() {
        return new s7.k("CodedInputStream encountered a malformed varint.");
    }

    public static s7.k g() {
        return new s7.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static s7.k h() {
        return new s7.k("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public static s7.k j() {
        return new s7.k("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public static s7.k k() {
        return new s7.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    public s7.q a() {
        return this.e;
    }

    public s7.k i(s7.q item) {
        this.e = item;
        return this;
    }
}
