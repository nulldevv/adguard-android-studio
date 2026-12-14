package lowered.L6;

/** L6.k */
public final class k {
    /** Ljava/lang/Class; */
    public Object k;
    /** Lm6/g; */
    public Object l;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.L6.n) self).$init();
        ((api.L6.k) self).k = arg1;
        arg1 = api.m6.k.PUBLICATION;
        o0 = api.L6.k$d.$allocate();
        ((api.L6.k$d) o0).$init(self);
        arg1 = api.m6.h.b(arg1, o0);
        ((api.L6.k) self).l = arg1;
        return;
    }

    /** P(LL6/k;Lq7/b;LW6/k;)LR6/e; */
    public static Object P(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L6.k) arg1).S(arg2, arg3);
        return arg1;
    }

    /** Q(LL6/k;)Lq7/b; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.L6.k) arg1).T();
        return arg1;
    }

    /** D()Ljava/util/Collection; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.k) self).V();
                    o1 = ((api.R6.e) o0).j();
                    o2 = api.R6.f.INTERFACE;
                    if (o1 == o2) { block = 4; continue; }
                case 1:
                    o1 = ((api.R6.e) o0).j();
                    o2 = api.R6.f.OBJECT;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.R6.e) o0).g();
                    o1 = "getConstructors(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    return o0;
                case 4:
                    o0 = api.n6.q.m();
                    return o0;
            }
        }
    }

    /** E(Lq7/f;)Ljava/util/Collection; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.L6.k) self).W();
        o1 = api.Z6.d.FROM_REFLECTION;
        o0 = ((api.B7.h) o0).a(arg1, o1);
        o2 = ((api.L6.k) self).X();
        arg1 = ((api.B7.h) o2).a(arg1, o1);
        arg1 = api.n6.q.H0(o0, arg1);
        return arg1;
    }

    /** F(I)LR6/V; */
    public static Object F(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.k) self).i();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    o1 = "DefaultImpls";
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.L6.k) self).i();
                    o0 = ((api.java.lang.Class) o0).getDeclaringClass();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.lang.Class) o0).isInterface();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.A6.a.e(o0);
                    o1 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.L6.k.class);
                    oA1 = ((api.L6.k) o0).F(arg1);
                    return oA1;
                case 4:
                    o0 = ((api.L6.k) self).V();
                    i1 = (o0 instanceof api.G7.d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.G7.d.class);
                    block = 7; continue;
                case 6:
                    o0 = o2;
                case 7:
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o1 = ((api.G7.d) o0).X0();
                    o3 = api.o7.a.j;
                    o4 = "classLocalVariable";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    oA1 = api.n7.e.b(o1, o3, arg1);
                    o4 = oA1;
                    o4 = bridge.Runtime.cast(o4, api.l7.n.class);
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    o3 = ((api.L6.k) self).i();
                    oA1 = ((api.G7.d) o0).W0();
                    o5 = ((api.E7.m) oA1).g();
                    oA1 = ((api.G7.d) o0).W0();
                    o6 = ((api.E7.m) oA1).j();
                    o7 = ((api.G7.d) o0).Z0();
                    o8 = api.L6.k$e.e;
                    oA1 = api.L6.N.h(o3, o4, o5, o6, o7, o8);
                    o2 = oA1;
                    o2 = bridge.Runtime.cast(o2, api.R6.V.class);
                case 10:
                    return o2;
            }
        }
    }

    /** I(Lq7/f;)Ljava/util/Collection; */
    public static Object I(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.L6.k) self).W();
        o1 = api.Z6.d.FROM_REFLECTION;
        o0 = ((api.B7.h) o0).c(arg1, o1);
        o2 = ((api.L6.k) self).X();
        arg1 = ((api.B7.h) o2).c(arg1, o1);
        arg1 = api.n6.q.H0(o0, arg1);
        return arg1;
    }

    /** R(Lq7/b;LW6/k;)LR6/e; */
    public static Object R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i7 = 0;
        o9 = api.U6.h.$allocate();
        o1 = api.U6.m.$allocate();
        o0 = ((api.W6.k) arg2).b();
        o2 = ((api.q7.b) arg1).h();
        o3 = "getPackageFqName(...)";
        api.kotlin.jvm.internal.p.e(o2, o3);
        ((api.U6.m) o1).$init(o0, o2);
        o2 = ((api.q7.b) arg1).j();
        o3 = api.R6.E.FINAL;
        o4 = api.R6.f.CLASS;
        arg1 = ((api.W6.k) arg2).b();
        arg1 = ((api.R6.H) arg1).n();
        arg1 = ((api.O6.h) arg1).h();
        arg1 = ((api.R6.e) arg1).r();
        o5 = api.n6.q.e(arg1);
        o6 = api.R6.b0.a;
        arg1 = ((api.W6.k) arg2).a();
        o8 = ((api.E7.k) arg1).u();
        i7 = 0;
        o7 = null;
        o0 = o9;
        ((api.U6.h) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8);
        arg1 = ((api.W6.k) arg2).a();
        arg1 = ((api.E7.k) arg1).u();
        arg2 = api.L6.k$c.$allocate();
        ((api.L6.k$c) arg2).$init(o9, arg1);
        arg1 = api.n6.V.d();
        i0 = 0;
        o0 = null;
        ((api.U6.h) o9).H0(arg2, arg1, o0);
        return o9;
    }

    /** S(Lq7/b;LW6/k;)LR6/e; */
    public static Object S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.k) self).i();
                    i0 = ((api.java.lang.Class) o0).isSynthetic();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.L6.k) self).R(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = api.W6.f.c;
                    o1 = ((api.L6.k) self).i();
                    o0 = ((api.W6.f$a) o0).a(o1);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.W6.f) o0).b();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.k7.a) o0).c();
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
                    o1 = api.L6.k$b.a;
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
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.L6.F.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Unknown class: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    o1 = ((api.L6.k) self).i();
                    ((api.java.lang.StringBuilder) arg2).append$2(o1);
                    ((api.java.lang.StringBuilder) arg2).append(o3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(i2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.L6.F) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = ((api.L6.k) self).R(arg1, arg2);
                    return arg1;
                case 13:
                    arg1 = api.L6.F.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Unresolved class: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    o1 = ((api.L6.k) self).i();
                    ((api.java.lang.StringBuilder) arg2).append$2(o1);
                    ((api.java.lang.StringBuilder) arg2).append(o3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(i2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.L6.F) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** T()Lq7/b; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.L6.K.a;
        o1 = ((api.L6.k) self).i();
        o0 = ((api.L6.K) o0).c(o1);
        return o0;
    }

    /** U()Lm6/g; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).l;
        return o0;
    }

    /** V()LR6/e; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.k$a.class);
        o0 = ((api.L6.k$a) o0).n();
        return o0;
    }

    /** W()LB7/h; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).V();
        o0 = ((api.R6.e) o0).r();
        o0 = ((api.I7.G) o0).o();
        return o0;
    }

    /** X()LB7/h; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.k) self).V();
        o0 = ((api.R6.e) o0).P();
        o1 = "getStaticScope(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }

    /** a()Ljava/util/Collection; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.k$a.class);
        o0 = ((api.L6.k$a) o0).g();
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.k$a.class);
        o0 = ((api.L6.k$a) o0).s();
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
                    o0 = ((api.L6.k) self).V();
                    o0 = ((api.R6.e) o0).k();
                    o1 = api.R6.E.SEALED;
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

    /** d()Ljava/util/Collection; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.k$a.class);
        o0 = ((api.L6.k$a) o0).q();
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
                    i0 = (arg1 instanceof api.L6.k ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.A6.a.c(self);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.reflect.KClass.class);
                    arg1 = api.A6.a.c(arg1);
                    iA1 = api.kotlin.jvm.internal.p.a(o0, arg1);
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
        o0 = ((api.L6.k) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.k$a.class);
        o0 = ((api.L6.k$a) o0).j();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.A6.a.c(self);
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** i()Ljava/lang/Class; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).k;
        return o0;
    }

    /** l()Ljava/util/List; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.k$a.class);
        o0 = ((api.L6.k$a) o0).t();
        return o0;
    }

    /** n()LR6/h; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).V();
        return o0;
    }

    /** o()Ljava/lang/String; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.k$a.class);
        o0 = ((api.L6.k$a) o0).u();
        return o0;
    }

    /** p()Ljava/lang/Object; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k) self).l;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L6.k$a.class);
        o0 = ((api.L6.k$a) o0).r();
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.k) self).V();
        i0 = ((api.R6.e) o0).v();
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
                    o1 = ((api.L6.k) self).T();
                    o2 = ((api.q7.b) o1).h();
                    o3 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.p.e(o2, o3);
                    i3 = ((api.q7.c) o2).d();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o2 = "";
                    block = 3; continue;
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o2 = ((api.q7.c) o2).b();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    i2 = 46;
                    ((api.java.lang.StringBuilder) o3).append$2(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 3:
                    o1 = ((api.q7.b) o1).i();
                    o3 = ((api.q7.c) o1).b();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.p.e(o3, o1);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i4 = 46;
                    i5 = 36;
                    i6 = 0;
                    o6 = null;
                    o1 = api.V7.o.D(o3, i4, i5, i6, i7, o8);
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
