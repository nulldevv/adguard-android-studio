package lowered.Y4;

/** Y4.s */
public final class s {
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
        o0 = "type.googleapis.com/google.crypto.tink.AesGcmKey";
        o0 = api.f5.t.e(o0);
        api.Y4.s.a = o0;
        o1 = api.Y4.j.$allocate();
        ((api.Y4.j) o1).$init();
        o2 = api.Y4.q.class;
        o3 = api.f5.p.class;
        o1 = api.f5.k.a(o1, o2, o3);
        api.Y4.s.b = o1;
        o1 = api.Y4.k.$allocate();
        ((api.Y4.k) o1).$init();
        o1 = api.f5.j.a(o1, o0, o3);
        api.Y4.s.c = o1;
        o1 = api.Y4.l.$allocate();
        ((api.Y4.l) o1).$init();
        o2 = api.Y4.o.class;
        o3 = api.f5.o.class;
        o1 = api.f5.c.a(o1, o2, o3);
        api.Y4.s.d = o1;
        o1 = api.Y4.r.$allocate();
        ((api.Y4.r) o1).$init();
        o0 = api.f5.b.a(o1, o0, o3);
        api.Y4.s.e = o0;
        return;
    }

    /** a(Lf5/o;LX4/y;)LY4/o; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.Y4.s.b(arg1, arg2);
        return arg1;
    }

    /** b(Lf5/o;LX4/y;)LY4/o; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f5.o) arg1).f();
                    o1 = "type.googleapis.com/google.crypto.tink.AesGcmKey";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.f5.o) arg1).g();
                        o1 = api.com.google.crypto.tink.shaded.protobuf.p.b();
                        o0 = api.k5.r.b0(o0, o1);
                        i1 = ((api.k5.r) o0).Z();
                        if (i1 != 0) { block = 3; continue; }
                    } catch (caught.api.com.google.crypto.tink.shaded.protobuf.B error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.Y4.q.a();
                        o2 = ((api.k5.r) o0).Y();
                        i2 = ((api.com.google.crypto.tink.shaded.protobuf.h) o2).size();
                        o1 = ((api.Y4.q$b) o1).c(i2);
                        i2 = 12;
                        o1 = ((api.Y4.q$b) o1).b(i2);
                        i2 = 16;
                        o1 = ((api.Y4.q$b) o1).d(i2);
                        o2 = ((api.f5.o) arg1).e();
                        o2 = api.Y4.s.e(o2);
                        o1 = ((api.Y4.q$b) o1).e(o2);
                        o1 = ((api.Y4.q$b) o1).a();
                        o2 = api.Y4.o.a();
                        o1 = ((api.Y4.o$b) o2).e(o1);
                        o0 = ((api.k5.r) o0).Y();
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.h) o0).w();
                        arg2 = api.X4.y.b(arg2);
                        arg2 = api.n5.b.a(o0, arg2);
                        arg2 = ((api.Y4.o$b) o1).d(arg2);
                        arg1 = ((api.f5.o) arg1).c();
                        arg1 = ((api.Y4.o$b) arg2).c(arg1);
                        arg1 = ((api.Y4.o$b) arg1).a();
                        return arg1;
                    } catch (caught.api.com.google.crypto.tink.shaded.protobuf.B error) {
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
                    }
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Parsing AesGcmKey failed";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Wrong type URL in call to AesGcmParameters.parseParameters";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()V */
    public static void c() throws Throwable {
        Object o0 = null;
        o0 = api.f5.i.a();
        api.Y4.s.d(o0);
        return;
    }

    /** d(Lf5/i;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Y4.s.b;
        ((api.f5.i) arg1).h(o0);
        o0 = api.Y4.s.c;
        ((api.f5.i) arg1).g(o0);
        o0 = api.Y4.s.d;
        ((api.f5.i) arg1).f(o0);
        o0 = api.Y4.s.e;
        ((api.f5.i) arg1).e(o0);
        return;
    }

    /** e(Lk5/O;)LY4/q$c; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y4.s$a.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    arg1 = api.Y4.q$c.d;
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
                    arg1 = api.Y4.q$c.c;
                    return arg1;
                case 7:
                    arg1 = api.Y4.q$c.b;
                    return arg1;
            }
        }
    }
}
