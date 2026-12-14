package lowered.g5;

/** g5.f */
public final class f {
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
        o0 = "type.googleapis.com/google.crypto.tink.AesCmacKey";
        o0 = api.f5.t.e(o0);
        api.g5.f.a = o0;
        o1 = api.Y4.j.$allocate();
        ((api.Y4.j) o1).$init();
        o2 = api.g5.d.class;
        o3 = api.f5.p.class;
        o1 = api.f5.k.a(o1, o2, o3);
        api.g5.f.b = o1;
        o1 = api.Y4.k.$allocate();
        ((api.Y4.k) o1).$init();
        o1 = api.f5.j.a(o1, o0, o3);
        api.g5.f.c = o1;
        o1 = api.Y4.l.$allocate();
        ((api.Y4.l) o1).$init();
        o2 = api.g5.a.class;
        o3 = api.f5.o.class;
        o1 = api.f5.c.a(o1, o2, o3);
        api.g5.f.d = o1;
        o1 = api.g5.e.$allocate();
        ((api.g5.e) o1).$init();
        o0 = api.f5.b.a(o1, o0, o3);
        api.g5.f.e = o0;
        return;
    }

    /** a(Lf5/o;LX4/y;)Lg5/a; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.g5.f.b(arg1, arg2);
        return arg1;
    }

    /** b(Lf5/o;LX4/y;)Lg5/a; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f5.o) arg1).f();
                    o1 = "type.googleapis.com/google.crypto.tink.AesCmacKey";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.f5.o) arg1).g();
                        o1 = api.com.google.crypto.tink.shaded.protobuf.p.b();
                        o0 = api.k5.a.d0(o0, o1);
                        i1 = ((api.k5.a) o0).b0();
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
                        o1 = api.g5.d.a();
                        o2 = ((api.k5.a) o0).Z();
                        i2 = ((api.com.google.crypto.tink.shaded.protobuf.h) o2).size();
                        o1 = ((api.g5.d$b) o1).b(i2);
                        o2 = ((api.k5.a) o0).a0();
                        i2 = ((api.k5.c) o2).Y();
                        o1 = ((api.g5.d$b) o1).c(i2);
                        o2 = ((api.f5.o) arg1).e();
                        o2 = api.g5.f.e(o2);
                        o1 = ((api.g5.d$b) o1).d(o2);
                        o1 = ((api.g5.d$b) o1).a();
                        o2 = api.g5.a.c();
                        o1 = ((api.g5.a$b) o2).e(o1);
                        o0 = ((api.k5.a) o0).Z();
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.h) o0).w();
                        arg2 = api.X4.y.b(arg2);
                        arg2 = api.n5.b.a(o0, arg2);
                        arg2 = ((api.g5.a$b) o1).c(arg2);
                        arg1 = ((api.f5.o) arg1).c();
                        arg1 = ((api.g5.a$b) arg2).d(arg1);
                        arg1 = ((api.g5.a$b) arg1).a();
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
                    arg2 = "Parsing AesCmacKey failed";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Wrong type URL in call to AesCmacParameters.parseParameters";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()V */
    public static void c() throws Throwable {
        Object o0 = null;
        o0 = api.f5.i.a();
        api.g5.f.d(o0);
        return;
    }

    /** d(Lf5/i;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.g5.f.b;
        ((api.f5.i) arg1).h(o0);
        o0 = api.g5.f.c;
        ((api.f5.i) arg1).g(o0);
        o0 = api.g5.f.d;
        ((api.f5.i) arg1).f(o0);
        o0 = api.g5.f.e;
        ((api.f5.i) arg1).e(o0);
        return;
    }

    /** e(Lk5/O;)Lg5/d$c; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g5.f$a.a;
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
                    arg1 = api.g5.d$c.e;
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
                    arg1 = api.g5.d$c.d;
                    return arg1;
                case 7:
                    arg1 = api.g5.d$c.c;
                    return arg1;
                case 8:
                    arg1 = api.g5.d$c.b;
                    return arg1;
            }
        }
    }
}
