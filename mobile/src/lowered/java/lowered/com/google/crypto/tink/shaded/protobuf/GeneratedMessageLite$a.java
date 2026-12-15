package lowered.com.google.crypto.tink.shaded.protobuf;

/** GeneratedMessageLite.java (com.google.crypto.tink.shaded.protobuf.y$a) */
public final class GeneratedMessageLite$a {
    /** Lcom/google/crypto/tink/shaded/protobuf/y; */
    public Object e;
    /** Lcom/google/crypto/tink/shaded/protobuf/y; */
    public Object i;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/y;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite$a) self).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).e = arg1;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) arg1).E();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).x();
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Default instance must be immutable.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** w(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).a(arg1, arg2);
        return;
    }

    /** x()Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).e;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).K();
        return o0;
    }

    /** N(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/S$a; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).u(arg1, arg2);
        return arg1;
    }

    /** a()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).s();
        return o0;
    }

    /** build()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).n();
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).p();
        return o0;
    }

    /** i()Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).p();
        return o0;
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
        i1 = 0;
        o1 = null;
        i0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.D(o0, i1);
        return i0;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/a;)Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public static Object j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).t(arg1);
        return arg1;
    }

    /** k(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/a$a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).u(arg1, arg2);
        return arg1;
    }

    /** n()Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).o();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).isInitialized();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.AbstractMessageLite$a.m(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** o()Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).E();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
                    return o0;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).F();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
                    return o0;
            }
        }
    }

    /** p()Lcom/google/crypto/tink/shaded/protobuf/y$a; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).s();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).I();
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).o();
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o0).i = o1;
        return o0;
    }

    /** p0()Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object p0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).o();
        return o0;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).E();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).r();
                case 2:
                    return;
            }
        }
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).x();
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
        api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a.w(o0, o1);
        ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i = o0;
        return;
    }

    /** s()Lcom/google/crypto/tink/shaded/protobuf/y; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).e;
        return o0;
    }

    /** t(Lcom/google/crypto/tink/shaded/protobuf/y;)Lcom/google/crypto/tink/shaded/protobuf/y$a; */
    public static Object t(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).v(arg1);
        return arg1;
    }

    /** u(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y$a; */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).q();
                case 1:
                    try {
                        o0 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o0).d(o1);
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
                        arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader.P(arg1);
                        ((api.com.google.crypto.tink.shaded.protobuf.Schema) o0).f(o1, arg1, arg2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return self;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    iA2 = (arg2 instanceof api.java.io.IOException ? 1 : 0);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    arg1 = bridge.Runtime.cast(arg1, api.java.io.IOException.class);
                    throw (Throwable) arg1;
                case 5:
                    throw (Throwable) arg1;
            }
        }
    }

    /** v(Lcom/google/crypto/tink/shaded/protobuf/y;)Lcom/google/crypto/tink/shaded/protobuf/y$a; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).s();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).q();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) self).i;
                    api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a.w(o0, arg1);
                    return self;
            }
        }
    }
}
