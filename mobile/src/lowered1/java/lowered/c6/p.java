package lowered.c6;

/** c6.p */
public final class p {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.c6.p$a.$allocate();
        o1 = api.b6.a.class;
        ((api.c6.p$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.m[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.r.class;
        ((api.j6.d) self).$init(o0, o1);
        return;
    }

    /** k(ILb6/l$b;)Lj6/d$a$a; */
    public static Object k(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.c6.p.l(arg1, arg2);
        return oA0;
    }

    /** l(ILb6/l$b;)Lj6/d$a$a; */
    public static Object l(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.o6.s.Y();
        oA0 = ((api.o6.s$b) o0).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.o6.s.class);
        o0 = api.j6.d$a$a.$allocate();
        ((api.j6.d$a$a) o0).$init(oA0, arg2);
        return o0;
    }

    /** o(Z)V */
    public static void o(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c6.p.$allocate();
        ((api.c6.p) o0).$init();
        api.b6.x.l(o0, arg1);
        api.c6.s.c();
        return;
    }

    /** a()Lg6/b$b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g6.b$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesGcmKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c6.p$b.$allocate();
        o1 = api.o6.s.class;
        ((api.c6.p$b) o0).$init(self, o1);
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
        arg1 = ((api.c6.p) self).n(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.r.class);
        ((api.c6.p) self).p(arg1);
        return;
    }

    /** m()I */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/r; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.o6.r.b0(arg1, o0);
        return arg1;
    }

    /** p(Lo6/r;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.o6.r) arg1).Z();
        i1 = ((api.c6.p) self).m();
        api.q6.z.c(i0, i1);
        arg1 = ((api.o6.r) arg1).Y();
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.h) arg1).size();
        api.q6.z.a(iA1);
        return;
    }
}
