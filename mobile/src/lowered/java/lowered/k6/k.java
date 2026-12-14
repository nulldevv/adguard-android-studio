package lowered.k6;

/** k6.k */
public final class k {
    /** Lj6/l; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.k6.j.$allocate();
        ((api.k6.j) o0).$init();
        o1 = api.k6.i.class;
        o2 = api.k6.g.class;
        o0 = api.j6.l.b(o0, o1, o2);
        api.k6.k.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.k6.k$a.$allocate();
        o1 = api.b6.t.class;
        ((api.k6.k$a) o0).$init(o1);
        i1 = 1;
        o1 = new api.j6.m[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        o0 = api.o6.B.class;
        ((api.j6.d) self).$init(o0, o1);
        return;
    }

    /** k(Lo6/D;)V */
    public static void k(Object arg1) throws Throwable {
        api.k6.k.r(arg1);
        return;
    }

    /** l(IILo6/A;Lb6/l$b;)Lj6/d$a$a; */
    public static Object l(int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object oA0 = null;
        oA0 = api.k6.k.m(arg1, arg2, arg3, arg4);
        return oA0;
    }

    /** m(IILo6/A;Lb6/l$b;)Lj6/d$a$a; */
    public static Object m(int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null, oA1 = null;
        o0 = api.j6.d$a$a.$allocate();
        o1 = api.o6.C.b0();
        o2 = api.o6.D.b0();
        arg3 = ((api.o6.D$b) o2).y(arg3);
        oA1 = ((api.o6.D$b) arg3).z(arg2);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA1).n();
        oA1 = bridge.Runtime.cast(oA1, api.o6.D.class);
        oA1 = ((api.o6.C$b) o1).z(oA1);
        oA0 = ((api.o6.C$b) oA1).y(arg1);
        oA0 = ((api.com.google.crypto.tink.shaded.protobuf.y$a) oA0).n();
        oA0 = bridge.Runtime.cast(oA0, api.o6.C.class);
        ((api.j6.d$a$a) o0).$init(oA0, arg4);
        return o0;
    }

    /** p(Z)V */
    public static void p(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.k6.k.$allocate();
        ((api.k6.k) o0).$init();
        api.b6.x.l(o0, arg1);
        api.k6.n.c();
        oA0 = api.j6.h.c();
        o0 = api.k6.k.d;
        ((api.j6.h) oA0).d(o0);
        return;
    }

    /** r(Lo6/D;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.D) arg1).a0();
                    i1 = 10;
                    if (i0 < i1) { block = 22; continue; }
                case 1:
                    o0 = api.k6.k$c.a;
                    o1 = ((api.o6.D) arg1).Z();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    o2 = "tag size too big";
                    if (i0 == i1) { block = 19; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 16; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 4;
                    if (i0 == i1) { block = 10; continue; }
                case 5:
                    i1 = 5;
                    if (i0 != i1) { block = 9; continue; }
                case 6:
                    iA0 = ((api.o6.D) arg1).a0();
                    i0 = 64;
                    if (iA0 > i0) { block = 8; continue; }
                case 7:
                    block = 20; continue;
                case 8:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "unknown hash type";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    iA0 = ((api.o6.D) arg1).a0();
                    i0 = 48;
                    if (iA0 > i0) { block = 12; continue; }
                case 11:
                    block = 20; continue;
                case 12:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 13:
                    iA0 = ((api.o6.D) arg1).a0();
                    i0 = 32;
                    if (iA0 > i0) { block = 15; continue; }
                case 14:
                    block = 20; continue;
                case 15:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 16:
                    iA0 = ((api.o6.D) arg1).a0();
                    i0 = 28;
                    if (iA0 > i0) { block = 18; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 19:
                    iA0 = ((api.o6.D) arg1).a0();
                    i0 = 20;
                    if (iA0 > i0) { block = 21; continue; }
                case 20:
                    return;
                case 21:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 22:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "tag size too small";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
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
        o0 = "type.googleapis.com/google.crypto.tink.HmacKey";
        return o0;
    }

    /** f()Lj6/d$a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k6.k$b.$allocate();
        o1 = api.o6.C.class;
        ((api.k6.k$b) o0).$init(self, o1);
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
        arg1 = ((api.k6.k) self).o(arg1);
        return arg1;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o6.B.class);
        ((api.k6.k) self).q(arg1);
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

    /** o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/B; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.p.b();
        arg1 = api.o6.B.e0(arg1, o0);
        return arg1;
    }

    /** q(Lo6/B;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.B) arg1).c0();
                    i1 = ((api.k6.k) self).n();
                    api.q6.z.c(i0, i1);
                    o0 = ((api.o6.B) arg1).a0();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.h) o0).size();
                    i1 = 16;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.o6.B) arg1).b0();
                    api.k6.k.r(arg1);
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "key too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
