package lowered.com.google.crypto.tink.shaded.protobuf;

/** InvalidProtocolBufferException.java (com.google.crypto.tink.shaded.protobuf.B) */
public final class InvalidProtocolBufferException {
    /** Lcom/google/crypto/tink/shaded/protobuf/S; */
    public Object e;
    public boolean i;

    /** <init>(Ljava/io/IOException;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.java.lang.Throwable) arg1).getMessage();
        ((api.java.io.IOException) self).$init(o0, arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) self).e = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.java.io.IOException) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) self).e = arg1;
        return;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object b() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "Protocol message end-group tag did not match expected tag.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** c()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "Protocol message contained an invalid tag (zero).";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** d()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object d() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "Protocol message had invalid UTF-8.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** e()Lcom/google/crypto/tink/shaded/protobuf/B$a; */
    public static Object e() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a.$allocate();
        o1 = "Protocol message tag had invalid wire type.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException$a) o0).$init(o1);
        return o0;
    }

    /** f()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object f() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "CodedInputStream encountered a malformed varint.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** g()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object g() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "CodedInputStream encountered an embedded string or message which claimed to have negative size.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** h()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object h() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "Failed to parse the message.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** i()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object i() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** l()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object l() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** m()Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object m() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.$allocate();
        o1 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.";
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) o0).$init(o1);
        return o0;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) self).i;
        return i0;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) self).i = i0;
        return;
    }

    /** k(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/B; */
    public static Object k(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) self).e = arg1;
        return self;
    }
}
