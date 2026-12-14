package lowered.L6;

/** L6.n */
public abstract class n {
    /** LL6/n$a; */
    public static Object e;
    /** Ljava/lang/Class; */
    public static Object i;
    /** LV7/k; */
    public static Object j;

    /** D()Ljava/util/Collection; */
    public abstract Object D();

    /** E(Lq7/f;)Ljava/util/Collection; */
    public abstract Object E(Object arg1);

    /** F(I)LR6/V; */
    public abstract Object F(int arg1);

    /** I(Lq7/f;)Ljava/util/Collection; */
    public abstract Object I(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L6.n$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L6.n$a) o0).$init(o1);
        api.L6.n.e = o0;
        o0 = api.kotlin.jvm.internal.h.class;
        api.L6.n.i = o0;
        o0 = api.V7.k.$allocate();
        o1 = "<v#(\\d+)>";
        ((api.V7.k) o0).$init(o1);
        api.L6.n.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** C(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int C(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA0 = ((api.java.lang.Number) arg1).intValue();
        return iA0;
    }

    /** t()LV7/k; */
    public static Object t() throws Throwable {
        Object o0 = null;
        o0 = api.L6.n.j;
        return o0;
    }

    /** u(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int u(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.L6.n.C(arg1, arg2, arg3);
        return iA0;
    }

    /** A(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method; */
    public static Object A(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "desc";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "<init>";
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.L6.n) self).J(arg2);
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Class[i2];
                    o0 = ((api.java.util.Collection) o0).toArray(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class[].class);
                    arg2 = ((api.L6.n) self).K(arg2);
                    o3 = ((api.L6.n) self).H();
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o4 = arg1;
                    o5 = o0;
                    o6 = arg2;
                    o2 = ((api.L6.n) o2).L(o3, o4, o5, o6, i7);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o2 = ((api.L6.n) self).H();
                    i2 = ((api.java.lang.Class) o2).isInterface();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o3 = api.java.lang.Object.class;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o4 = arg1;
                    o5 = o0;
                    o6 = arg2;
                    arg1 = ((api.L6.n) o2).L(o3, o4, o5, o6, i7);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** B(Ljava/lang/String;Ljava/lang/String;)LR6/V; */
    public static Object B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = "name";
                    api.kotlin.jvm.internal.p.f(o1, o3);
                    o3 = "signature";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o3 = api.L6.n.j;
                    o3 = ((api.V7.k) o3).d(o2);
                    i4 = 1;
                    if (o3 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.V7.i) o3).a();
                    o1 = ((api.V7.i$b) o1).a();
                    o1 = ((api.V7.i) o1).b();
                    o1 = ((api.java.util.List) o1).get(i4);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = api.java.lang.Integer.parseInt(o1);
                    o2 = ((api.L6.n) o0).F(i2);
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o2 = api.L6.F.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Local property #";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = " not found in ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.kotlin.jvm.internal.e) self).i();
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.L6.F) o2).$init(o1);
                    throw (Throwable) o2;
                case 4:
                    o3 = api.q7.f.j(arg1);
                    o5 = "identifier(...)";
                    api.kotlin.jvm.internal.p.e(o3, o5);
                    o3 = ((api.L6.n) o0).I(o3);
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i7 = ((api.java.util.Iterator) o3).hasNext();
                    if (i7 == 0) { block = 8; continue; }
                case 6:
                    o7 = ((api.java.util.Iterator) o3).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.R6.V.class);
                    o9 = api.L6.K.a;
                    o8 = ((api.L6.K) o9).f(o8);
                    o8 = ((api.L6.i) o8).a();
                    i8 = api.kotlin.jvm.internal.p.a(o8, o2);
                    if (i8 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o6).add(o7);
                    block = 5; continue;
                case 8:
                    i3 = ((api.java.util.List) o6).isEmpty();
                    o7 = ") not resolved in ";
                    o8 = "\' (JVM signature: ";
                    o9 = "Property \'";
                    if (i3 != 0) { block = 22; continue; }
                case 9:
                    i3 = ((api.java.util.List) o6).size();
                    if (i3 == i4) { block = 21; continue; }
                case 10:
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 11:
                    i10 = ((api.java.util.Iterator) o6).hasNext();
                    if (i10 == 0) { block = 15; continue; }
                case 12:
                    o10 = ((api.java.util.Iterator) o6).next();
                    o11 = o10;
                    o11 = bridge.Runtime.cast(o11, api.R6.V.class);
                    o11 = ((api.R6.D) o11).getVisibility();
                    o12 = ((api.java.util.Map) o3).get(o11);
                    if (o12 != null) { block = 14; continue; }
                case 13:
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    ((api.java.util.Map) o3).put(o11, o12);
                case 14:
                    o12 = bridge.Runtime.cast(o12, api.java.util.List.class);
                    ((api.java.util.List) o12).add(o10);
                    block = 11; continue;
                case 15:
                    o6 = api.L6.n$f.e;
                    o10 = api.L6.m.$allocate();
                    ((api.L6.m) o10).$init(o6);
                    o3 = api.n6.L.g(o3, o10);
                    o3 = ((api.java.util.SortedMap) o3).values();
                    o6 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.e(o3, o6);
                    o3 = api.n6.q.w0(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i6 = ((api.java.util.List) o3).size();
                    if (i6 != i4) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.p.c(o3);
                    o1 = api.n6.q.m0(o3);
                    o1 = bridge.Runtime.cast(o1, api.R6.V.class);
                    return o1;
                case 17:
                    o3 = api.q7.f.j(arg1);
                    api.kotlin.jvm.internal.p.e(o3, o5);
                    o10 = ((api.L6.n) o0).I(o3);
                    o16 = api.L6.n$e.e;
                    i17 = 30;
                    i18 = 0;
                    o18 = null;
                    o11 = "\n";
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o3 = api.n6.q.v0(o10, o11, o12, o13, i14, o15, o16, i17, o18);
                    o4 = api.L6.F.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o9);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o8);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append$2(o0);
                    i1 = 58;
                    ((api.java.lang.StringBuilder) o5).append$2(i1);
                    i1 = ((api.java.lang.CharSequence) o3).length();
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    o1 = " no members found";
                    block = 20; continue;
                case 19:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 10;
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 20:
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.L6.F) o4).$init(o1);
                    throw (Throwable) o4;
                case 21:
                    o1 = api.n6.q.M0(o6);
                    o1 = bridge.Runtime.cast(o1, api.R6.V.class);
                    return o1;
                case 22:
                    o3 = api.L6.F.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o9);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o8);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.L6.F) o3).$init(o1);
                    throw (Throwable) o3;
            }
        }
    }

    /** G(LB7/h;LL6/n$c;)Ljava/util/Collection; */
    public static Object G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "scope";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "belonginess";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.L6.n$g.$allocate();
                    ((api.L6.n$g) o0).$init(self);
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.B7.k$a.a(arg1, o2, o2, i1, o2);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.m.class);
                    i4 = (o3 instanceof api.R6.b ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 3:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.R6.b.class);
                    o5 = ((api.R6.D) o4).getVisibility();
                    o6 = api.R6.t.h;
                    i5 = api.kotlin.jvm.internal.p.a(o5, o6);
                    if (i5 != 0) { block = 6; continue; }
                case 4:
                    i4 = ((api.L6.n$c) arg2).accept(o4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = api.m6.E.a;
                    o3 = ((api.R6.m) o3).N(o0, o4);
                    o3 = bridge.Runtime.cast(o3, api.L6.j.class);
                    block = 7; continue;
                case 6:
                    o3 = o2;
                case 7:
                    if (o3 == null) { block = 1; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 9:
                    arg1 = api.n6.q.Z0(o1);
                    return arg1;
            }
        }
    }

    /** H()Ljava/lang/Class; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.internal.e) self).i();
                    o0 = api.X6.d.f(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlin.jvm.internal.e) self).i();
                case 2:
                    return o0;
            }
        }
    }

    /** J(Ljava/lang/String;)Ljava/util/List; */
    public static Object J(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 1;
                    i8 = i1;
                case 1:
                    i2 = ((api.java.lang.String) arg1).charAt(i8);
                    i3 = 41;
                    if (i2 == i3) { block = 11; continue; }
                case 2:
                    i2 = i8;
                case 3:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i4 = 91;
                    if (i3 != i4) { block = 5; continue; }
                case 4:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o6 = "VZCBSIFJD";
                    i7 = 0;
                    o7 = null;
                    i4 = api.V7.o.O(o6, i3, i7, i4, o5);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    i2 = i2 + 1;
                    block = 9; continue;
                case 7:
                    i2 = 76;
                    if (i3 != i2) { block = 10; continue; }
                case 8:
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i3 = 59;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    i4 = i8;
                    i2 = api.V7.o.b0(o2, i3, i4, i5, i6, o7);
                    i2 = i2 + i1;
                case 9:
                    o3 = ((api.L6.n) self).M(arg1, i8, i2);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i8 = i2;
                    block = 1; continue;
                case 10:
                    o0 = api.L6.F.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown type prefix in the method signature: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.F) o0).$init(arg1);
                    throw (Throwable) o0;
                case 11:
                    return o0;
            }
        }
    }

    /** K(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 6;
        i5 = 0;
        o5 = null;
        i1 = 41;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg1;
        i0 = api.V7.o.b0(o0, i1, i2, i3, i4, o5);
        i0 = i0 + 1;
        i1 = ((api.java.lang.String) arg1).length();
        arg1 = ((api.L6.n) self).M(arg1, i0, i1);
        return arg1;
    }

    /** L(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method; */
    public static Object L(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    ((Object[]) arg3)[i0] = arg1;
                case 2:
                    o1 = ((api.L6.n) self).O(arg1, arg2, arg3, arg4);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o3 = ((api.java.lang.Class) arg1).getSuperclass();
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    o2 = self;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    i7 = arg5;
                    o1 = ((api.L6.n) o2).L(o3, o4, o5, o6, i7);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    arg1 = ((api.java.lang.Class) arg1).getInterfaces();
                    o1 = "getInterfaces(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i0;
                case 8:
                    if (i2 >= i1) { block = 16; continue; }
                case 9:
                    o9 = ((Object[]) arg1)[i2];
                    api.kotlin.jvm.internal.p.c(o9);
                    o3 = self;
                    o4 = o9;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    i8 = arg5;
                    o3 = ((api.L6.n) o3).L(o4, o5, o6, o7, i8);
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    return o3;
                case 11:
                    if (arg5 == 0) { block = 15; continue; }
                case 12:
                    o3 = api.X6.d.e(o9);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ((api.java.lang.Class) o9).getName();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = "$DefaultImpls";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o3 = api.W6.e.a(o3, o4);
                    if (o3 == null) { block = 15; continue; }
                case 13:
                    ((Object[]) arg3)[i0] = o9;
                    o3 = ((api.L6.n) self).O(o3, arg2, arg3, arg4);
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    return o3;
                case 15:
                    i2 = i2 + 1;
                    block = 8; continue;
                case 16:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** M(Ljava/lang/String;II)Ljava/lang/Class; */
    public static Object M(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).charAt(arg2);
                    i1 = 76;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlin.jvm.internal.e) self).i();
                    o0 = api.X6.d.e(o0);
                    arg2 = arg2 + 1;
                    arg3 = arg3 + -1;
                    o1 = ((api.java.lang.String) arg1).substring(arg2, arg3);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.p.e(o1, arg1);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 47;
                    i3 = 46;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.V7.o.D(o1, i2, i3, i4, i5, o6);
                    arg1 = ((api.java.lang.ClassLoader) o0).loadClass(arg1);
                    oA2 = "loadClass(...)";
                    api.kotlin.jvm.internal.p.e(arg1, oA2);
                    block = 22; continue;
                case 2:
                    i1 = 91;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg2 = arg2 + 1;
                    arg1 = ((api.L6.n) self).M(arg1, arg2, arg3);
                    arg1 = api.L6.N.f(arg1);
                    block = 22; continue;
                case 4:
                    arg2 = 86;
                    if (i0 != arg2) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.Void.TYPE;
                    oA2 = "TYPE";
                    api.kotlin.jvm.internal.p.e(arg1, oA2);
                    block = 22; continue;
                case 6:
                    arg2 = 90;
                    if (i0 != arg2) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.Boolean.TYPE;
                    block = 22; continue;
                case 8:
                    arg2 = 67;
                    if (i0 != arg2) { block = 10; continue; }
                case 9:
                    arg1 = api.java.lang.Character.TYPE;
                    block = 22; continue;
                case 10:
                    arg2 = 66;
                    if (i0 != arg2) { block = 12; continue; }
                case 11:
                    arg1 = api.java.lang.Byte.TYPE;
                    block = 22; continue;
                case 12:
                    arg2 = 83;
                    if (i0 != arg2) { block = 14; continue; }
                case 13:
                    arg1 = api.java.lang.Short.TYPE;
                    block = 22; continue;
                case 14:
                    arg2 = 73;
                    if (i0 != arg2) { block = 16; continue; }
                case 15:
                    arg1 = api.java.lang.Integer.TYPE;
                    block = 22; continue;
                case 16:
                    arg2 = 70;
                    if (i0 != arg2) { block = 18; continue; }
                case 17:
                    arg1 = api.java.lang.Float.TYPE;
                    block = 22; continue;
                case 18:
                    arg2 = 74;
                    if (i0 != arg2) { block = 20; continue; }
                case 19:
                    arg1 = api.java.lang.Long.TYPE;
                    block = 22; continue;
                case 20:
                    arg2 = 68;
                    if (i0 != arg2) { block = 23; continue; }
                case 21:
                    arg1 = api.java.lang.Double.TYPE;
                case 22:
                    return arg1;
                case 23:
                    oA2 = api.L6.F.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Unknown type prefix in the method signature: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.L6.F) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** N(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o0 = new api.java.lang.Class[i0];
                        arg2 = ((api.java.util.Collection) arg2).toArray(o0);
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class[].class);
                        i0 = java.lang.reflect.Array.getLength(arg2);
                        arg2 = api.java.util.Arrays.copyOf$2(arg2, i0);
                        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class[].class);
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(arg2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** O(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object O(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(arg3);
                        o1 = api.java.util.Arrays.copyOf$2(arg3, i1);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Class[].class);
                        o1 = ((api.java.lang.Class) arg1).getDeclaredMethod(arg2, o1);
                        o2 = ((api.java.lang.reflect.Method) o1).getReturnType();
                        i2 = api.kotlin.jvm.internal.p.a(o2, arg4);
                        if (i2 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        o0 = o1;
                        block = 11; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethods();
                        o1 = "getDeclaredMethods(...)";
                        api.kotlin.jvm.internal.p.e(arg1, o1);
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        if (i2 >= i1) { block = 11; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        o3 = ((Object[]) arg1)[i2];
                        o4 = ((api.java.lang.reflect.Method) o3).getName();
                        i4 = api.kotlin.jvm.internal.p.a(o4, arg2);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.java.lang.reflect.Method) o3).getReturnType();
                        i4 = api.kotlin.jvm.internal.p.a(o4, arg4);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.lang.reflect.Method) o3).getParameterTypes();
                        i4 = api.java.util.Arrays.$equals$2(o4, arg3);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o0 = o3;
                    block = 11; continue;
                case 10:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** v(Ljava/util/List;Ljava/lang/String;Z)V */
    public static void v(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.L6.n) self).J(arg2);
                    ((api.java.util.List) arg1).addAll(arg2);
                    iA2 = ((api.java.util.List) arg2).size();
                    iA2 = iA2 + 31;
                    iA2 = iA2 / 32;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA2) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.Integer.TYPE;
                    o2 = "TYPE";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    ((api.java.util.List) arg1).add(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.L6.n.i;
                    ((api.java.util.List) arg1).remove(arg2);
                    oA3 = "DEFAULT_CONSTRUCTOR_MARKER";
                    api.kotlin.jvm.internal.p.e(arg2, oA3);
                    ((api.java.util.List) arg1).add(arg2);
                    block = 6; continue;
                case 5:
                    arg2 = api.java.lang.Object.class;
                    ((api.java.util.List) arg1).add(arg2);
                case 6:
                    return;
            }
        }
    }

    /** w(Ljava/lang/String;)Ljava/lang/reflect/Constructor; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "desc";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.kotlin.jvm.internal.e) self).i();
        arg1 = ((api.L6.n) self).J(arg1);
        arg1 = ((api.L6.n) self).N(o0, arg1);
        return arg1;
    }

    /** x(Ljava/lang/String;)Ljava/lang/reflect/Constructor; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "desc";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.kotlin.jvm.internal.e) self).i();
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        i2 = 1;
        ((api.L6.n) self).v(o1, arg1, i2);
        arg1 = api.m6.E.a;
        arg1 = ((api.L6.n) self).N(o0, o1);
        return arg1;
    }

    /** y(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method; */
    public static Object y(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "desc";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "<init>";
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.kotlin.jvm.internal.e) self).i();
                    ((api.java.util.ArrayList) o0).add(o1);
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.L6.n) self).v(o0, arg2, i1);
                    o3 = ((api.L6.n) self).H();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "$default";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o4 = ((api.java.lang.StringBuilder) o2).$toString();
                    arg1 = new api.java.lang.Class[i1];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    o5 = arg1;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Class[].class);
                    o6 = ((api.L6.n) self).K(arg2);
                    o2 = self;
                    i7 = arg3;
                    arg1 = ((api.L6.n) o2).L(o3, o4, o5, o6, i7);
                    return arg1;
            }
        }
    }

    /** z(Ljava/lang/String;Ljava/lang/String;)LR6/y; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = "name";
                    api.kotlin.jvm.internal.p.f(o1, o3);
                    o3 = "signature";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o3 = "<init>";
                    i3 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i3 == 0) { block = 13; continue; }
                case 1:
                    o3 = ((api.L6.n) self).D();
                    o3 = api.n6.q.Z0(o3);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = ((api.java.lang.Iterable) o3).iterator();
                case 2:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 3:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.R6.l.class);
                    i8 = ((api.R6.l) o7).x();
                    if (i8 == 0) { block = 9; continue; }
                case 4:
                    o8 = ((api.R6.l) o7).b();
                    o9 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.p.e(o8, o9);
                    i8 = api.u7.h.d(o8);
                    if (i8 == 0) { block = 9; continue; }
                case 5:
                    o8 = api.L6.K.a;
                    o8 = ((api.L6.K) o8).g(o7);
                    o8 = ((api.L6.h) o8).a();
                    o10 = "constructor-impl";
                    i11 = 0;
                    o11 = null;
                    i12 = 2;
                    i13 = 0;
                    o13 = null;
                    i10 = api.V7.o.K(o8, o10, i11, i12, o13);
                    if (i10 == 0) { block = 8; continue; }
                case 6:
                    o10 = ")V";
                    i10 = api.V7.o.w(o8, o10, i11, i12, o13);
                    if (i10 == 0) { block = 8; continue; }
                case 7:
                    o10 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o10).$init();
                    o11 = "V";
                    o8 = api.V7.o.u0(o8, o11);
                    ((api.java.lang.StringBuilder) o10).append(o8);
                    o7 = ((api.R6.l) o7).b();
                    api.kotlin.jvm.internal.p.e(o7, o9);
                    o7 = api.M6.k.t(o7);
                    ((api.java.lang.StringBuilder) o10).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o10).$toString();
                    block = 10; continue;
                case 8:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid signature of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o7);
                    o2 = ": ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o8);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o2).$init(o1);
                    throw (Throwable) o2;
                case 9:
                    o8 = api.L6.K.a;
                    o7 = ((api.L6.K) o8).g(o7);
                    o7 = ((api.L6.h) o7).a();
                case 10:
                    i7 = api.kotlin.jvm.internal.p.a(o7, o2);
                    if (i7 == 0) { block = 2; continue; }
                case 11:
                    ((api.java.util.Collection) o4).add(o6);
                    block = 2; continue;
                case 12:
                    o8 = o3;
                    block = 17; continue;
                case 13:
                    o3 = api.q7.f.j(arg1);
                    o4 = "identifier(...)";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    o3 = ((api.L6.n) o0).E(o3);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = ((api.java.lang.Iterable) o3).iterator();
                case 14:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 15:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.R6.y.class);
                    o8 = api.L6.K.a;
                    o7 = ((api.L6.K) o8).g(o7);
                    o7 = ((api.L6.h) o7).a();
                    i7 = api.kotlin.jvm.internal.p.a(o7, o2);
                    if (i7 == 0) { block = 14; continue; }
                case 16:
                    ((api.java.util.Collection) o4).add(o6);
                    block = 14; continue;
                case 17:
                    i3 = ((api.java.util.List) o4).size();
                    i5 = 1;
                    if (i3 == i5) { block = 22; continue; }
                case 18:
                    o14 = api.L6.n$d.e;
                    i15 = 30;
                    i16 = 0;
                    o16 = null;
                    o9 = "\n";
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = api.n6.q.v0(o8, o9, o10, o11, i12, o13, o14, i15, o16);
                    o4 = api.L6.F.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Function \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = "\' (JVM signature: ";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o1 = ") not resolved in ";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append$2(o0);
                    i1 = 58;
                    ((api.java.lang.StringBuilder) o5).append$2(i1);
                    i1 = ((api.java.lang.CharSequence) o3).length();
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    o1 = " no members found";
                    block = 21; continue;
                case 20:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 10;
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 21:
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.L6.F) o4).$init(o1);
                    throw (Throwable) o4;
                case 22:
                    o1 = api.n6.q.M0(o4);
                    o1 = bridge.Runtime.cast(o1, api.R6.y.class);
                    return o1;
            }
        }
    }
}
