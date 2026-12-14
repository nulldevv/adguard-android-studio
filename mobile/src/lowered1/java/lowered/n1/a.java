package lowered.n1;

/** n1.a */
public final class a {
    /** Ln1/a; */
    public static Object a;
    /** LC3/n; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.n1.a.$allocate();
        ((api.n1.a) o0).$init();
        api.n1.a.a = o0;
        o0 = api.C3.q.a;
        o1 = api.n1.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.n1.a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b([BLjava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bytes";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "algorithm";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                case 1:
                    try {
                        arg2 = api.java.security.MessageDigest.getInstance(arg2);
                        ((api.java.security.MessageDigest) arg2).update(arg1);
                        arg1 = api.n1.a.a;
                        arg2 = ((api.java.security.MessageDigest) arg2).digest();
                        o0 = " ";
                        arg1 = ((api.n1.a) arg1).a(arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.n1.a.b;
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot get SHA-fingerprint, caught an ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg2).n(arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** c([B)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.n1.a.a;
        o1 = ":";
        arg1 = ((api.n1.a) o0).a(arg1, o1);
        return arg1;
    }

    /** d(Ljava/security/cert/X509Certificate;)Ljava/util/List; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 22; continue; }
                case 1:
                    arg1 = ((api.java.security.cert.X509Certificate) arg1).getSubjectAlternativeNames();
                    if (arg1 == null) { block = 22; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 21; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    i3 = ((api.java.util.List) o2).size();
                    i4 = 2;
                    if (i3 != i4) { block = 18; continue; }
                case 5:
                    i3 = 0;
                    o3 = null;
                    o3 = ((api.java.util.List) o2).get(i3);
                    i5 = (o3 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    block = 8; continue;
                case 7:
                    o3 = o0;
                case 8:
                    i5 = 1;
                    o2 = ((api.java.util.List) o2).get(i5);
                    i5 = (o2 instanceof api.java.lang.String ? 1 : 0);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    block = 11; continue;
                case 10:
                    o2 = o0;
                case 11:
                    o2 = api.e7.t.a(o3, o2);
                    o3 = ((api.e7.n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    o2 = ((api.e7.n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o3 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i5 = ((api.java.lang.Integer) o3).intValue();
                    if (i5 == i4) { block = 19; continue; }
                case 14:
                    if (o3 != null) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i4 = 7;
                    if (i3 != i4) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o2 = o0;
                case 19:
                    if (o2 == null) { block = 3; continue; }
                case 20:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 21:
                    o0 = o1;
                case 22:
                    if (o0 != null) { block = 24; continue; }
                case 23:
                    o0 = api.f7.q.m();
                case 24:
                    return o0;
            }
        }
    }

    /** a([BLjava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o6 = api.n1.a$a.e;
                    i7 = 30;
                    i8 = 0;
                    o8 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = arg1;
                    o1 = arg2;
                    arg1 = api.f7.i.c0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = "";
                case 3:
                    return arg1;
            }
        }
    }
}
