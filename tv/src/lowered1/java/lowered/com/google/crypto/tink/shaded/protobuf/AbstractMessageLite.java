package lowered.com.google.crypto.tink.shaded.protobuf;

/** AbstractMessageLite.java (com.google.crypto.tink.shaded.protobuf.a) */
public final class AbstractMessageLite {
    public int memoizedHashCode;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).memoizedHashCode = i0;
        return;
    }

    /** g()Lcom/google/crypto/tink/shaded/protobuf/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) self).c();
                        o0 = api.com.google.crypto.tink.shaded.protobuf.ByteString.q(i0);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$h) o0).b();
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) self).f(o1);
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$h) o0).a();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = "ByteString";
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).k(o2);
                    ((api.java.lang.RuntimeException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** h()[B */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) self).c();
                        o0 = new byte[i0];
                        o1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.c0(o0);
                        ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) self).f(o1);
                        ((api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream) o1).c();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = "byte array";
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).k(o2);
                    ((api.java.lang.RuntimeException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int j(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).i();
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg1).h(self);
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) self).m(i0);
                case 2:
                    return i0;
            }
        }
    }

    /** k(Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Serializing ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " to a ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = " threw an IOException (should never happen).";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** l()Lcom/google/crypto/tink/shaded/protobuf/n0; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException) o0).$init(self);
        return o0;
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) oA1).$init();
        throw (Throwable) oA1;
    }
}
