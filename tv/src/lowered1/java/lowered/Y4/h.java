package lowered.Y4;

/** Y4.h */
public final class h {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.Y4.h$a.$allocate();
        o1 = api.X4.a.class;
        ((api.Y4.h$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.f5.m[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.k5.l.class;
        ((api.f5.d) self).$init(o0, o1);
        return;
    }

    /** k(IILX4/l$b;)Lf5/d$a$a; */
    public static Object k(int arg1, int arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        oA0 = api.Y4.h.l(arg1, arg2, arg3);
        return oA0;
    }

    /** l(IILX4/l$b;)Lf5/d$a$a; */
    public static Object l(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null;
        o0 = api.k5.m.a0();
        oA0 = ((api.k5.m$b) o0).y(arg1);
        o0 = api.k5.n.Z();
        oA1 = ((api.k5.n$b) o0).y(arg2);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.k5.n.class);
        oA0 = ((api.k5.m$b) oA0).z(oA1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.k5.m.class);
        oA1 = api.f5.d$a$a.$allocate();
        ((api.f5.d$a$a) oA1).$init(oA0, arg3);
        return oA1;
    }

    /** o(Z)V */
    public static void o(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y4.h.$allocate();
        ((api.Y4.h) o0).$init();
        api.X4.x.l(o0, arg1);
        api.Y4.n.c();
        return;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesEaxKey";
        return o0;
    }

    /** f()Lf5/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y4.h$b.$allocate();
        o1 = api.k5.m.class;
        ((api.Y4.h$b) o0).$init(self, o1);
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
        arg1 = ((api.Y4.h) self).n(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.k5.l.class);
        ((api.Y4.h) self).p(arg1);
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

    /** n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/l; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.k5.l.d0(arg1, o0);
        return arg1;
    }

    /** p(Lk5/l;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.l) arg1).b0();
                    i1 = ((api.Y4.h) self).m();
                    api.m5.z.c(i0, i1);
                    o0 = ((api.k5.l) arg1).Z();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.h) o0).size();
                    api.m5.z.a(i0);
                    o0 = ((api.k5.l) arg1).a0();
                    i0 = ((api.k5.n) o0).Y();
                    i1 = 12;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    arg1 = ((api.k5.l) arg1).a0();
                    iA1 = ((api.k5.n) arg1).Y();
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
