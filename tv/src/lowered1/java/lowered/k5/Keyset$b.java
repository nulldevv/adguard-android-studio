package lowered.k5;

/** Keyset.java (k5.I$b) */
public final class Keyset$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k5.Keyset.V();
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$init(o0);
        return;
    }

    /** <init>(Lk5/I$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.k5.Keyset$b) self).$init();
        return;
    }

    /** A()I */
    public static int A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
        o0 = bridge.Runtime.cast(o0, api.k5.Keyset.class);
        i0 = ((api.k5.Keyset) o0).b0();
        return i0;
    }

    /** B()Ljava/util/List; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
        o0 = bridge.Runtime.cast(o0, api.k5.Keyset.class);
        o0 = ((api.k5.Keyset) o0).c0();
        o0 = api.java.util.Collections.unmodifiableList(o0);
        return o0;
    }

    /** C(I)Lk5/I$b; */
    public static Object C(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).q();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
        o0 = bridge.Runtime.cast(o0, api.k5.Keyset.class);
        api.k5.Keyset.W(o0, arg1);
        return self;
    }

    /** N(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$parent$u(arg1, arg2);
        return arg1;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$parent$s();
        return o0;
    }

    /** build()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$parent$n();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$parent$p();
        return o0;
    }

    /** g0(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object g0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite$a) self).$parent$l(arg1);
        return arg1;
    }

    /** i()Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$parent$p();
        return o0;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/a;)Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public static Object j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$parent$t(arg1);
        return arg1;
    }

    /** k(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$parent$u(arg1, arg2);
        return arg1;
    }

    /** o0()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object o0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).$parent$o();
        return o0;
    }

    /** y(Lk5/I$c;)Lk5/I$b; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).q();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
        o0 = bridge.Runtime.cast(o0, api.k5.Keyset.class);
        api.k5.Keyset.X(o0, arg1);
        return self;
    }

    /** z(I)Lk5/I$c; */
    public static Object z(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
        o0 = bridge.Runtime.cast(o0, api.k5.Keyset.class);
        oA1 = ((api.k5.Keyset) o0).a0(arg1);
        return oA1;
    }
}
