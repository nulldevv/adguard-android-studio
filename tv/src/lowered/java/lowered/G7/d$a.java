package lowered.G7;

/** G7.d$a */
public final class d$a {
    /** LJ7/g; */
    public Object g;
    /** LH7/i; */
    public Object h;
    /** LH7/i; */
    public Object i;
    /** LG7/d; */
    public Object j;

    /** <init>(LG7/d;LJ7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    ((api.G7.d$a) self).j = arg1;
                    o2 = ((api.G7.d) arg1).W0();
                    o0 = ((api.G7.d) arg1).X0();
                    o3 = ((api.l7.c) o0).I0();
                    o0 = "getFunctionList(...)";
                    api.kotlin.jvm.internal.p.e(o3, o0);
                    o0 = ((api.G7.d) arg1).X0();
                    o4 = ((api.l7.c) o0).W0();
                    o0 = "getPropertyList(...)";
                    api.kotlin.jvm.internal.p.e(o4, o0);
                    o0 = ((api.G7.d) arg1).X0();
                    o5 = ((api.l7.c) o0).e1();
                    o0 = "getTypeAliasList(...)";
                    api.kotlin.jvm.internal.p.e(o5, o0);
                    o0 = ((api.G7.d) arg1).X0();
                    o0 = ((api.l7.c) o0).T0();
                    o1 = "getNestedClassNameList(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    arg1 = ((api.G7.d) arg1).W0();
                    arg1 = ((api.E7.m) arg1).g();
                    o1 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.n6.q.x(o0, i6);
                    ((api.java.util.ArrayList) o1).$init(i6);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    i6 = ((api.java.lang.Number) o6).intValue();
                    o6 = api.E7.y.b(arg1, i6);
                    ((api.java.util.Collection) o1).add(o6);
                    block = 1; continue;
                case 3:
                    o6 = api.G7.d$a$a.$allocate();
                    ((api.G7.d$a$a) o6).$init(o1);
                    o1 = self;
                    ((api.G7.h) o1).$init(o2, o3, o4, o5, o6);
                    ((api.G7.d$a) self).g = arg2;
                    arg1 = ((api.G7.h) self).p();
                    arg1 = ((api.E7.m) arg1).h();
                    arg2 = api.G7.d$a$b.$allocate();
                    ((api.G7.d$a$b) arg2).$init(self);
                    arg1 = ((api.H7.n) arg1).a(arg2);
                    ((api.G7.d$a) self).h = arg1;
                    arg1 = ((api.G7.h) self).p();
                    arg1 = ((api.E7.m) arg1).h();
                    arg2 = api.G7.d$a$d.$allocate();
                    ((api.G7.d$a$d) arg2).$init(self);
                    arg1 = ((api.H7.n) arg1).a(arg2);
                    ((api.G7.d$a) self).i = arg1;
                    return;
            }
        }
    }

    /** y(LG7/d$a;)LG7/d; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.G7.d$a) arg1).B();
        return arg1;
    }

    /** z(LG7/d$a;)LJ7/g; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.G7.d$a) arg1).g;
        return arg1;
    }

    /** A(Lq7/f;Ljava/util/Collection;Ljava/util/List;)V */
    public static void A(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o3 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o3).$init(arg3);
        o0 = ((api.G7.h) self).p();
        o0 = ((api.E7.m) o0).c();
        o0 = ((api.E7.k) o0).n();
        o0 = ((api.J7.l) o0).a();
        o4 = ((api.G7.d$a) self).B();
        o5 = api.G7.d$a$c.$allocate();
        ((api.G7.d$a$c) o5).$init(arg3);
        o1 = arg1;
        o2 = arg2;
        ((api.u7.l) o0).v(o1, o2, o3, o4, o5);
        return;
    }

    /** B()LG7/d; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.d$a) self).j;
        return o0;
    }

    /** C(Lq7/f;LZ6/b;)V */
    public static void C(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.G7.h) self).p();
        o0 = ((api.E7.m) o0).c();
        o0 = ((api.E7.k) o0).p();
        o1 = ((api.G7.d$a) self).B();
        api.Y6.a.a(o0, arg2, o1, arg1);
        return;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.G7.d$a) self).C(arg1, arg2);
        arg1 = ((api.G7.h) self).$parent$a(arg1, arg2);
        return arg1;
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.G7.d$a) self).C(arg1, arg2);
        arg1 = ((api.G7.h) self).$parent$c(arg1, arg2);
        return arg1;
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    ((api.G7.d$a) self).C(arg1, arg2);
                    o0 = ((api.G7.d$a) self).B();
                    o0 = api.G7.d.N0(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.G7.d$c) o0).f(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    arg1 = ((api.G7.h) self).$parent$e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kindFilter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = ((api.G7.d$a) self).h;
        arg1 = ((api.B6.a) arg1).invoke();
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        return arg1;
    }

    /** i(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg2 = ((api.G7.d$a) self).B();
                    arg2 = api.G7.d.N0(arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.G7.d$c) arg2).d();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.n6.q.m();
                case 5:
                    ((api.java.util.Collection) arg1).addAll(arg2);
                    return;
            }
        }
    }

    /** k(Lq7/f;Ljava/util/List;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "functions";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.G7.d$a) self).i;
                    o1 = ((api.B6.a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.G.class);
                    o2 = ((api.I7.G) o2).o();
                    o3 = api.Z6.d.FOR_ALREADY_TRACKED;
                    o2 = ((api.B7.h) o2).a(arg1, o3);
                    ((api.java.util.ArrayList) o0).addAll(o2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.G7.h) self).p();
                    o1 = ((api.E7.m) o1).c();
                    o1 = ((api.E7.k) o1).c();
                    o2 = ((api.G7.d$a) self).j;
                    o1 = ((api.T6.a) o1).d(arg1, o2);
                    ((api.java.util.List) arg2).addAll(o1);
                    ((api.G7.d$a) self).A(arg1, o0, arg2);
                    return;
            }
        }
    }

    /** l(Lq7/f;Ljava/util/List;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "descriptors";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.G7.d$a) self).i;
                    o1 = ((api.B6.a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.G.class);
                    o2 = ((api.I7.G) o2).o();
                    o3 = api.Z6.d.FOR_ALREADY_TRACKED;
                    o2 = ((api.B7.h) o2).c(arg1, o3);
                    ((api.java.util.ArrayList) o0).addAll(o2);
                    block = 1; continue;
                case 3:
                    ((api.G7.d$a) self).A(arg1, o0, arg2);
                    return;
            }
        }
    }

    /** m(Lq7/f;)Lq7/b; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.G7.d$a) self).j;
        o0 = api.G7.d.M0(o0);
        arg1 = ((api.q7.b) o0).d(arg1);
        o0 = "createNestedClassId(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        return arg1;
    }

    /** s()Ljava/util/Set; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.d$a) self).B();
                    o0 = api.G7.d.O0(o0);
                    o0 = ((api.I7.g) o0).m();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.G.class);
                    o2 = ((api.I7.G) o2).o();
                    o2 = ((api.B7.h) o2).f();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    api.n6.q.C(o1, o2);
                    block = 1; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** t()Ljava/util/Set; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.d$a) self).B();
                    o0 = api.G7.d.O0(o0);
                    o0 = ((api.I7.g) o0).m();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.G.class);
                    o2 = ((api.I7.G) o2).o();
                    o2 = ((api.B7.h) o2).b();
                    api.n6.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.G7.d$a) self).j;
                    o2 = ((api.G7.h) self).p();
                    o2 = ((api.E7.m) o2).c();
                    o2 = ((api.E7.k) o2).c();
                    o0 = ((api.T6.a) o2).e(o0);
                    ((api.java.util.AbstractCollection) o1).addAll(o0);
                    return o1;
            }
        }
    }

    /** u()Ljava/util/Set; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.d$a) self).B();
                    o0 = api.G7.d.O0(o0);
                    o0 = ((api.I7.g) o0).m();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.G.class);
                    o2 = ((api.I7.G) o2).o();
                    o2 = ((api.B7.h) o2).d();
                    api.n6.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** x(LR6/a0;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "function";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.G7.h) self).p();
        o0 = ((api.E7.m) o0).c();
        o0 = ((api.E7.k) o0).t();
        o1 = ((api.G7.d$a) self).j;
        iA1 = ((api.T6.c) o0).c(o1, arg1);
        return iA1;
    }
}
