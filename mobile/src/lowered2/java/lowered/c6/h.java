package lowered.c6;

/** c6.h */
public final class h {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.c6.h$a.$allocate();
        o1 = api.b6.a.class;
        ((api.c6.h$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.m[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.l.class;
        ((api.j6.d) self).$init(o0, o1);
        return;
    }

    /** k(IILb6/l$b;)Lj6/d$a$a; */
    public static Object k(int arg1, int arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        oA0 = api.c6.h.l(arg1, arg2, arg3);
        return oA0;
    }

    /** l(IILb6/l$b;)Lj6/d$a$a; */
    public static Object l(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null;
        o0 = api.o6.m.a0();
        oA0 = ((api.o6.m$b) o0).y(arg1);
        o0 = api.o6.n.Z();
        oA1 = ((api.o6.n$b) o0).y(arg2);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.o6.n.class);
        oA0 = ((api.o6.m$b) oA0).z(oA1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.o6.m.class);
        oA1 = api.j6.d$a$a.$allocate();
        ((api.j6.d$a$a) oA1).$init(oA0, arg3);
        return oA1;
    }

    /** o(Z)V */
    public static void o(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c6.h.$allocate();
        ((api.c6.h) o0).$init();
        api.b6.x.l(o0, arg1);
        api.c6.n.c();
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesEaxKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c6.h$b.$allocate();
        o1 = api.o6.m.class;
        ((api.c6.h$b) o0).$init(self, o1);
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
        arg1 = ((api.c6.h) self).n(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.l.class);
        ((api.c6.h) self).p(arg1);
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

    /** n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/l; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.o6.l.d0(arg1, o0);
        return arg1;
    }

    /** p(Lo6/l;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.l) arg1).b0();
                    i1 = ((api.c6.h) self).m();
                    api.q6.z.c(i0, i1);
                    o0 = ((api.o6.l) arg1).Z();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.h) o0).size();
                    api.q6.z.a(i0);
                    o0 = ((api.o6.l) arg1).a0();
                    i0 = ((api.o6.n) o0).Y();
                    i1 = 12;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    arg1 = ((api.o6.l) arg1).a0();
                    iA1 = ((api.o6.n) arg1).Y();
                    i0 = 16;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "invalid IV size; acceptable values have 12 or 16 bytes";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    return;
            }
        }
    }
}
