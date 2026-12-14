package lowered.c6;

/** c6.s */
public final class s {
    /** Lr6/a; */
    public static Object a;
    /** Lj6/k; */
    public static Object b;
    /** Lj6/j; */
    public static Object c;
    /** Lj6/c; */
    public static Object d;
    /** Lj6/b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "type.googleapis.com/google.crypto.tink.AesGcmKey";
        o0 = api.j6.t.e(o0);
        api.c6.s.a = o0;
        o1 = api.c6.j.$allocate();
        ((api.c6.j) o1).$init();
        o2 = api.c6.q.class;
        o3 = api.j6.p.class;
        o1 = api.j6.k.a(o1, o2, o3);
        api.c6.s.b = o1;
        o1 = api.c6.k.$allocate();
        ((api.c6.k) o1).$init();
        o1 = api.j6.j.a(o1, o0, o3);
        api.c6.s.c = o1;
        o1 = api.c6.l.$allocate();
        ((api.c6.l) o1).$init();
        o2 = api.c6.o.class;
        o3 = api.j6.o.class;
        o1 = api.j6.c.a(o1, o2, o3);
        api.c6.s.d = o1;
        o1 = api.c6.r.$allocate();
        ((api.c6.r) o1).$init();
        o0 = api.j6.b.a(o1, o0, o3);
        api.c6.s.e = o0;
        return;
    }

    /** a(Lj6/o;Lb6/y;)Lc6/o; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.c6.s.b(arg1, arg2);
        return arg1;
    }

    /** b(Lj6/o;Lb6/y;)Lc6/o; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j6.o) arg1).f();
                    o1 = "type.googleapis.com/google.crypto.tink.AesGcmKey";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.j6.o) arg1).g();
                        o1 = api.com.google.crypto.tink.shaded.protobuf.p.b();
                        o0 = api.o6.r.b0(o0, o1);
                        i1 = ((api.o6.r) o0).Z();
                        if (i1 != 0) { block = 3; continue; }
                    } catch (caught.api.com.google.crypto.tink.shaded.protobuf.B error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.c6.q.a();
                        o2 = ((api.o6.r) o0).Y();
                        i2 = ((api.com.google.crypto.tink.shaded.protobuf.h) o2).size();
                        o1 = ((api.c6.q$b) o1).c(i2);
                        i2 = 12;
                        o1 = ((api.c6.q$b) o1).b(i2);
                        i2 = 16;
                        o1 = ((api.c6.q$b) o1).d(i2);
                        o2 = ((api.j6.o) arg1).e();
                        o2 = api.c6.s.e(o2);
                        o1 = ((api.c6.q$b) o1).e(o2);
                        o1 = ((api.c6.q$b) o1).a();
                        o2 = api.c6.o.a();
                        o1 = ((api.c6.o$b) o2).e(o1);
                        o0 = ((api.o6.r) o0).Y();
                        o0 = ((api.com.google.crypto.tink.shaded.protobuf.h) o0).w();
                        arg2 = api.b6.y.b(arg2);
                        arg2 = api.r6.b.a(o0, arg2);
                        arg2 = ((api.c6.o$b) o1).d(arg2);
                        arg1 = ((api.j6.o) arg1).c();
                        arg1 = ((api.c6.o$b) arg2).c(arg1);
                        arg1 = ((api.c6.o$b) arg1).a();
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
        o0 = api.j6.i.a();
        api.c6.s.d(o0);
        return;
    }

    /** d(Lj6/i;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c6.s.b;
        ((api.j6.i) arg1).h(o0);
        o0 = api.c6.s.c;
        ((api.j6.i) arg1).g(o0);
        o0 = api.c6.s.d;
        ((api.j6.i) arg1).f(o0);
        o0 = api.c6.s.e;
        ((api.j6.i) arg1).e(o0);
        return;
    }

    /** e(Lo6/O;)Lc6/q$c; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c6.s$a.a;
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
                    arg1 = api.c6.q$c.d;
                    return arg1;
                case 5:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to parse OutputPrefixType: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA0 = ((api.o6.O) arg1).getNumber();
                    ((api.java.lang.StringBuilder) o1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    arg1 = api.c6.q$c.c;
                    return arg1;
                case 7:
                    arg1 = api.c6.q$c.b;
                    return arg1;
            }
        }
    }
}
