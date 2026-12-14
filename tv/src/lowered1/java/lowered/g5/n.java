package lowered.g5;

/** g5.n */
public final class n {
    /** Ln5/a; */
    public static Object a;
    /** Lf5/k; */
    public static Object b;
    /** Lf5/j; */
    public static Object c;
    /** Lf5/c; */
    public static Object d;
    /** Lf5/b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "type.googleapis.com/google.crypto.tink.HmacKey";
        o0 = api.f5.t.e(o0);
        api.g5.n.a = o0;
        o1 = api.Y4.j.$allocate();
        ((api.Y4.j) o1).$init();
        o2 = api.g5.l.class;
        o3 = api.f5.p.class;
        o1 = api.f5.k.a(o1, o2, o3);
        api.g5.n.b = o1;
        o1 = api.Y4.k.$allocate();
        ((api.Y4.k) o1).$init();
        o1 = api.f5.j.a(o1, o0, o3);
        api.g5.n.c = o1;
        o1 = api.Y4.l.$allocate();
        ((api.Y4.l) o1).$init();
        o2 = api.g5.i.class;
        o3 = api.f5.o.class;
        o1 = api.f5.c.a(o1, o2, o3);
        api.g5.n.d = o1;
        o1 = api.g5.m.$allocate();
        ((api.g5.m) o1).$init();
        o0 = api.f5.b.a(o1, o0, o3);
        api.g5.n.e = o0;
        return;
    }

    /** a(Lf5/o;LX4/y;)Lg5/i; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.g5.n.b(arg1, arg2);
        return arg1;
    }

    /** b(Lf5/o;LX4/y;)Lg5/i; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f5.o) arg1).f();
                    o1 = "type.googleapis.com/google.crypto.tink.HmacKey";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.f5.o) arg1).g();
                        o1 = api.com.google.crypto.tink.shaded.protobuf.p.b();
                        o0 = api.k5.B.e0(o0, o1);
                        i1 = ((api.k5.B) o0).c0();
                        if (i1 != 0) { block = 3; continue; }
                    } catch (caught.api.com.google.crypto.tink.shaded.protobuf.B error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.g5.l.a();
                        o2 = ((api.k5.B) o0).a0();
                        i2 = ((api.com.google.crypto.tink.shaded.protobuf.h) o2).size();
                        o1 = ((api.g5.l$b) o1).c(i2);
                        o2 = ((api.k5.B) o0).b0();
                        i2 = ((api.k5.D) o2).a0();
                        o1 = ((api.g5.l$b) o1).d(i2);
                        o2 = ((api.k5.B) o0).b0();
                        o2 = ((api.k5.D) o2).Z();
                        o2 = api.g5.n.e(o2);
                        o1 = ((api.g5.l$b) o1).b(o2);
                        o2 = ((api.f5.o) arg1).e();
                        o2 = api.g5.n.f(o2);
                        o1 = ((api.g5.l$b) o1).e(o2);
                        o1 = ((api.g5.l$b) o1).a();
                        o2 = api.g5.i.c();
                        o1 = ((api.g5.i$b) o2).e(o1);
                        o0 = ((api.k5.B) o0).a0();
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.h) o0).w();
                        arg2 = api.X4.y.b(arg2);
                        arg2 = api.n5.b.a(o0, arg2);
                        arg2 = ((api.g5.i$b) o1).d(arg2);
                        arg1 = ((api.f5.o) arg1).c();
                        arg1 = ((api.g5.i$b) arg2).c(arg1);
                        arg1 = ((api.g5.i$b) arg1).a();
                        return arg1;
                    } catch (caught.api.com.google.crypto.tink.shaded.protobuf.B error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        arg2 = "Only version 0 keys are accepted";
                        ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (caught.api.com.google.crypto.tink.shaded.protobuf.B error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Parsing HmacKey failed";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Wrong type URL in call to HmacProtoSerialization.parseKey";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()V */
    public static void c() throws Throwable {
        Object o0 = null;
        o0 = api.f5.i.a();
        api.g5.n.d(o0);
        return;
    }

    /** d(Lf5/i;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.g5.n.b;
        ((api.f5.i) arg1).h(o0);
        o0 = api.g5.n.c;
        ((api.f5.i) arg1).g(o0);
        o0 = api.g5.n.d;
        ((api.f5.i) arg1).f(o0);
        o0 = api.g5.n.e;
        ((api.f5.i) arg1).e(o0);
        return;
    }

    /** e(Lk5/A;)Lg5/l$c; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g5.n$a.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 9; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i1 = 4;
                    if (i0 == i1) { block = 7; continue; }
                case 4:
                    i1 = 5;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    arg1 = api.g5.l$c.f;
                    return arg1;
                case 6:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to parse HashType: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA0 = ((api.k5.A) arg1).getNumber();
                    ((api.java.lang.StringBuilder) o1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 7:
                    arg1 = api.g5.l$c.e;
                    return arg1;
                case 8:
                    arg1 = api.g5.l$c.d;
                    return arg1;
                case 9:
                    arg1 = api.g5.l$c.c;
                    return arg1;
                case 10:
                    arg1 = api.g5.l$c.b;
                    return arg1;
            }
        }
    }

    /** f(Lk5/O;)Lg5/l$d; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g5.n$a.b;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    arg1 = api.g5.l$d.e;
                    return arg1;
                case 5:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to parse OutputPrefixType: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA0 = ((api.k5.O) arg1).getNumber();
                    ((api.java.lang.StringBuilder) o1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    arg1 = api.g5.l$d.d;
                    return arg1;
                case 7:
                    arg1 = api.g5.l$d.c;
                    return arg1;
                case 8:
                    arg1 = api.g5.l$d.b;
                    return arg1;
            }
        }
    }
}
