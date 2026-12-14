package lowered.p6;

/** p6.b */
public final class b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.p6.b$a.$allocate();
        o1 = api.b6.z.class;
        ((api.p6.b$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.m[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.o.class;
        ((api.j6.d) self).$init(o0, o1);
        return;
    }

    /** k(Lo6/q;)V */
    public static void k(Object arg1) throws Throwable {
        api.p6.b.r(arg1);
        return;
    }

    /** l(ILo6/A;II)Lo6/p; */
    public static Object l(int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA0 = null;
        oA0 = api.p6.b.m(arg1, arg2, arg3, arg4);
        return oA0;
    }

    /** m(ILo6/A;II)Lo6/p; */
    public static Object m(int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA0 = null, oA2 = null, oA3 = null;
        o0 = api.o6.q.d0();
        oA3 = ((api.o6.q$b) o0).y(arg4);
        oA2 = ((api.o6.q$b) oA3).z(arg3);
        arg2 = ((api.o6.q$b) oA2).A(arg2);
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) arg2).n();
        arg2 = bridge.Runtime.cast(arg2, api.o6.q.class);
        oA2 = api.o6.p.a0();
        oA0 = ((api.o6.p$b) oA2).y(arg1);
        oA0 = ((api.o6.p$b) oA0).z(arg2);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.o6.p.class);
        return oA0;
    }

    /** p(Z)V */
    public static void p(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.p6.b.$allocate();
        ((api.p6.b) o0).$init();
        api.b6.x.l(o0, arg1);
        return;
    }

    /** r(Lo6/q;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.q) arg1).b0();
                    api.q6.z.a(i0);
                    o0 = ((api.o6.q) arg1).c0();
                    o1 = api.o6.A.UNKNOWN_HASH;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.o6.q) arg1).Z();
                    iA0 = ((api.o6.q) arg1).b0();
                    iA0 = iA0 + 25;
                    if (i0 < iA0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "ciphertext_segment_size must be at least (derived_key_size + NONCE_PREFIX_IN_BYTES + TAG_SIZE_IN_BYTES + 2)";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "unknown HKDF hash type";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p6.b$b.$allocate();
        o1 = api.o6.p.class;
        ((api.p6.b$b) o0).$init(self, o1);
        return o0;
    }

    /** g()Lo6/E$c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o6.E$c.SYMMETRIC;
        return o0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.p6.b) self).o(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.o.class);
        ((api.p6.b) self).q(arg1);
        return;
    }

    /** n()I */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/o; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.o6.o.d0(arg1, o0);
        return arg1;
    }

    /** q(Lo6/o;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.o6.o) arg1).b0();
        i1 = ((api.p6.b) self).n();
        api.q6.z.c(i0, i1);
        arg1 = ((api.o6.o) arg1).a0();
        api.p6.b.r(arg1);
        return;
    }
}
