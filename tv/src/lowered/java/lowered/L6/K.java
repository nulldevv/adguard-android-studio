package lowered.L6;

/** L6.K */
public final class K {
    /** LL6/K; */
    public static Object a;
    /** Lq7/b; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.L6.K.$allocate();
        ((api.L6.K) o0).$init();
        api.L6.K.a = o0;
        o0 = api.q7.c.$allocate();
        o1 = "java.lang.Void";
        ((api.q7.c) o0).$init(o1);
        o0 = api.q7.b.m(o0);
        o1 = "topLevel(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        api.L6.K.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Class;)LO6/i; */
    public static Object a(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    arg1 = api.z7.e.get(arg1);
                    arg1 = ((api.z7.e) arg1).getPrimitiveType();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(LR6/y;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u7.e.p(arg1);
                    i1 = 1;
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = api.u7.e.q(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.R6.J) arg1).getName();
                    o2 = api.Q6.a.e;
                    o2 = ((api.Q6.a$a) o2).a();
                    i0 = api.kotlin.jvm.internal.p.a(o0, o2);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.R6.a) arg1).i();
                    iA1 = ((api.java.util.List) arg1).isEmpty();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 7:
                    return i1;
            }
        }
    }

    /** c(Ljava/lang/Class;)Lq7/b; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "klass";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    o0 = "getComponentType(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    arg1 = ((api.L6.K) self).a(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.q7.b.$allocate();
                    o1 = api.O6.k.y;
                    arg1 = ((api.O6.i) arg1).getArrayTypeName();
                    ((api.q7.b) o0).$init(o1, arg1);
                    return o0;
                case 3:
                    arg1 = api.O6.k$a.i;
                    arg1 = ((api.q7.d) arg1).l();
                    arg1 = api.q7.b.m(arg1);
                    o0 = "topLevel(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
                case 4:
                    o0 = api.java.lang.Void.TYPE;
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.L6.K.b;
                    return arg1;
                case 6:
                    o0 = ((api.L6.K) self).a(arg1);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    arg1 = api.q7.b.$allocate();
                    o1 = api.O6.k.y;
                    o0 = ((api.O6.i) o0).getTypeName();
                    ((api.q7.b) arg1).$init(o1, o0);
                    return arg1;
                case 8:
                    arg1 = api.X6.d.a(arg1);
                    i0 = ((api.q7.b) arg1).k();
                    if (i0 != 0) { block = 11; continue; }
                case 9:
                    o0 = api.Q6.c.a;
                    o1 = ((api.q7.b) arg1).b();
                    o2 = "asSingleFqName(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o0 = ((api.Q6.c) o0).m(o1);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    return arg1;
            }
        }
    }

    /** d(LR6/y;)LL6/h$e; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = api.L6.h$e.$allocate();
        o1 = api.p7.d$b.$allocate();
        o2 = ((api.L6.K) self).e(arg1);
        i3 = 1;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        arg1 = api.j7.y.c(arg1, i5, i5, i3, o4);
        ((api.p7.d$b) o1).$init(o2, arg1);
        ((api.L6.h$e) o0).$init(o1);
        return o0;
    }

    /** e(LR6/b;)Ljava/lang/String; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a7.H.b(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    i0 = (arg1 instanceof api.R6.W ? 1 : 0);
                    o1 = "asString(...)";
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.y7.c.t(arg1);
                    arg1 = ((api.R6.J) arg1).getName();
                    arg1 = ((api.q7.f) arg1).e();
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    o0 = api.a7.A.b(arg1);
                    block = 6; continue;
                case 3:
                    i0 = (arg1 instanceof api.R6.X ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.y7.c.t(arg1);
                    arg1 = ((api.R6.J) arg1).getName();
                    arg1 = ((api.q7.f) arg1).e();
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    o0 = api.a7.A.e(arg1);
                    block = 6; continue;
                case 5:
                    arg1 = ((api.R6.J) arg1).getName();
                    o0 = ((api.q7.f) arg1).e();
                    api.kotlin.jvm.internal.p.e(o0, o1);
                case 6:
                    return o0;
            }
        }
    }

    /** f(LR6/V;)LL6/i; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "possiblyOverriddenProperty";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = api.u7.f.L(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.V.class);
                    o1 = ((api.R6.V) arg1).a();
                    arg1 = "getOriginal(...)";
                    api.kotlin.jvm.internal.p.e(o1, arg1);
                    iA1 = (o1 instanceof api.G7.j ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = o1;
                    arg1 = bridge.Runtime.cast(arg1, api.G7.j.class);
                    o2 = ((api.G7.j) arg1).c1();
                    o3 = api.o7.a.d;
                    o4 = "propertySignature";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    o3 = api.n7.e.a(o2, o3);
                    o3 = bridge.Runtime.cast(o3, api.o7.a$d.class);
                    if (o3 == null) { block = 30; continue; }
                case 2:
                    o6 = api.L6.i$c.$allocate();
                    o4 = ((api.G7.j) arg1).X();
                    o5 = ((api.G7.j) arg1).Q();
                    o0 = o6;
                    ((api.L6.i$c) o0).$init(o1, o2, o3, o4, o5);
                    return o6;
                case 3:
                    iA1 = (o1 instanceof api.c7.f ? 1 : 0);
                    if (iA1 == 0) { block = 30; continue; }
                case 4:
                    arg1 = o1;
                    arg1 = bridge.Runtime.cast(arg1, api.c7.f.class);
                    arg1 = ((api.U6.k) arg1).getSource();
                    i2 = (arg1 instanceof api.g7.a ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.g7.a.class);
                    block = 7; continue;
                case 6:
                    arg1 = o0;
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.g7.a) arg1).b();
                    block = 10; continue;
                case 9:
                    arg1 = o0;
                case 10:
                    i2 = (arg1 instanceof api.X6.r ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.L6.i$a.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.X6.r.class);
                    arg1 = ((api.X6.r) arg1).T();
                    ((api.L6.i$a) o0).$init(arg1);
                    block = 28; continue;
                case 12:
                    i2 = (arg1 instanceof api.X6.u ? 1 : 0);
                    if (i2 == 0) { block = 29; continue; }
                case 13:
                    o2 = api.L6.i$b.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.X6.u.class);
                    arg1 = ((api.X6.u) arg1).T();
                    o1 = ((api.R6.V) o1).getSetter();
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    o1 = ((api.R6.p) o1).getSource();
                    block = 16; continue;
                case 15:
                    o1 = o0;
                case 16:
                    i3 = (o1 instanceof api.g7.a ? 1 : 0);
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    o1 = bridge.Runtime.cast(o1, api.g7.a.class);
                    block = 19; continue;
                case 18:
                    o1 = o0;
                case 19:
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    o1 = ((api.g7.a) o1).b();
                    block = 22; continue;
                case 21:
                    o1 = o0;
                case 22:
                    i3 = (o1 instanceof api.X6.u ? 1 : 0);
                    if (i3 == 0) { block = 24; continue; }
                case 23:
                    o1 = bridge.Runtime.cast(o1, api.X6.u.class);
                    block = 25; continue;
                case 24:
                    o1 = o0;
                case 25:
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    o0 = ((api.X6.u) o1).T();
                case 27:
                    ((api.L6.i$b) o2).$init(arg1, o0);
                    o0 = o2;
                case 28:
                    return o0;
                case 29:
                    o0 = api.L6.F.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Incorrect resolution sequence for Java field ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = " (source = ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    iA1 = 41;
                    ((api.java.lang.StringBuilder) o2).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.L6.F) o0).$init(arg1);
                    throw (Throwable) o0;
                case 30:
                    arg1 = ((api.R6.V) o1).getGetter();
                    api.kotlin.jvm.internal.p.c(arg1);
                    arg1 = ((api.L6.K) self).d(arg1);
                    o1 = ((api.R6.V) o1).getSetter();
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    o0 = ((api.L6.K) self).d(o1);
                case 32:
                    o1 = api.L6.i$d.$allocate();
                    ((api.L6.i$d) o1).$init(arg1, o0);
                    return o1;
            }
        }
    }

    /** g(LR6/y;)LL6/h; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "possiblySubstitutedFunction";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.u7.f.L(arg1);
                    o0 = bridge.Runtime.cast(o0, api.R6.y.class);
                    o0 = ((api.R6.y) o0).a();
                    o1 = "getOriginal(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    i1 = (o0 instanceof api.G7.b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 24; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.G7.b.class);
                    o3 = ((api.G7.g) o1).A();
                    i4 = (o3 instanceof api.l7.i ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = api.p7.i.a;
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.l7.i.class);
                    o6 = ((api.G7.g) o1).X();
                    o7 = ((api.G7.g) o1).Q();
                    o4 = ((api.p7.i) o4).e(o5, o6, o7);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.L6.h$e.$allocate();
                    ((api.L6.h$e) arg1).$init(o4);
                    return arg1;
                case 4:
                    i4 = (o3 instanceof api.l7.d ? 1 : 0);
                    if (i4 == 0) { block = 23; continue; }
                case 5:
                    o4 = api.p7.i.a;
                    o3 = bridge.Runtime.cast(o3, api.l7.d.class);
                    o5 = ((api.G7.g) o1).X();
                    o1 = ((api.G7.g) o1).Q();
                    o1 = ((api.p7.i) o4).b(o3, o5, o1);
                    if (o1 == null) { block = 23; continue; }
                case 6:
                    o0 = ((api.R6.y) arg1).b();
                    o3 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.p.e(o0, o3);
                    i0 = api.u7.h.b(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.L6.h$e.$allocate();
                    ((api.L6.h$e) arg1).$init(o1);
                    block = 22; continue;
                case 8:
                    o0 = ((api.R6.y) arg1).b();
                    api.kotlin.jvm.internal.p.e(o0, o3);
                    i0 = api.u7.h.d(o0);
                    if (i0 == 0) { block = 21; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.l.class);
                    i0 = ((api.R6.l) arg1).x();
                    o3 = ")V";
                    o4 = "constructor-impl";
                    o5 = "Invalid signature: ";
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 10:
                    arg1 = ((api.p7.d$b) o1).c();
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, o4);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = ((api.p7.d$b) o1).b();
                    iA1 = api.V7.o.w(arg1, o3, i7, i6, o2);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 14:
                    o0 = ((api.p7.d$b) o1).c();
                    i0 = api.kotlin.jvm.internal.p.a(o0, o4);
                    if (i0 == 0) { block = 20; continue; }
                case 15:
                    arg1 = ((api.R6.l) arg1).y();
                    o0 = "getConstructedClass(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    arg1 = api.M6.k.t(arg1);
                    o0 = ((api.p7.d$b) o1).b();
                    i0 = api.V7.o.w(o0, o3, i7, i6, o2);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = ((api.p7.d$b) o1).b();
                    o4 = "V";
                    o3 = api.V7.o.u0(o3, o4);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    i0 = 1;
                    o1 = api.p7.d$b.e(o1, o2, arg1, i0, o2);
                    block = 18; continue;
                case 17:
                    o0 = ((api.p7.d$b) o1).b();
                    iA1 = api.V7.o.w(o0, arg1, i7, i6, o2);
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = api.L6.h$e.$allocate();
                    ((api.L6.h$e) arg1).$init(o1);
                    block = 22; continue;
                case 19:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 20:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 21:
                    arg1 = api.L6.h$d.$allocate();
                    ((api.L6.h$d) arg1).$init(o1);
                case 22:
                    return arg1;
                case 23:
                    arg1 = ((api.L6.K) self).d(o0);
                    return arg1;
                case 24:
                    iA1 = (o0 instanceof api.c7.e ? 1 : 0);
                    if (iA1 == 0) { block = 37; continue; }
                case 25:
                    arg1 = o0;
                    arg1 = bridge.Runtime.cast(arg1, api.c7.e.class);
                    arg1 = ((api.U6.k) arg1).getSource();
                    i1 = (arg1 instanceof api.g7.a ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    arg1 = bridge.Runtime.cast(arg1, api.g7.a.class);
                    block = 28; continue;
                case 27:
                    arg1 = o2;
                case 28:
                    if (arg1 == null) { block = 30; continue; }
                case 29:
                    arg1 = ((api.g7.a) arg1).b();
                    block = 31; continue;
                case 30:
                    arg1 = o2;
                case 31:
                    i1 = (arg1 instanceof api.X6.u ? 1 : 0);
                    if (i1 == 0) { block = 33; continue; }
                case 32:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.X6.u.class);
                case 33:
                    if (o2 == null) { block = 36; continue; }
                case 34:
                    arg1 = ((api.X6.u) o2).T();
                    if (arg1 == null) { block = 36; continue; }
                case 35:
                    o0 = api.L6.h$c.$allocate();
                    ((api.L6.h$c) o0).$init(arg1);
                    return o0;
                case 36:
                    arg1 = api.L6.F.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Incorrect resolution sequence for Java method ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.F) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 37:
                    iA1 = (o0 instanceof api.c7.b ? 1 : 0);
                    i1 = 41;
                    o3 = " (";
                    if (iA1 == 0) { block = 50; continue; }
                case 38:
                    arg1 = o0;
                    arg1 = bridge.Runtime.cast(arg1, api.c7.b.class);
                    arg1 = ((api.U6.k) arg1).getSource();
                    i4 = (arg1 instanceof api.g7.a ? 1 : 0);
                    if (i4 == 0) { block = 40; continue; }
                case 39:
                    arg1 = bridge.Runtime.cast(arg1, api.g7.a.class);
                    block = 41; continue;
                case 40:
                    arg1 = o2;
                case 41:
                    if (arg1 == null) { block = 43; continue; }
                case 42:
                    o2 = ((api.g7.a) arg1).b();
                case 43:
                    iA1 = (o2 instanceof api.X6.o ? 1 : 0);
                    if (iA1 == 0) { block = 45; continue; }
                case 44:
                    arg1 = api.L6.h$b.$allocate();
                    o2 = bridge.Runtime.cast(o2, api.X6.o.class);
                    o0 = ((api.X6.o) o2).T();
                    ((api.L6.h$b) arg1).$init(o0);
                    block = 48; continue;
                case 45:
                    iA1 = (o2 instanceof api.X6.l ? 1 : 0);
                    if (iA1 == 0) { block = 49; continue; }
                case 46:
                    arg1 = o2;
                    arg1 = bridge.Runtime.cast(arg1, api.X6.l.class);
                    i4 = ((api.X6.l) arg1).t();
                    if (i4 == 0) { block = 49; continue; }
                case 47:
                    o0 = api.L6.h$a.$allocate();
                    arg1 = ((api.X6.l) arg1).S();
                    ((api.L6.h$a) o0).$init(arg1);
                    arg1 = o0;
                case 48:
                    return arg1;
                case 49:
                    arg1 = api.L6.F.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Incorrect resolution sequence for Java constructor ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.L6.F) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 50:
                    iA1 = ((api.L6.K) self).b(o0);
                    if (iA1 == 0) { block = 52; continue; }
                case 51:
                    arg1 = ((api.L6.K) self).d(o0);
                    return arg1;
                case 52:
                    arg1 = api.L6.F.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = "Unknown origin of ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.L6.F) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
