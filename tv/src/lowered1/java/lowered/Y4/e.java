package lowered.Y4;

/** Y4.e */
public final class e {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.Y4.e$a.$allocate();
        o1 = api.X4.a.class;
        ((api.Y4.e$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.m[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.d.class;
        ((api.f5.d) self).$init(o0, o1);
        return;
    }

    /** k(IIIILk5/A;LX4/l$b;)Lf5/d$a$a; */
    public static Object k(int arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object oA0 = null;
        oA0 = api.Y4.e.l(arg1, arg2, arg3, arg4, arg5, arg6);
        return oA0;
    }

    /** l(IIIILk5/A;LX4/l$b;)Lf5/d$a$a; */
    public static Object l(int arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.f5.d$a$a.$allocate();
        oA0 = api.Y4.e.m(arg1, arg2, arg3, arg4, arg5);
        ((api.f5.d$a$a) o0).$init(oA0, arg6);
        return o0;
    }

    /** m(IIIILk5/A;)Lk5/e; */
    public static Object m(int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null, oA2 = null, oA3 = null;
        o0 = api.k5.j.b0();
        o1 = api.k5.k.Z();
        oA1 = ((api.k5.k$b) o1).y(arg2);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.k5.k.class);
        oA1 = ((api.k5.j$b) o0).z(oA1);
        oA0 = ((api.k5.j$b) oA1).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.k5.j.class);
        oA1 = api.k5.C.b0();
        o0 = api.k5.D.b0();
        arg5 = ((api.k5.D$b) o0).y(arg5);
        oA3 = ((api.k5.D$b) arg5).z(arg4);
        oA3 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA3).n();
        oA3 = bridge.Runtime.cast(oA3, api.k5.D.class);
        oA1 = ((api.k5.C$b) oA1).z(oA3);
        oA1 = ((api.k5.C$b) oA1).y(arg3);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.k5.C.class);
        oA2 = api.k5.e.a0();
        oA0 = ((api.k5.e$b) oA2).y(oA0);
        oA0 = ((api.k5.e$b) oA0).z(oA1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.k5.e.class);
        return oA0;
    }

    /** p(Z)V */
    public static void p(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y4.e.$allocate();
        ((api.Y4.e) o0).$init();
        api.X4.x.l(o0, arg1);
        return;
    }

    /** a()Lc5/b$b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.c5.b$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y4.e$b.$allocate();
        o1 = api.k5.e.class;
        ((api.Y4.e$b) o0).$init(self, o1);
        return o0;
    }

    /** g()Lk5/E$c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k5.E$c.SYMMETRIC;
        return o0;
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Y4.e) self).o(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.d.class);
        ((api.Y4.e) self).q(arg1);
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

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/d; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.k5.d.d0(arg1, o0);
        return arg1;
    }

    /** q(Lk5/d;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.k5.d) arg1).b0();
        i1 = ((api.Y4.e) self).n();
        api.m5.z.c(i0, i1);
        o0 = api.Y4.f.$allocate();
        ((api.Y4.f) o0).$init();
        o1 = ((api.k5.d) arg1).Z();
        ((api.Y4.f) o0).n(o1);
        o0 = api.g5.k.$allocate();
        ((api.g5.k) o0).$init();
        arg1 = ((api.k5.d) arg1).a0();
        ((api.g5.k) o0).q(arg1);
        return;
    }
}
