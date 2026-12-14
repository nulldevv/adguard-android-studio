package lowered.k0;

/** k0.g */
public final class g {
    /** Lk0/g$a; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** Lr4/m; */
    public Object e;
    /** Ll0/a; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k0.g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k0.g$a) o0).$init(o1);
        api.k0.g.g = o0;
        o0 = api.C3.q.a;
        o1 = api.k0.g.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.k0.g.h = o0;
        return;
    }

    /** <init>(ILn4/n;Lr4/m;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "point";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "zipper";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.k0.a) self).$init(arg1, arg2);
        ((api.k0.g) self).e = arg3;
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.k0.g) self).f = o0;
        o0 = api.k0.g.h;
        o1 = "ZIP structure cleared";
        ((api.C3.n) o0).debug(o1);
        return;
    }

    /** f(Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "predicate";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.k0.g) self).f;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.k0.g$b.$allocate();
                    ((api.k0.g$b) o1).$init(arg1);
                    arg1 = ((api.l0.a) o0).b(o1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.q.m();
                case 3:
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/util/List; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dirPath";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.k0.g) self).f;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.l0.a) o0).c(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.r4.i.class);
                    i2 = ((api.r4.i) o2).b();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 6:
                    o0 = api.f7.q.m();
                case 7:
                    return o0;
            }
        }
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k0.g) self).f;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l0.a) o0).e();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.f7.q.m();
                case 3:
                    return o0;
            }
        }
    }

    /** i(Landroid/net/Uri;)Z */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.android.net.Uri) arg1).getScheme();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    i2 = 0x2ff57c;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = "file";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.android.net.Uri) arg1).getPath();
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    o0 = ((api.android.net.Uri) arg1).$toString();
                    block = 7; continue;
                case 6:
                    o0 = ((api.android.net.Uri) arg1).$toString();
                case 7:
                    api.kotlin.jvm.internal.p.d(o0);
                    o1 = api.l0.a.c;
                    o2 = ((api.k0.g) self).e;
                    o0 = ((api.l0.a$a) o1).b(o2, o0);
                    ((api.k0.g) self).f = o0;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.k0.g.h;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to load ZIP structure from URI: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).error(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 9:
                    arg1 = api.k0.g.h;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.l0.a) o0).f();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Loaded ZIP structure: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = " entries";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) arg1).info(o0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** j(Ljava/lang/String;)[B */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "relativePath";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.k0.g) self).f;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.k0.g.h;
                    o0 = "ZIP structure not loaded, call loadZipStructure() first";
                    ((api.C3.n) arg1).warn(o0);
                    return o1;
                case 2:
                    i2 = 1;
                    o2 = new char[i2];
                    i3 = 47;
                    i4 = 0;
                    o4 = null;
                    ((char[]) o2)[i4] = (char) i3;
                    arg1 = api.N8.o.g1(arg1, o2);
                    o2 = ((api.l0.a) o0).d(arg1);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o0 = api.k0.g.h;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "File not found in ZIP: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).debug(arg1);
                    return o1;
                case 4:
                    arg1 = ((api.k0.g) self).e;
                    o0 = ((api.l0.a) o0).g();
                    o1 = ((api.r4.i) o2).a();
                    arg1 = ((api.r4.m) arg1).a(o0, o1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = api.k0.g.h;
                    o1 = ((api.r4.i) o2).a();
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Read file ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = " (";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o1 = " bytes)";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o0).debug(o1);
                    block = 7; continue;
                case 6:
                    o0 = api.k0.g.h;
                    o1 = ((api.r4.i) o2).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to read file \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "\' from ZIP";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).warn(o1);
                case 7:
                    return arg1;
            }
        }
    }

    /** k(Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "relativePath";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.k0.g) self).j(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.N8.o.r(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
