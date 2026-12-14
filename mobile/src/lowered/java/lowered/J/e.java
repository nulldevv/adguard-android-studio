package lowered.J;

/** J.e */
public final class e {
    /** LJ/e$b; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** LE1/B; */
    public Object a;
    /** LD1/a; */
    public Object b;
    /** Lj3/a; */
    public Object c;
    /** Lj3/a; */
    public Object d;
    /** Lj3/a; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.J.e$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.J.e$b) o0).$init(o1);
        api.J.e.f = o0;
        o0 = api.C3.q.a;
        o1 = api.J.e.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.J.e.g = o0;
        return;
    }

    /** <init>(LE1/B;LD1/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0;
        long l2 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = "storage";
        api.kotlin.jvm.internal.p.g(o1, o3);
        o3 = "configurations";
        api.kotlin.jvm.internal.p.g(o2, o3);
        ((api.java.lang.Object) self).$init();
        ((api.J.e) o0).a = o1;
        ((api.J.e) o0).b = o2;
        o1 = api.j3.a.$allocate();
        o5 = api.j3.b$a.$allocate();
        l2 = 5000L;
        ((api.j3.b$a) o5).$init(l2);
        o8 = api.J.e$d.$allocate();
        ((api.J.e$d) o8).$init(o0);
        i9 = 4;
        i10 = 0;
        o10 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o4 = o1;
        ((api.j3.a) o4).$init(o5, i6, i7, o8, i9, o10);
        ((api.J.e) o0).c = o1;
        o1 = api.j3.a.$allocate();
        o3 = api.j3.b$b.b;
        o15 = api.J.e$j.$allocate();
        ((api.J.e$j) o15).$init(o0);
        i16 = 6;
        i17 = 0;
        o17 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        o11 = o1;
        o12 = o3;
        ((api.j3.a) o11).$init(o12, i13, i14, o15, i16, o17);
        ((api.J.e) o0).d = o1;
        o1 = api.j3.a.$allocate();
        o6 = api.J.e$i.$allocate();
        ((api.J.e$i) o6).$init(o0);
        i7 = 6;
        i8 = 0;
        o8 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o2 = o1;
        ((api.j3.a) o2).$init(o3, i4, i5, o6, i7, o8);
        ((api.J.e) o0).e = o1;
        return;
    }

    /** a(LJ/e;)LJ/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.J.e) arg1).p();
        return arg1;
    }

    /** b(LJ/e;)LJ/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.J.e) arg1).t();
        return arg1;
    }

    /** c(LJ/e;)LJ/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.J.e) arg1).u();
        return arg1;
    }

    /** A(LI5/b$b;Z)Z */
    public static int A(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Mount directory ";
                    arg1 = ((api.J.e) self).w(arg1);
                case 1:
                    try {
                        o1 = api.J.e.g;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o3 = ", readonly ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(arg2);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).info(o2);
                        if (arg2 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = "ro,remount";
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = "rw,remount";
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "mount -o ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = " ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        o3 = api.I5.c.a;
                        o2 = ((api.I5.c) o3).b(o2);
                        o5 = "\n";
                        i11 = 62;
                        i12 = 0;
                        o12 = null;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        i9 = 0;
                        o9 = null;
                        i10 = 0;
                        o10 = null;
                        o4 = o2;
                        o3 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        ((api.java.lang.StringBuilder) o4).append(arg1);
                        o0 = " result: ";
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o0 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.n) o1).debug(o0);
                        iA1 = ((api.java.util.List) o2).isEmpty();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = api.J.e.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error mount directory ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ", readOnly ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).error(arg1, o0);
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return iA1;
            }
        }
    }

    /** B(Ljava/lang/String;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = "/data/misc/user/0/cacerts-removed";
                    ((api.java.io.File) o0).$init$2(o1, arg1);
                    iA1 = ((api.java.io.File) o0).exists();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.io.File) o0).getAbsolutePath();
                    o0 = api.J.e.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Remove certificate ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = " from black list";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).info(o1);
                    api.kotlin.jvm.internal.p.d(arg1);
                    ((api.J.e) self).E(arg1);
                case 2:
                    return;
            }
        }
    }

    /** C(LJ/q;)LJ/g; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "certificateType";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.J.e.g;
                    o1 = "Request \'remove certificate\' received";
                    ((api.C3.n) o0).info(o1);
                    o1 = api.I5.c.a;
                    o1 = ((api.I5.c) o1).f();
                    o2 = api.I5.b$a.a;
                    i2 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "Can\'t remove certificate, device is not rooted";
                    ((api.C3.n) o0).warn(arg1);
                    arg1 = api.J.g$c.b;
                    block = 4; continue;
                case 2:
                    i0 = (o1 instanceof api.I5.b$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.I5.b$c.class);
                    o0 = ((api.I5.b$c) o1).a();
                    arg1 = ((api.J.e) self).D(o0, arg1);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** D(LI5/b$b;LJ/q;)LJ/g; */
    public static Object D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.e) self).m(arg2);
                    o0 = ((api.j3.a) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.J.a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.J.g$a.b;
                    o0 = api.J.e.g;
                    arg2 = ((api.java.lang.Enum) arg2).name();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Certificate ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = " missing in cache";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).error(arg2);
                    return arg1;
                case 2:
                    o1 = ((api.J.e) self).x(arg1);
                    o0 = ((api.J.e) self).j(o1, o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.J.g$b.$allocate();
                    ((api.J.g$b) arg1).$init(o1);
                    o0 = api.J.e.g;
                    arg2 = ((api.java.lang.Enum) arg2).name();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Can\'t find a certificate ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = " in the system storage with path: ";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).warn(arg2);
                    return arg1;
                case 4:
                    o1 = api.J.e.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The certificate file path: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).info(o2);
                    i2 = 0;
                    o2 = null;
                    i2 = ((api.J.e) self).A(arg1, i2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    arg1 = "Cannot mount system directory on read-write mode";
                    ((api.C3.n) o1).error(arg1);
                    arg1 = api.J.g$e.b;
                    return arg1;
                case 6:
                    i1 = 1;
                case 7:
                    try {
                        o0 = ((api.java.io.File) o0).getAbsolutePath();
                        o2 = "getAbsolutePath(...)";
                        api.kotlin.jvm.internal.p.f(o0, o2);
                        ((api.J.e) self).E(o0);
                        ((api.J.e) self).G(arg2);
                        arg2 = api.J.g$f.b;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    ((api.J.e) self).A(arg1, i1);
                    block = 13; continue;
                case 9:
                    arg2 = caughtError;
                    block = 14; continue;
                case 10:
                    o0 = caughtError;
                case 11:
                    try {
                        o2 = api.J.e.g;
                        arg2 = ((api.java.lang.Enum) arg2).name();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Error occurred while removing ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg2);
                        arg2 = " certificate:\n";
                        ((api.java.lang.StringBuilder) o3).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.n) o2).error(arg2, o0);
                        arg2 = api.J.g$d.$allocate();
                        ((api.J.g$d) arg2).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    block = 8; continue;
                case 13:
                    return arg2;
                case 14:
                    ((api.J.e) self).A(arg1, i1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** E(Ljava/lang/String;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l2 = 0L;
        o0 = api.J.e.g;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Remove certificate ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.n) o0).info(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "rm ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = api.I5.c.a;
        arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1};
        l2 = 2L;
        o4 = ((api.I5.c) o1).c(arg1, l2);
        i11 = 62;
        i12 = 0;
        o12 = null;
        o5 = "\n";
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        arg1 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Remove certificate result: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.n) o0).debug(arg1);
        return;
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.e) self).c;
        ((api.j3.a) o0).g();
        return;
    }

    /** G(LJ/q;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.e) self).m(arg1);
                    ((api.j3.a) o0).g();
                    o0 = api.J.e$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.J.e) self).a;
                    ((api.E1.B) arg1).R3(o1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.J.e) self).a;
                    ((api.E1.B) arg1).H3(o1);
                case 5:
                    return;
            }
        }
    }

    /** H(Ljava/lang/String;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.e) self).a;
        ((api.E1.B) o0).H3(arg1);
        return;
    }

    /** I(Ljava/lang/String;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.e) self).a;
        ((api.E1.B) o0).R3(arg1);
        return;
    }

    /** J(LJ/a;Lt7/a;)Z */
    public static int J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.a) arg1).a();
                    arg1 = ((api.J.a) arg1).c();
                    arg1 = api.com.adguard.corelibs.proxy.ProxyUtils.validateCertKeyPair(o0, arg1);
                    o0 = api.com.adguard.corelibs.proxy.ProxyUtils$CAValidationStatus.OK;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    ((api.t7.a) arg2).invoke();
                case 5:
                    return iA1;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/security/cert/X509Certificate;LJ/a;LC5/b;LC5/b;Ljava/lang/String;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.security.cert.Certificate) arg2).getEncoded();
                    i1 = 0;
                    o1 = null;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.J.a) arg3).a();
                    block = 3; continue;
                case 2:
                    arg3 = o1;
                case 3:
                    iA3 = api.java.util.Arrays.$equals$4(arg3, o0);
                    if (iA3 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.J.e.g;
                    arg2 = ((api.java.security.cert.X509Certificate) arg2).getSubjectDN();
                    arg2 = ((api.java.security.Principal) arg2).getName();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "The encoded forms doesn\'t equals for ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg6);
                    arg4 = " certificate ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) arg1).debug(arg2);
                    block = 12; continue;
                case 5:
                    arg2 = api.J.e.g;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "The AdGuard ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg6);
                    o0 = " certificate is stored by alias: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) arg2).debug(arg3);
                    iA3 = 0;
                    arg3 = null;
                    i0 = 2;
                    o2 = "system";
                    iA3 = api.N8.o.K(arg1, o2, iA3, i0, o1);
                    o0 = "The ";
                    if (iA3 == 0) { block = 9; continue; }
                case 6:
                    arg3 = ((api.C5.b) arg4).a();
                    if (arg3 == null) { block = 8; continue; }
                case 7:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg6);
                    arg5 = " certificate has already been stored in system certificates";
                    ((api.java.lang.StringBuilder) arg3).append(arg5);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) arg2).debug(arg3);
                case 8:
                    ((api.C5.b) arg4).e(arg1);
                    block = 12; continue;
                case 9:
                    arg3 = ((api.C5.b) arg5).a();
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg6);
                    arg4 = " certificate has already been stored in user certificates";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) arg2).debug(arg3);
                case 11:
                    ((api.C5.b) arg5).e(arg1);
                case 12:
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.e) self).e;
        ((api.j3.a) o0).g();
        o0 = ((api.J.e) self).c;
        ((api.j3.a) o0).g();
        o0 = ((api.J.e) self).a;
        i1 = 0;
        o1 = null;
        ((api.E1.B) o0).R3(o1);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.e) self).d;
        ((api.j3.a) o0).g();
        o0 = ((api.J.e) self).c;
        ((api.j3.a) o0).g();
        o0 = ((api.J.e) self).a;
        i1 = 0;
        o1 = null;
        ((api.E1.B) o0).H3(o1);
        return;
    }

    /** g(Ljava/lang/String;Ljava/lang/String;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.e.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Copy certificate ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = " to ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).info(o1);
                    o0 = api.kotlin.jvm.internal.L.a;
                    i0 = 2;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg1 = api.java.util.Arrays.copyOf(arg1, i0);
                    o0 = "cp -f %s %s";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    o0 = "format(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i1 = 1;
                    arg2 = api.java.util.Arrays.copyOf(arg2, i1);
                    o2 = "chmod 644 %s";
                    arg2 = api.java.lang.String.format(o2, arg2);
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1, (api.java.lang.String) arg2};
                    arg2 = api.I5.c.a;
                    l2 = 2L;
                    arg1 = ((api.I5.c) arg2).c(arg1, l2);
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    iA2 = iA2 ^ i1;
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.java.lang.Exception.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error while copy a certificate: \n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.Exception) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** h()LJ/f; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.e.g;
                    o1 = "Copying certificate to the system store";
                    ((api.C3.n) o0).info(o1);
                    o1 = api.I5.c.a;
                    o1 = ((api.I5.c) o1).f();
                    i2 = (o1 instanceof api.I5.b$a ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.J.f$c.b;
                    block = 4; continue;
                case 2:
                    i2 = (o1 instanceof api.I5.b$c ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.I5.b$c.class);
                    o1 = ((api.I5.b$c) o1).a();
                    o1 = ((api.J.e) self).i(o1);
                case 4:
                    o2 = ((api.J.f) o1).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Copy CA to system store result: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o0).debug(o2);
                    return o1;
                case 5:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** i(LI5/b$b;)LJ/f; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.e) self).v();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.J.f$a.b;
                    return arg1;
                case 2:
                    o1 = "/data/misc/user/0/cacerts-added";
                    o0 = ((api.J.e) self).j(o1, o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.J.f$b.b;
                    return arg1;
                case 4:
                    o1 = api.J.e.g;
                    o2 = ((api.java.io.File) o0).getPath();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The certificate file path: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).info(o2);
                    i2 = 0;
                    o2 = null;
                    i2 = ((api.J.e) self).A(arg1, i2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.J.f$f.b;
                    return arg1;
                case 6:
                    o2 = ((api.java.io.File) o0).getName();
                    o3 = "getName(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o3 = "\\.[0-9a-z]{1,2}$";
                    o4 = ".0";
                    i5 = 0;
                    o5 = null;
                    o2 = api.N8.o.E(o2, o3, o4, i5, i6, o7);
                    o3 = ((api.J.e) self).x(arg1);
                    o4 = api.java.io.File.separator;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    i4 = 1;
                case 7:
                    try {
                        o0 = ((api.java.io.File) o0).getAbsolutePath();
                        o5 = "getAbsolutePath(...)";
                        api.kotlin.jvm.internal.p.f(o0, o5);
                        ((api.J.e) self).g(o0, o3);
                        ((api.J.e) self).B(o2);
                        o0 = api.J.f$e.b;
                        o2 = "The certificate has been copied";
                        ((api.C3.n) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    ((api.J.e) self).A(arg1, i4);
                    block = 12; continue;
                case 9:
                    o0 = caughtError;
                case 10:
                    try {
                        o1 = api.J.e.g;
                        o2 = "Error while copying certificate to the system store";
                        ((api.C3.n) o1).error(o2, o0);
                        o1 = api.J.f$d.$allocate();
                        ((api.J.f$d) o1).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    ((api.J.e) self).A(arg1, i4);
                    o0 = o1;
                case 12:
                    return o0;
                case 13:
                    o0 = caughtError;
                    ((api.J.e) self).A(arg1, i4);
                    throw (Throwable) o0;
            }
        }
    }

    /** j(Ljava/lang/String;LJ/a;)Ljava/io/File; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.a) arg2).b();
                    o0 = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairToPEM(o0);
                    api.kotlin.jvm.internal.p.d(o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    o2 = "-----BEGIN PRIVATE KEY-----";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o0;
                    i1 = api.N8.o.c0(o1, o2, i3, i4, i5, o6);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.d(o0);
                    o0 = ((api.java.lang.String) o0).substring(i2, i1);
                    o1 = "substring(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    block = 3; continue;
                case 2:
                    o0 = o3;
                case 3:
                    o1 = ((api.J.a) arg2).b();
                    o1 = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairToKeyStoreEntry(o1);
                    o1 = ((api.java.security.KeyStore$PrivateKeyEntry) o1).getCertificate();
                    i4 = (o1 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.java.security.cert.X509Certificate.class);
                    block = 6; continue;
                case 5:
                    o1 = o3;
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.J.e.g;
                    arg2 = "Can\'t cast to X509Certificate";
                    ((api.C3.n) arg1).info(arg2);
                    return o3;
                case 8:
                    o1 = ((api.java.security.cert.X509Certificate) o1).getIssuerX500Principal();
                    o1 = ((api.javax.security.auth.x500.X500Principal) o1).getEncoded();
                    o4 = "getEncoded(...)";
                    api.kotlin.jvm.internal.p.f(o1, o4);
                    o1 = ((api.J.e) self).z(o1);
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.J.e.g;
                    arg2 = "Can\'t get md5 from certificate";
                    ((api.C3.n) arg1).error(arg2);
                    return o3;
                case 10:
                    o4 = api.kotlin.jvm.internal.L.a;
                    i4 = 3;
                    i4 = ((byte[]) o1)[i4];
                    i4 = (byte) i4;
                    o4 = api.java.lang.Byte.valueOf(i4);
                    i5 = 2;
                    i5 = ((byte[]) o1)[i5];
                    i5 = (byte) i5;
                    o5 = api.java.lang.Byte.valueOf(i5);
                    i6 = 1;
                    i6 = ((byte[]) o1)[i6];
                    i6 = (byte) i6;
                    o6 = api.java.lang.Byte.valueOf(i6);
                    i1 = ((byte[]) o1)[i2];
                    i1 = (byte) i1;
                    o1 = api.java.lang.Byte.valueOf(i1);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o6, (api.java.lang.Object) o1};
                    i2 = 4;
                    o1 = api.java.util.Arrays.copyOf(o1, i2);
                    o2 = "%02x%02x%02x%02x";
                    o1 = api.java.lang.String.format(o2, o1);
                    o2 = "format(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                case 11:
                    try {
                        arg2 = ((api.J.a) arg2).a();
                        o3 = ((api.J.e) self).l(arg1, o1, arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    arg1 = caughtError;
                    arg2 = api.J.e.g;
                    o0 = "Failed to get certificate file";
                    ((api.C3.n) arg2).error(o0, arg1);
                case 14:
                    return o3;
            }
        }
    }

    /** k()LJ/c; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i1 = 0, i3 = 0, i4 = 0, i12 = 0, i14 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o0 = api.J.e.g;
                    o1 = "Request \'find a CA certificate in the Key store\' received";
                    ((api.C3.n) o0).info(o1);
                    o1 = ((api.J.e) o8).d;
                    o1 = ((api.j3.a) o1).b();
                    o9 = o1;
                    o9 = bridge.Runtime.cast(o9, api.J.a.class);
                    o1 = ((api.J.e) o8).e;
                    o1 = ((api.j3.a) o1).b();
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.J.a.class);
                case 1:
                    try {
                        o1 = "AndroidCAStore";
                        o11 = api.java.security.KeyStore.getInstance(o1);
                        i12 = 0;
                        o12 = null;
                        ((api.java.security.KeyStore) o11).load(o12);
                        o13 = ((api.java.security.KeyStore) o11).aliases();
                        o1 = "aliases(...)";
                        api.kotlin.jvm.internal.p.f(o13, o1);
                        api.kotlin.jvm.internal.p.d(o11);
                        o1 = "Let\'s find system and user certificates";
                        ((api.C3.n) o0).info(o1);
                        o0 = api.C5.b.$allocate();
                        i14 = 1;
                        ((api.C5.b) o0).$init(o12, i14, o12);
                        o15 = api.C5.b.$allocate();
                        ((api.C5.b) o15).$init(o12, i14, o12);
                        o7 = api.C5.b.$allocate();
                        ((api.C5.b) o7).$init(o12, i14, o12);
                        o6 = api.C5.b.$allocate();
                        ((api.C5.b) o6).$init(o12, i14, o12);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Enumeration) o13).hasMoreElements();
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.C5.b) o0).a();
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.C5.b) o15).a();
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.C5.b) o7).a();
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.C5.b) o6).a();
                        if (o1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o17 = o6;
                        o18 = o7;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = caughtError;
                        block = 68; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.java.util.Enumeration) o13).nextElement();
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o1 = ((api.java.security.KeyStore) o11).getCertificate(o2);
                        i3 = (o1 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                        if (i3 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.java.security.cert.X509Certificate.class);
                        o3 = o1;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o3 = o12;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        if (o3 != null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        o1 = ((api.java.security.cert.X509Certificate) o3).getSubjectDN();
                        o1 = ((api.java.security.Principal) o1).getName();
                        api.kotlin.jvm.internal.p.d(o1);
                        o4 = ((api.J.e) o8).b;
                        o4 = ((api.D1.a) o4).f();
                        i4 = api.N8.o.N(o1, o4, i14);
                        if (i4 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        api.kotlin.jvm.internal.p.d(o2);
                        o16 = "personal";
                        o1 = self;
                        o4 = o9;
                        o5 = o15;
                        o17 = o6;
                        o6 = o0;
                        o18 = o7;
                        o7 = o16;
                        ((api.J.e) o1).d(o2, o3, o4, o5, o6, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        o6 = o17;
                        o7 = o18;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        o17 = o6;
                        o18 = o7;
                        o4 = ((api.J.e) o8).b;
                        o4 = ((api.D1.a) o4).k();
                        i1 = api.N8.o.N(o1, o4, i14);
                        if (i1 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        api.kotlin.jvm.internal.p.d(o2);
                        o7 = "intermediate";
                        o1 = self;
                        o4 = o10;
                        o5 = o17;
                        o6 = o18;
                        ((api.J.e) o1).d(o2, o3, o4, o5, o6, o7);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    try {
                        o1 = api.J.e$a.$allocate();
                        o0 = ((api.C5.b) o0).a();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        o2 = ((api.C5.b) o18).a();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o3 = ((api.C5.b) o15).a();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                        o4 = ((api.C5.b) o17).a();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                        ((api.J.e$a) o1).$init(o0, o2, o3, o4);
                        o0 = ((api.J.e$a) o1).a();
                        o2 = ((api.J.e$a) o1).b();
                        o3 = ((api.J.e$a) o1).c();
                        o1 = ((api.J.e$a) o1).d();
                        o4 = api.J.e.g;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Found certificate aliases: personalUser=[";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        o6 = "] intermediateUser=[";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o6 = "] personalSystem=[";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o3);
                        o6 = "] intermediateSystem=[";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o1);
                        o6 = "]";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.C3.n) o4).info(o5);
                        if (o3 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 21:
                    try {
                        if (o0 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    try {
                        if (o1 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    try {
                        if (o2 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    try {
                        o0 = api.J.c.PersonalInSystemAndUserStorageIntermediateInSystemAndUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 25:
                    try {
                        if (o3 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 26:
                    try {
                        if (o1 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 27:
                    try {
                        if (o2 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 28:
                    try {
                        o0 = api.J.c.PersonalInSystemStorageIntermediateInSystemAndUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 29:
                    try {
                        if (o0 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 30:
                    try {
                        if (o1 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 31:
                    try {
                        if (o2 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 32:
                    try {
                        o0 = api.J.c.PersonalInUserStorageIntermediateInSystemAndUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 33:
                    try {
                        if (o3 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 34:
                    try {
                        if (o0 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 35:
                    try {
                        if (o1 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 36:
                    try {
                        o0 = api.J.c.PersonalInSystemAndUserStorageIntermediateInSystemStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 37:
                    try {
                        if (o3 == null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 38:
                    try {
                        if (o0 == null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 39:
                    try {
                        if (o2 == null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 40:
                    try {
                        o0 = api.J.c.PersonalInSystemAndUserStorageIntermediateInUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 41:
                    try {
                        if (o1 == null) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 42:
                    try {
                        if (o2 == null) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 43:
                    try {
                        o0 = api.J.c.PersonalNotInstalledIntermediateInSystemAndUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 44:
                    try {
                        if (o3 == null) { block = 47; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 45:
                    try {
                        if (o1 == null) { block = 47; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 46:
                    try {
                        o0 = api.J.c.PersonalInSystemStorageIntermediateInSystemStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 47:
                    try {
                        if (o0 == null) { block = 50; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 48:
                    try {
                        if (o1 == null) { block = 50; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 49:
                    try {
                        o0 = api.J.c.PersonalInUserStorageIntermediateInSystemStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 50:
                    try {
                        if (o3 == null) { block = 53; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 51:
                    try {
                        if (o2 == null) { block = 53; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 52:
                    try {
                        o0 = api.J.c.PersonalInSystemStorageIntermediateInUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 53:
                    try {
                        if (o0 == null) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 54:
                    try {
                        if (o2 == null) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 55:
                    try {
                        o0 = api.J.c.PersonalInUserStorageIntermediateInUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 56:
                    try {
                        if (o3 == null) { block = 59; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 57:
                    try {
                        if (o0 == null) { block = 59; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 58:
                    try {
                        o0 = api.J.c.PersonalInSystemAndUserStorageIntermediateNotInstalled;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 59:
                    try {
                        if (o1 == null) { block = 61; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 60:
                    try {
                        o0 = api.J.c.PersonalNotInstalledIntermediateInSystemStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 61:
                    try {
                        if (o2 == null) { block = 63; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 62:
                    try {
                        o0 = api.J.c.PersonalNotInstalledIntermediateInUserStorage;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 63:
                    try {
                        if (o3 == null) { block = 65; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 64:
                    try {
                        o0 = api.J.c.PersonalInSystemStorageIntermediateNotInstalled;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 65:
                    try {
                        if (o0 == null) { block = 69; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 66:
                    try {
                        o0 = api.J.c.PersonalInUserStorageIntermediateNotInstalled;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 67:
                    return o0;
                case 68:
                    o1 = api.J.e.g;
                    o2 = "The error occurred while finding a certificate store type";
                    ((api.C3.n) o1).error(o2, o0);
                case 69:
                    o0 = api.J.c.PersonalNotInstalledIntermediateNotInstalled;
                    return o0;
            }
        }
    }

    /** l(Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;)Ljava/io/File; */
    public static Object l(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    arg1 = ((api.java.io.File) o0).listFiles();
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i5 = i2;
                case 2:
                    if (i5 >= i4) { block = 8; continue; }
                case 3:
                    o6 = ((Object[]) arg1)[i5];
                    i7 = ((api.java.io.File) o6).isFile();
                    if (i7 == 0) { block = 6; continue; }
                case 4:
                    o7 = ((api.java.io.File) o6).getName();
                    o8 = "getName(...)";
                    api.kotlin.jvm.internal.p.f(o7, o8);
                    i7 = api.N8.o.K(o7, arg2, i2, i0, o1);
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.Collection) o3).add(o6);
                case 6:
                    i5 = i5 + 1;
                    block = 2; continue;
                case 7:
                    o3 = api.f7.q.m();
                case 8:
                    arg1 = ((api.java.lang.Iterable) o3).iterator();
                case 9:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 15; continue; }
                case 10:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.io.File.class);
                    api.kotlin.jvm.internal.p.d(arg2);
                    o3 = api.q7.i.b(arg2);
                    i3 = api.java.util.Arrays.$equals$4(arg3, o3);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    return arg2;
                case 12:
                    o3 = api.N8.d.b;
                    o3 = api.q7.i.e(arg2, o3);
                    if (arg4 == null) { block = 9; continue; }
                case 13:
                    i3 = api.N8.o.K(o3, arg4, i2, i0, o1);
                    if (i3 == 0) { block = 9; continue; }
                case 14:
                    return arg2;
                case 15:
                    return o1;
            }
        }
    }

    /** m(LJ/q;)Lj3/a; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.e$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.e) self).e;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.e) self).d;
                case 5:
                    return arg1;
            }
        }
    }

    /** n()Ljava/lang/String; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.e) self).a;
        o0 = ((api.E1.B) o0).M3();
        return o0;
    }

    /** o()LJ/b; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.e) self).c;
        o0 = ((api.j3.a) o0).b();
        o0 = bridge.Runtime.cast(o0, api.J.b.class);
        return o0;
    }

    /** p()LJ/b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.J.e) self).k();
                    o0 = api.J.c.PersonalNotInstalledIntermediateNotInstalled;
                    i2 = 0;
                    o2 = null;
                    if (o1 != o0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o0 = ((api.J.e) self).d;
                    o0 = ((api.j3.a) o0).b();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.J.a.class);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o0 = ((api.J.e) self).e;
                    o0 = ((api.j3.a) o0).b();
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.J.a.class);
                    if (o6 != null) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    o0 = api.J.e$e.$allocate();
                    ((api.J.e$e) o0).$init(self);
                    i0 = ((api.J.e) self).J(o4, o0);
                    if (i0 == 0) { block = 26; continue; }
                case 7:
                    o0 = api.J.e$f.$allocate();
                    ((api.J.e$f) o0).$init(self);
                    i0 = ((api.J.e) self).J(o6, o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 26; continue;
                case 9:
                    o0 = ((api.J.a) o4).b();
                    o0 = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairToKeyStoreEntry(o0);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.java.security.KeyStore$PrivateKeyEntry) o0).getCertificate();
                    block = 12; continue;
                case 11:
                    o0 = o2;
                case 12:
                    i3 = (o0 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o0 = bridge.Runtime.cast(o0, api.java.security.cert.X509Certificate.class);
                    block = 15; continue;
                case 14:
                    o0 = o2;
                case 15:
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    return o2;
                case 17:
                    o3 = ((api.J.a) o6).b();
                    o3 = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairToKeyStoreEntry(o3);
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    o3 = ((api.java.security.KeyStore$PrivateKeyEntry) o3).getCertificate();
                    block = 20; continue;
                case 19:
                    o3 = o2;
                case 20:
                    i5 = (o3 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                    if (i5 == 0) { block = 22; continue; }
                case 21:
                    o3 = bridge.Runtime.cast(o3, api.java.security.cert.X509Certificate.class);
                    block = 23; continue;
                case 22:
                    o3 = o2;
                case 23:
                    if (o3 != null) { block = 25; continue; }
                case 24:
                    return o2;
                case 25:
                    o8 = api.J.b.$allocate();
                    o2 = ((api.J.e) self).b;
                    o2 = ((api.D1.a) o2).f();
                    o5 = ((api.J.e) self).b;
                    o5 = ((api.D1.a) o5).k();
                    o7 = ((api.java.security.cert.X509Certificate) o0).getNotAfter();
                    o9 = ((api.java.security.cert.X509Certificate) o3).getNotAfter();
                    o0 = o8;
                    o3 = o5;
                    o5 = o7;
                    o7 = o9;
                    ((api.J.b) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return o8;
                case 26:
                    return o2;
            }
        }
    }

    /** q()LJ/a; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.e) self).e;
        o0 = ((api.j3.a) o0).b();
        o0 = bridge.Runtime.cast(o0, api.J.a.class);
        return o0;
    }

    /** r()Ljava/lang/String; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.e) self).a;
        o0 = ((api.E1.B) o0).E3();
        return o0;
    }

    /** s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LJ/a; */
    public static Object s(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.J.e.g;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Let\'s get a ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        o2 = " CertKey pair from PEM";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.n) o0).info(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 1:
                    o1 = "The ";
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o3 = " CertKey pair is found in Storage, let\'s reuse it";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o0).info(o2);
                        arg2 = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairFromPEM(arg2);
                        if (arg2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        ((api.java.lang.StringBuilder) arg2).append(o1);
                        ((api.java.lang.StringBuilder) arg2).append(arg1);
                        o1 = " CertKey pair not found in Storage, let\'s generate it and use to extract date from PEM";
                        ((api.java.lang.StringBuilder) arg2).append(o1);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.C3.n) o0).info(arg2);
                        arg2 = api.com.adguard.corelibs.proxy.ProxyUtils.generateCACertKeyPair(arg3);
                        arg3 = api.com.adguard.corelibs.proxy.ProxyUtils.certKeyPairToPEM(arg2);
                        o0 = "certKeyPairToPEM(...)";
                        api.kotlin.jvm.internal.p.f(arg3, o0);
                        ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg3 = api.J.a.$allocate();
                        api.kotlin.jvm.internal.p.d(arg2);
                        ((api.J.a) arg3).$init(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg3;
                case 7:
                    arg2 = api.J.e.g;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "The error occurred while generate ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " CA certificate and private key";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) arg2).error(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** t()LJ/a; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.J.e) self).r();
        o1 = ((api.J.e) self).b;
        o1 = ((api.D1.a) o1).k();
        o2 = api.J.e$g.$allocate();
        ((api.J.e$g) o2).$init(self);
        o3 = "intermediate";
        o0 = ((api.J.e) self).s(o3, o0, o1, o2);
        return o0;
    }

    /** u()LJ/a; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.J.e) self).n();
        o1 = ((api.J.e) self).b;
        o1 = ((api.D1.a) o1).f();
        o2 = api.J.e$h.$allocate();
        ((api.J.e$h) o2).$init(self);
        o3 = "personal";
        o0 = ((api.J.e) self).s(o3, o0, o1, o2);
        return o0;
    }

    /** v()LJ/a; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.e) self).d;
        o0 = ((api.j3.a) o0).b();
        o0 = bridge.Runtime.cast(o0, api.J.a.class);
        return o0;
    }

    /** w(LI5/b$b;)Ljava/lang/String; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I5.b$b$a$b.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = "/sbin/.magisk/mirror/system_root";
                    i0 = ((api.J.e) self).y(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    arg1 = "/sbin/.magisk/mirror/system";
                    i0 = ((api.J.e) self).y(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = "/dev/cQnUR/.magisk/block/system_root";
                    block = 10; continue;
                case 6:
                    o0 = api.I5.b$b$a$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = api.I5.b$b$b.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    arg1 = "/system";
                case 10:
                    return arg1;
                case 11:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** x(LI5/b$b;)Ljava/lang/String; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.J.e) self).w(arg1);
                    o0 = "/sbin/.magisk/mirror/system_root";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "/system";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "/etc/security/cacerts";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** y(Ljava/lang/String;)Z */
    public static int y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.io.File.$allocate();
                        o2 = "/proc/mounts";
                        ((api.java.io.File) o1).$init(o2);
                        o2 = api.N8.d.b;
                        o1 = api.q7.i.e(o1, o2);
                        i2 = 2;
                        i3 = 0;
                        o3 = null;
                        i0 = api.N8.o.P(o1, arg1, i0, i2, o3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return i0;
            }
        }
    }

    /** z([B)[B */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "MD5";
                        o0 = api.java.security.MessageDigest.getInstance(o0);
                        arg1 = ((api.java.security.MessageDigest) o0).digest(arg1);
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    o0 = api.J.e.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error occurred while getting md5: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).error(arg1);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
