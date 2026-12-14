package lowered.C8;

/** C8.a */
public final class a {

    /** <init>(Li8/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i3 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.C8.k.a;
        o2 = ((api.C8.k) o0).i();
        o4 = api.J7.E.OPEN;
        o5 = api.J7.f.CLASS;
        o6 = api.f7.q.m();
        o10 = api.J7.b0.a;
        i8 = 0;
        o8 = null;
        o9 = api.z8.f.e;
        o1 = self;
        o3 = arg1;
        o7 = o10;
        ((api.M7.h) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
        arg1 = api.K7.g.a;
        arg1 = ((api.K7.g$a) arg1).b();
        i1 = 1;
        arg1 = api.M7.f.k1(self, arg1, i1, o10);
        o1 = api.f7.q.m();
        o2 = api.J7.t.d;
        ((api.M7.f) arg1).n1(o1, o2);
        o1 = "apply(...)";
        api.kotlin.jvm.internal.p.f(arg1, o1);
        o1 = api.C8.g.SCOPE_FOR_ERROR_CLASS;
        o2 = ((api.M7.j) arg1).getName();
        o2 = ((api.i8.f) o2).$toString();
        o3 = "toString(...)";
        api.kotlin.jvm.internal.p.f(o2, o3);
        o3 = "";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3};
        o1 = api.C8.k.b(o1, o2);
        o2 = api.C8.h.$allocate();
        o6 = api.C8.j.ERROR_CLASS;
        i3 = 0;
        o3 = null;
        o4 = new api.java.lang.String[i3];
        o4 = ((api.C8.k) o0).e(o6, o4);
        o9 = new api.java.lang.String[i3];
        i10 = 24;
        i11 = 0;
        o11 = null;
        i7 = 0;
        o7 = null;
        o3 = o2;
        o5 = o1;
        ((api.C8.h) o3).$init(o4, o5, o6, o7, i8, o9, i10, o11);
        ((api.M7.p) arg1).d1(o2);
        o0 = api.f7.V.c(arg1);
        ((api.M7.h) self).H0(o1, o0, arg1);
        return;
    }

    /** G(LA8/o0;LB8/g;)Lt8/h; */
    public static Object G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "typeSubstitution";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = api.C8.g.SCOPE_FOR_ERROR_CLASS;
        o0 = ((api.M7.a) self).getName();
        o0 = ((api.i8.f) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        arg1 = ((api.java.lang.Object) arg1).$toString();
        arg1 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) arg1};
        arg1 = api.C8.k.b(arg2, arg1);
        return arg1;
    }

    /** G0(LA8/q0;)LJ7/e; */
    public static Object G0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "substitutor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        return self;
    }

    /** c(LA8/q0;)LJ7/n; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.C8.a) self).G0(arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M7.a) self).getName();
        o0 = ((api.i8.f) o0).d();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }
}
