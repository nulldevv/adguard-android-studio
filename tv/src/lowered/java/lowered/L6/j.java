package lowered.L6;

/** L6.j */
public abstract class j {
    /** LL6/H$a; */
    public Object e;
    /** LL6/H$a; */
    public Object i;
    /** LL6/H$a; */
    public Object j;
    /** LL6/H$a; */
    public Object k;
    /** LL6/H$a; */
    public Object l;
    /** Lm6/g; */
    public Object m;

    /** C()LM6/e; */
    public abstract Object C();

    /** D()LL6/n; */
    public abstract Object D();

    /** E()LM6/e; */
    public abstract Object E();

    /** F()LR6/b; */
    public abstract Object F();

    /** I()Z */
    public abstract boolean I();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.L6.j$b.$allocate();
        ((api.L6.j$b) o0).$init(self);
        o0 = api.L6.H.b(o0);
        o1 = "lazySoft(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.L6.j) self).e = o0;
        o0 = api.L6.j$c.$allocate();
        ((api.L6.j$c) o0).$init(self);
        o0 = api.L6.H.b(o0);
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.L6.j) self).i = o0;
        o0 = api.L6.j$d.$allocate();
        ((api.L6.j$d) o0).$init(self);
        o0 = api.L6.H.b(o0);
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.L6.j) self).j = o0;
        o0 = api.L6.j$e.$allocate();
        ((api.L6.j$e) o0).$init(self);
        o0 = api.L6.H.b(o0);
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.L6.j) self).k = o0;
        o0 = api.L6.j$a.$allocate();
        ((api.L6.j$a) o0).$init(self);
        o0 = api.L6.H.b(o0);
        api.kotlin.jvm.internal.p.e(o0, o1);
        ((api.L6.j) self).l = o0;
        o0 = api.m6.k.PUBLICATION;
        o1 = api.L6.j$f.$allocate();
        ((api.L6.j$f) o1).$init(self);
        o0 = api.m6.h.b(o0, o1);
        ((api.L6.j) self).m = o0;
        return;
    }

    /** t(LL6/j;LI6/n;)Ljava/lang/Object; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L6.j) arg1).z(arg2);
        return arg1;
    }

    /** u(LL6/j;)Ljava/lang/reflect/Type; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.L6.j) arg1).A();
        return arg1;
    }

    /** v(LL6/j;LI6/j;)I */
    public static int v(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.L6.j) arg1).G(arg2);
        return iA0;
    }

    /** w(LL6/j;)Lm6/g; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.L6.j) arg1).m;
        return arg1;
    }

    /** A()Ljava/lang/reflect/Type; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I6.c) self).isSuspend();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    o0 = ((api.L6.j) self).C();
                    o0 = ((api.M6.e) o0).a();
                    o0 = api.n6.q.z0(o0);
                    i2 = (o0 instanceof api.java.lang.reflect.ParameterizedType ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.ParameterizedType.class);
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.lang.reflect.ParameterizedType) o0).getRawType();
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    o3 = api.r6.d.class;
                    i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i2 == 0) { block = 14; continue; }
                case 8:
                    o0 = ((api.java.lang.reflect.ParameterizedType) o0).getActualTypeArguments();
                    o2 = "getActualTypeArguments(...)";
                    api.kotlin.jvm.internal.p.e(o0, o2);
                    o0 = api.n6.i.h0(o0);
                    i2 = (o0 instanceof api.java.lang.reflect.WildcardType ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.WildcardType.class);
                    block = 11; continue;
                case 10:
                    o0 = o1;
                case 11:
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    o0 = ((api.java.lang.reflect.WildcardType) o0).getLowerBounds();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = api.n6.i.I(o0);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Type.class);
                case 14:
                    return o1;
            }
        }
    }

    /** B()[Ljava/lang/Object; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.j) self).l;
        o0 = ((api.L6.H$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
        o0 = ((api.java.lang.Object) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
        return o0;
    }

    /** G(LI6/j;)I */
    public static int G(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.j) self).m;
                    o0 = ((api.m6.g) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.I6.j) arg1).getType();
                    i0 = api.L6.N.m(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.I6.j) arg1).getType();
                    o0 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.L6.C.class);
                    arg1 = ((api.L6.C) arg1).n();
                    arg1 = api.I7.p0.a(arg1);
                    arg1 = api.M6.k.m(arg1);
                    api.kotlin.jvm.internal.p.c(arg1);
                    iA1 = ((api.java.util.List) arg1).size();
                    block = 4; continue;
                case 3:
                    iA1 = 1;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Check if parametersNeedMFVCFlattening is true before";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** H()Z */
    public static int H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I6.c) self).getName();
                    o1 = "<init>";
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.L6.j) self).D();
                    o0 = ((api.kotlin.jvm.internal.e) o0).i();
                    i0 = ((api.java.lang.Class) o0).isAnnotation();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.L6.j) self).C();
                        arg1 = ((api.M6.e) o0).call(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    o0 = api.J6.a.$allocate();
                    ((api.J6.a) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** callBy(Ljava/util/Map;)Ljava/lang/Object; */
    public static Object callBy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.L6.j) self).H();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.L6.j) self).x(arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.L6.j) self).y(arg1, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** getAnnotations()Ljava/util/List; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.j) self).e;
        o0 = ((api.L6.H$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.j) self).i;
        o0 = ((api.L6.H$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getReturnType()LI6/n; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.j) self).j;
        o0 = ((api.L6.H$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.I6.n.class);
        return o0;
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.j) self).k;
        o0 = ((api.L6.H$a) o0).invoke();
        o1 = "invoke(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getVisibility()LI6/r; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L6.j) self).F();
        o0 = ((api.R6.D) o0).getVisibility();
        o1 = "getVisibility(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = api.L6.N.t(o0);
        return o0;
    }

    /** isAbstract()Z */
    public static int isAbstract(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.j) self).F();
                    o0 = ((api.R6.D) o0).k();
                    o1 = api.R6.E.ABSTRACT;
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

    /** isFinal()Z */
    public static int isFinal(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.j) self).F();
                    o0 = ((api.R6.D) o0).k();
                    o1 = api.R6.E.FINAL;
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

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.j) self).F();
                    o0 = ((api.R6.D) o0).k();
                    o1 = api.R6.E.OPEN;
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

    /** x(Ljava/util/Map;)Ljava/lang/Object; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.j) self).getParameters();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I6.j.class);
                    i3 = ((api.java.util.Map) arg1).containsKey(o2);
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.java.util.Map) arg1).get(o2);
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Annotation argument value cannot be null (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    i3 = ((api.I6.j) o2).s();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i3 = 0;
                    o3 = null;
                    block = 10; continue;
                case 8:
                    i3 = ((api.I6.j) o2).h();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.I6.j) o2).getType();
                    o3 = ((api.L6.j) self).z(o2);
                case 10:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No argument provided for a required parameter: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = ((api.L6.j) self).E();
                    if (arg1 == null) { block = 17; continue; }
                case 13:
                    i0 = 0;
                    o0 = null;
                case 14:
                    try {
                        o0 = new api.java.lang.Object[i0];
                        o0 = ((api.java.util.Collection) o1).toArray(o0);
                        arg1 = ((api.M6.e) arg1).call(o0);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    return arg1;
                case 16:
                    arg1 = caughtError;
                    o0 = api.J6.a.$allocate();
                    ((api.J6.a) o0).$init(arg1);
                    throw (Throwable) o0;
                case 17:
                    arg1 = api.L6.F.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "This callable does not support a default call: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.L6.j) self).F();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.L6.F) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** y(Ljava/util/Map;Lr6/d;)Ljava/lang/Object; */
    public static Object y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = "args";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    o1 = ((api.L6.j) self).getParameters();
                    i2 = ((api.java.util.List) o1).isEmpty();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    try {
                        arg1 = ((api.L6.j) self).C();
                        i1 = ((api.I6.c) self).isSuspend();
                        if (i1 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o0 = new api.r6.d[i0];
                        ((Object[]) o0)[i3] = arg2;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o0 = new api.r6.d[i3];
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.M6.e) arg1).call(o0);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    arg2 = api.J6.a.$allocate();
                    ((api.J6.a) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 7:
                    i2 = ((api.java.util.List) o1).size();
                    i4 = ((api.I6.c) self).isSuspend();
                    i2 = i2 + i4;
                    o4 = ((api.L6.j) self).B();
                    i5 = ((api.I6.c) self).isSuspend();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    i5 = ((api.java.util.List) o1).size();
                    ((Object[]) o4)[i5] = arg2;
                case 9:
                    arg2 = ((api.L6.j) self).m;
                    arg2 = ((api.m6.g) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    o1 = ((api.java.util.List) o1).iterator();
                    i5 = i3;
                case 10:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 27; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o6 = bridge.Runtime.cast(o6, api.I6.j.class);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    i7 = ((api.L6.j) self).G(o6);
                    block = 14; continue;
                case 13:
                    i7 = i0;
                case 14:
                    i8 = ((api.java.util.Map) arg1).containsKey(o6);
                    if (i8 == 0) { block = 16; continue; }
                case 15:
                    i8 = ((api.I6.j) o6).f();
                    o9 = ((api.java.util.Map) arg1).get(o6);
                    ((Object[]) o4)[i8] = o9;
                    block = 24; continue;
                case 16:
                    i8 = ((api.I6.j) o6).s();
                    if (i8 == 0) { block = 23; continue; }
                case 17:
                    o3 = "null cannot be cast to non-null type kotlin.Int";
                    if (iA2 == 0) { block = 21; continue; }
                case 18:
                    i8 = i5 + i7;
                    i9 = i5;
                case 19:
                    if (i9 >= i8) { block = 22; continue; }
                case 20:
                    i10 = i9 / 32;
                    i10 = i10 + i2;
                    o11 = ((Object[]) o4)[i10];
                    api.kotlin.jvm.internal.p.d(o11, o3);
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Integer.class);
                    i11 = ((api.java.lang.Integer) o11).intValue();
                    i12 = i9 % 32;
                    i12 = i0 << i12;
                    i11 = i11 | i12;
                    o11 = api.java.lang.Integer.valueOf(i11);
                    ((Object[]) o4)[i10] = o11;
                    i9 = i9 + i0;
                    block = 19; continue;
                case 21:
                    i8 = i5 / 32;
                    i8 = i8 + i2;
                    o9 = ((Object[]) o4)[i8];
                    api.kotlin.jvm.internal.p.d(o9, o3);
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o9).intValue();
                    i9 = i5 % 32;
                    i9 = i0 << i9;
                    i3 = i3 | i9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((Object[]) o4)[i8] = o3;
                case 22:
                    i3 = i0;
                    block = 24; continue;
                case 23:
                    i8 = ((api.I6.j) o6).h();
                    if (i8 == 0) { block = 26; continue; }
                case 24:
                    o6 = ((api.I6.j) o6).j();
                    o8 = api.I6.j$a.VALUE;
                    if (o6 != o8) { block = 10; continue; }
                case 25:
                    i5 = i5 + i7;
                    block = 10; continue;
                case 26:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "No argument provided for a required parameter: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(o6);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 27:
                    if (i3 != 0) { block = 31; continue; }
                case 28:
                    try {
                        arg1 = ((api.L6.j) self).C();
                        arg2 = api.java.util.Arrays.copyOf$2(o4, i2);
                        o0 = "copyOf(...)";
                        api.kotlin.jvm.internal.p.e(arg2, o0);
                        arg1 = ((api.M6.e) arg1).call(arg2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    return arg1;
                case 30:
                    arg1 = caughtError;
                    arg2 = api.J6.a.$allocate();
                    ((api.J6.a) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 31:
                    arg1 = ((api.L6.j) self).E();
                    if (arg1 == null) { block = 35; continue; }
                case 32:
                    try {
                        arg1 = ((api.M6.e) arg1).call(o4);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 33:
                    return arg1;
                case 34:
                    arg1 = caughtError;
                    arg2 = api.J6.a.$allocate();
                    ((api.J6.a) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 35:
                    arg1 = api.L6.F.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "This callable does not support a default call: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.L6.j) self).F();
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.L6.F) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** z(LI6/n;)Ljava/lang/Object; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.K6.b.b(arg1);
                    arg1 = api.A6.a.b(arg1);
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    i0 = 0;
                    o0 = null;
                    arg1 = api.java.lang.reflect.Array.newInstance(arg1, i0);
                    o0 = "run(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
                case 2:
                    o0 = api.L6.F.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot instantiate the default empty array of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ", because it is not an array type";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.F) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
