package lowered.D7;

/** D7.t$a */
public final class t$a {
    /** [LA7/k; */
    public static Object[] j;
    /** LD7/H$a; */
    public Object d;
    /** LD7/H$a; */
    public Object e;
    /** Le7/g; */
    public Object f;
    /** Le7/g; */
    public Object g;
    /** LD7/H$a; */
    public Object h;
    /** LD7/t; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.D7.t$a.class;
        o2 = api.kotlin.jvm.internal.H.b(o1);
        o3 = "kotlinClass";
        o4 = "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;";
        ((api.kotlin.jvm.internal.B) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.H.h(o0);
        o2 = api.kotlin.jvm.internal.B.$allocate();
        o3 = api.kotlin.jvm.internal.H.b(o1);
        o4 = "scope";
        o5 = "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;";
        ((api.kotlin.jvm.internal.B) o2).$init(o3, o4, o5);
        o2 = api.kotlin.jvm.internal.H.h(o2);
        o3 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o4 = "members";
        o5 = "getMembers()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.B) o3).$init(o1, o4, o5);
        o1 = api.kotlin.jvm.internal.H.h(o3);
        i3 = 3;
        o3 = new api.A7.k[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o0;
        i0 = 1;
        ((Object[]) o3)[i0] = o2;
        i0 = 2;
        ((Object[]) o3)[i0] = o1;
        api.D7.t$a.j = o3;
        return;
    }

    /** <init>(LD7/t;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.D7.t$a) self).i = arg1;
        ((api.D7.n$b) self).$init(arg1);
        o0 = api.D7.t$a$a.$allocate();
        ((api.D7.t$a$a) o0).$init(arg1);
        o0 = api.D7.H.c(o0);
        ((api.D7.t$a) self).d = o0;
        o0 = api.D7.t$a$e.$allocate();
        ((api.D7.t$a$e) o0).$init(self);
        o0 = api.D7.H.c(o0);
        ((api.D7.t$a) self).e = o0;
        o0 = api.e7.k.PUBLICATION;
        o1 = api.D7.t$a$d.$allocate();
        ((api.D7.t$a$d) o1).$init(self, arg1);
        o1 = api.e7.h.a(o0, o1);
        ((api.D7.t$a) self).f = o1;
        o1 = api.D7.t$a$c.$allocate();
        ((api.D7.t$a$c) o1).$init(self);
        o0 = api.e7.h.a(o0, o1);
        ((api.D7.t$a) self).g = o0;
        o0 = api.D7.t$a$b.$allocate();
        ((api.D7.t$a$b) o0).$init(arg1, self);
        arg1 = api.D7.H.c(o0);
        ((api.D7.t$a) self).h = arg1;
        return;
    }

    /** b(LD7/t$a;)LO7/f; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.D7.t$a) arg1).c();
        return arg1;
    }

    /** c()LO7/f; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.t$a) self).d;
        o1 = api.D7.t$a.j;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.H$b) o0).b(self, o1);
        o0 = bridge.Runtime.cast(o0, api.O7.f.class);
        return o0;
    }

    /** d()Ljava/util/Collection; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.t$a) self).h;
        o1 = api.D7.t$a.j;
        i2 = 2;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.H$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** e()Le7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.t$a) self).g;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.e7.s.class);
        return o0;
    }

    /** f()Ljava/lang/Class; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.t$a) self).f;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
        return o0;
    }

    /** g()Lt8/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.t$a) self).e;
        o1 = api.D7.t$a.j;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.H$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.t8.h.class);
        return o0;
    }
}
