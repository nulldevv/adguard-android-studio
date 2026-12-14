package lowered.J7;

/** J7.c */
public final class c {
    /** LJ7/g0; */
    public Object e;
    /** LJ7/m; */
    public Object i;
    public int j;

    /** <init>(LJ7/g0;LJ7/m;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "originalDescriptor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "declarationDescriptor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J7.c) self).e = arg1;
        ((api.J7.c) self).i = arg2;
        ((api.J7.c) self).j = arg3;
        return;
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.J7.c) self).e;
        i0 = ((api.J7.g0) o0).D();
        return i0;
    }

    /** a()LJ7/g0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.J7.g0) o0).a();
        o1 = "getOriginal(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }

    /** a()LJ7/h; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).a();
        return o0;
    }

    /** a()LJ7/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).a();
        return o0;
    }

    /** b()LJ7/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).i;
        return o0;
    }

    /** b0()Lz8/n; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.J7.g0) o0).b0();
        return o0;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.J7.c) self).j;
        o1 = ((api.J7.c) self).e;
        i1 = ((api.J7.g0) o1).f();
        i0 = i0 + i1;
        return i0;
    }

    /** g0()Z */
    public static int g0(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.K7.a) o0).getAnnotations();
        return o0;
    }

    /** getName()Li8/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.J7.J) o0).getName();
        return o0;
    }

    /** getSource()LJ7/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.J7.p) o0).getSource();
        return o0;
    }

    /** getUpperBounds()Ljava/util/List; */
    public static Object getUpperBounds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.J7.g0) o0).getUpperBounds();
        return o0;
    }

    /** h()LA8/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.J7.g0) o0).h();
        return o0;
    }

    /** n()LA8/x0; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.J7.g0) o0).n();
        return o0;
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        arg1 = ((api.J7.m) o0).p0(arg1, arg2);
        return arg1;
    }

    /** r()LA8/O; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.c) self).e;
        o0 = ((api.J7.h) o0).r();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.J7.c) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "[inner-copy]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
