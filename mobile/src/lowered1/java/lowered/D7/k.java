package lowered.D7;

/** D7.k */
public final class k {
    /** Ljava/lang/Class; */
    public Object k;
    /** Le7/g; */
    public Object l;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.D7.n) self).$init();
        ((api.D7.k) self).k = arg1;
        arg1 = api.e7.k.PUBLICATION;
        o0 = api.D7.k$d.$allocate();
        ((api.D7.k$d) o0).$init(self);
        arg1 = api.e7.h.a(arg1, o0);
        ((api.D7.k) self).l = arg1;
        return;
    }

    /** P(LD7/k;Li8/b;LO7/k;)LJ7/e; */
    public static Object P(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.D7.k) arg1).S(arg2, arg3);
        return arg1;
    }

    /** Q(LD7/k;)Li8/b; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.D7.k) arg1).T();
        return arg1;
    }

    /** D()Ljava/util/Collection; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.k) self).V();
                    o1 = ((api.J7.e) o0).j();
                    o2 = api.J7.f.INTERFACE;
                    if (o1 == o2) { block = 4; continue; }
                case 1:
                    o1 = ((api.J7.e) o0).j();
                    o2 = api.J7.f.OBJECT;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.J7.e) o0).g();
                    o1 = "getConstructors(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    return o0;
                case 4:
                    o0 = api.f7.q.m();
                    return o0;
            }
        }
    }

    /** E(Li8/f;)Ljava/util/Collection; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.D7.k) self).W();
        o1 = api.R7.d.FROM_REFLECTION;
        o0 = ((api.t8.h) o0).c(arg1, o1);
        o2 = ((api.D7.k) self).X();
        arg1 = ((api.t8.h) o2).c(arg1, o1);
        arg1 = api.f7.q.H0(o0, arg1);
        return arg1;
    }

    /** F(I)LJ7/V; */
    public static Object F(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.k) self).k();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    o1 = "DefaultImpls";
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.D7.k) self).k();
                    o0 = ((api.java.lang.Class) o0).getDeclaringClass();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.lang.Class) o0).isInterface();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.s7.a.e(o0);
                    o1 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.D7.k.class);
                    oA1 = ((api.D7.k) o0).F(arg1);
                    return oA1;
                case 4:
                    o0 = ((api.D7.k) self).V();
                    i1 = (o0 instanceof api.y8.d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.y8.d.class);
                    block = 7; continue;
                case 6:
                    o0 = o2;
                case 7:
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o1 = ((api.y8.d) o0).X0();
                    o3 = api.g8.a.j;
                    o4 = "classLocalVariable";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    oA1 = api.f8.e.b(o1, o3, arg1);
                    o4 = oA1;
                    o4 = bridge.Runtime.cast(o4, api.d8.n.class);
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    o3 = ((api.D7.k) self).k();
                    oA1 = ((api.y8.d) o0).W0();
                    o5 = ((api.w8.m) oA1).g();
                    oA1 = ((api.y8.d) o0).W0();
                    o6 = ((api.w8.m) oA1).j();
                    o7 = ((api.y8.d) o0).Z0();
                    o8 = api.D7.k$e.e;
                    oA1 = api.D7.N.h(o3, o4, o5, o6, o7, o8);
                    o2 = oA1;
                    o2 = bridge.Runtime.cast(o2, api.J7.V.class);
                case 10:
                    return o2;
            }
        }
    }

    /** I(Li8/f;)Ljava/util/Collection; */
    public static Object I(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.D7.k) self).W();
        o1 = api.R7.d.FROM_REFLECTION;
        o0 = ((api.t8.h) o0).a(arg1, o1);
        o2 = ((api.D7.k) self).X();
        arg1 = ((api.t8.h) o2).a(arg1, o1);
        arg1 = api.f7.q.H0(o0, arg1);
        return arg1;
    }

    /** R(Li8/b;LO7/k;)LJ7/e; */
    public static Object R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i7 = 0;
        o9 = api.M7.h.$allocate();
        o1 = api.M7.m.$allocate();
        o0 = ((api.O7.k) arg2).b();
        o2 = ((api.i8.b) arg1).h();
        o3 = "getPackageFqName(...)";
        api.kotlin.jvm.internal.p.f(o2, o3);
        ((api.M7.m) o1).$init(o0, o2);
        o2 = ((api.i8.b) arg1).j();
        o3 = api.J7.E.FINAL;
        o4 = api.J7.f.CLASS;
        arg1 = ((api.O7.k) arg2).b();
        arg1 = ((api.J7.H) arg1).o();
        arg1 = ((api.G7.h) arg1).h();
        arg1 = ((api.J7.e) arg1).r();
        o5 = api.f7.q.e(arg1);
        o6 = api.J7.b0.a;
        arg1 = ((api.O7.k) arg2).a();
        o8 = ((api.w8.k) arg1).u();
        i7 = 0;
        o7 = null;
        o0 = o9;
        ((api.M7.h) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8);
        arg1 = ((api.O7.k) arg2).a();
        arg1 = ((api.w8.k) arg1).u();
        arg2 = api.D7.k$c.$allocate();
        ((api.D7.k$c) arg2).$init(o9, arg1);
        arg1 = api.f7.V.d();
        i0 = 0;
        o0 = null;
        ((api.M7.h) o9).H0(arg2, arg1, o0);
        return o9;
    }

    /** S(Li8/b;LO7/k;)LJ7/e; */
    public static Object S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.k) self).k();
                    i0 = ((api.java.lang.Class) o0).isSynthetic();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.D7.k) self).R(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = api.O7.f.c;
                    o1 = ((api.D7.k) self).k();
                    o0 = ((api.O7.f$a) o0).a(o1);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.O7.f) o0).b();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.c8.a) o0).c();
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    i1 = -1;
                    block = 9; continue;
                case 8:
                    o1 = api.D7.k$b.a;
                    i2 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i2];
                case 9:
                    i2 = 41;
                    o3 = " (kind = ";
                    switch (i1) {
                        case -1: block = 13; continue;
                        case 0: block = 10; continue;
                        case 1: block = 12; continue;
                        case 2: block = 12; continue;
                        case 3: block = 12; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 13; continue;
                    }
                case 10:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.D7.F.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Unknown class: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    o1 = ((api.D7.k) self).k();
                    ((api.java.lang.StringBuilder) arg2).append$2(o1);
                    ((api.java.lang.StringBuilder) arg2).append(o3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    ((api.java.lang.StringBuilder) arg2).append$3(i2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.D7.F) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = ((api.D7.k) self).R(arg1, arg2);
                    return arg1;
                case 13:
                    arg1 = api.D7.F.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Unresolved class: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    o1 = ((api.D7.k) self).k();
                    ((api.java.lang.StringBuilder) arg2).append$2(o1);
                    ((api.java.lang.StringBuilder) arg2).append(o3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    ((api.java.lang.StringBuilder) arg2).append$3(i2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.D7.F) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** T()Li8/b; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.D7.K.a;
        o1 = ((api.D7.k) self).k();
        o0 = ((api.D7.K) o0).c(o1);
        return o0;
    }

    /** U()Le7/g; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        return o0;
    }

    /** V()LJ7/e; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.k$a.class);
        o0 = ((api.D7.k$a) o0).n();
        return o0;
    }

    /** W()Lt8/h; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).V();
        o0 = ((api.J7.e) o0).r();
        o0 = ((api.A8.G) o0).p();
        return o0;
    }

    /** X()Lt8/h; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.k) self).V();
        o0 = ((api.J7.e) o0).O();
        o1 = "getStaticScope(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }

    /** a()Ljava/util/Collection; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.k$a.class);
        o0 = ((api.D7.k$a) o0).g();
        return o0;
    }

    /** b()LJ7/h; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).V();
        return o0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.k) self).V();
                    o0 = ((api.J7.e) o0).k();
                    o1 = api.J7.E.SEALED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.k$a.class);
        o0 = ((api.D7.k$a) o0).s();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D7.k ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.s7.a.c(self);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.reflect.KClass.class);
                    arg1 = api.s7.a.c(arg1);
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.k$a.class);
        o0 = ((api.D7.k$a) o0).j();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.s7.a.c(self);
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** i()Ljava/util/Collection; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.k$a.class);
        o0 = ((api.D7.k$a) o0).q();
        return o0;
    }

    /** k()Ljava/lang/Class; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).k;
        return o0;
    }

    /** m()Ljava/util/List; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.k$a.class);
        o0 = ((api.D7.k$a) o0).t();
        return o0;
    }

    /** o()Ljava/lang/String; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.k$a.class);
        o0 = ((api.D7.k$a) o0).u();
        return o0;
    }

    /** p()Ljava/lang/Object; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.k) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D7.k$a.class);
        o0 = ((api.D7.k$a) o0).r();
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.k) self).V();
        i0 = ((api.J7.e) o0).w();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.D7.k) self).T();
                    o2 = ((api.i8.b) o1).h();
                    o3 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    i3 = ((api.i8.c) o2).d();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o2 = "";
                    block = 3; continue;
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o2 = ((api.i8.c) o2).b();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    i2 = 46;
                    ((api.java.lang.StringBuilder) o3).append$3(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 3:
                    o1 = ((api.i8.b) o1).i();
                    o3 = ((api.i8.c) o1).b();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.p.f(o3, o1);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i4 = 46;
                    i5 = 36;
                    i6 = 0;
                    o6 = null;
                    o1 = api.N8.o.D(o3, i4, i5, i6, i7, o8);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
