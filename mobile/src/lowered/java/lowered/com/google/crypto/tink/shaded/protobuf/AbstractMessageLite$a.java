package lowered.com.google.crypto.tink.shaded.protobuf;

/** AbstractMessageLite.java (com.google.crypto.tink.shaded.protobuf.a$a) */
public abstract class AbstractMessageLite$a {

    /** i()Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public abstract Object i();

    /** j(Lcom/google/crypto/tink/shaded/protobuf/a;)Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public abstract Object j(Object arg1);

    /** k(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public abstract Object k(Object arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** m(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/n0; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.UninitializedMessageException) o0).$init(arg1);
        return o0;
    }

    /** N(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite$a) self).k(arg1, arg2);
        return arg1;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite$a) self).i();
        return o0;
    }

    /** f0(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object f0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite$a) self).l(arg1);
        return arg1;
    }

    /** l(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder) self).a();
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    i0 = ((api.java.lang.Class) o0).isInstance(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite$a) self).j(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "mergeFrom(MessageLite) can only merge messages of the same type.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
