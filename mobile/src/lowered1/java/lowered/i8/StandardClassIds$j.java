package lowered.i8;

/** StandardClassIds.kt (i8.j) */
public final class StandardClassIds$j {
    /** Li8/c; */
    public static Object a;
    /** Li8/c; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.FqName.$allocate();
        o1 = "java.lang";
        ((api.i8.FqName) o0).$init(o1);
        api.i8.StandardClassIds$j.a = o0;
        o1 = "annotation";
        o1 = api.i8.Name.j(o1);
        o0 = ((api.i8.FqName) o0).c(o1);
        o1 = "child(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.i8.StandardClassIds$j.b = o0;
        return;
    }

    /** a(Ljava/lang/String;)Li8/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.k(arg1);
        return arg1;
    }

    /** b(Ljava/lang/String;)Li8/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.l(arg1);
        return arg1;
    }

    /** c(Ljava/lang/String;)Li8/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.m(arg1);
        return arg1;
    }

    /** d(Ljava/lang/String;)Li8/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.n(arg1);
        return arg1;
    }

    /** e(Ljava/lang/String;)Li8/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.o(arg1);
        return arg1;
    }

    /** f(Ljava/util/Map;)Ljava/util/Map; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.p(arg1);
        return arg1;
    }

    /** g(Li8/f;)Li8/b; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.q(arg1);
        return arg1;
    }

    /** h(Ljava/lang/String;)Li8/b; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.r(arg1);
        return arg1;
    }

    /** i(Ljava/lang/String;)Li8/b; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.s(arg1);
        return arg1;
    }

    /** j(Li8/b;)Li8/b; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = api.i8.StandardClassIds$j.t(arg1);
        return arg1;
    }

    /** k(Ljava/lang/String;)Li8/b; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o1 = ((api.i8.StandardClassIds$i) o1).b();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** l(Ljava/lang/String;)Li8/b; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o1 = ((api.i8.StandardClassIds$i) o1).f();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** m(Ljava/lang/String;)Li8/b; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o1 = ((api.i8.StandardClassIds$i) o1).c();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** n(Ljava/lang/String;)Li8/b; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o1 = ((api.i8.StandardClassIds$i) o1).d();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** o(Ljava/lang/String;)Li8/b; */
    public static Object o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o1 = ((api.i8.StandardClassIds$i) o1).e();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** p(Ljava/util/Map;)Ljava/util/Map; */
    public static Object p(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    i0 = 10;
                    i0 = api.f7.q.x(arg1, i0);
                    i0 = api.f7.L.d(i0);
                    i1 = 16;
                    i0 = api.z7.l.c(i0, i1);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init(i0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = api.e7.Tuples$t.a(o0, o2);
                    o2 = ((api.e7.Tuples$n) o0).c();
                    o0 = ((api.e7.Tuples$n) o0).d();
                    ((api.java.util.Map) o1).put(o2, o0);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** q(Li8/f;)Li8/b; */
    public static Object q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o2 = ((api.i8.StandardClassIds$i) o1).a();
        o2 = ((api.i8.ClassId) o2).h();
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        arg1 = ((api.i8.Name) arg1).f();
        ((api.java.lang.StringBuilder) o3).append(arg1);
        arg1 = ((api.i8.StandardClassIds$i) o1).a();
        arg1 = ((api.i8.ClassId) arg1).j();
        arg1 = ((api.i8.Name) arg1).f();
        ((api.java.lang.StringBuilder) o3).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o2, arg1);
        return o0;
    }

    /** r(Ljava/lang/String;)Li8/b; */
    public static Object r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o1 = ((api.i8.StandardClassIds$i) o1).g();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** s(Ljava/lang/String;)Li8/b; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o1 = ((api.i8.StandardClassIds$i) o1).h();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }

    /** t(Li8/b;)Li8/b; */
    public static Object t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = api.i8.ClassId.$allocate();
        o1 = api.i8.StandardClassIds$i.a;
        o1 = ((api.i8.StandardClassIds$i) o1).f();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        i3 = 85;
        ((api.java.lang.StringBuilder) o2).append$3(i3);
        arg1 = ((api.i8.ClassId) arg1).j();
        arg1 = ((api.i8.Name) arg1).f();
        ((api.java.lang.StringBuilder) o2).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        arg1 = api.i8.Name.j(arg1);
        ((api.i8.ClassId) o0).$init(o1, arg1);
        return o0;
    }
}
