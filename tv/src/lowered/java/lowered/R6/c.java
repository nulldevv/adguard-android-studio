package lowered.R6;

/** R6.c */
public final class c {
    /** LR6/g0; */
    public Object e;
    /** LR6/m; */
    public Object i;
    public int j;

    /** <init>(LR6/g0;LR6/m;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "originalDescriptor";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "declarationDescriptor";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.R6.c) self).e = arg1;
        ((api.R6.c) self).i = arg2;
        ((api.R6.c) self).j = arg3;
        return;
    }

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.R6.c) self).e;
        i0 = ((api.R6.g0) o0).B();
        return i0;
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        arg1 = ((api.R6.m) o0).N(arg1, arg2);
        return arg1;
    }

    /** a()LR6/g0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.R6.g0) o0).a();
        o1 = "getOriginal(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }

    /** a()LR6/h; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).a();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).a();
        return o0;
    }

    /** b()LR6/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).i;
        return o0;
    }

    /** e0()LH7/n; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.R6.g0) o0).e0();
        return o0;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.R6.c) self).j;
        o1 = ((api.R6.c) self).e;
        i1 = ((api.R6.g0) o1).f();
        i0 = i0 + i1;
        return i0;
    }

    /** getAnnotations()LS6/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.S6.a) o0).getAnnotations();
        return o0;
    }

    /** getName()Lq7/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.R6.J) o0).getName();
        return o0;
    }

    /** getSource()LR6/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.R6.p) o0).getSource();
        return o0;
    }

    /** getUpperBounds()Ljava/util/List; */
    public static Object getUpperBounds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.R6.g0) o0).getUpperBounds();
        return o0;
    }

    /** h()LI7/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.R6.g0) o0).h();
        return o0;
    }

    /** j0()Z */
    public static int j0(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** m()LI7/x0; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.R6.g0) o0).m();
        return o0;
    }

    /** r()LI7/O; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.c) self).e;
        o0 = ((api.R6.h) o0).r();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.R6.c) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "[inner-copy]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
