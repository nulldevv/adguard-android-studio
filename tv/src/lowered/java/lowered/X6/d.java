package lowered.X6;

/** reflectClassUtil.kt (X6.d) */
public final class d {
    /** Ljava/util/List; */
    public static Object a;
    /** Ljava/util/Map; */
    public static Object b;
    /** Ljava/util/Map; */
    public static Object c;
    /** Ljava/util/Map; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Boolean.TYPE;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o1 = api.java.lang.Byte.TYPE;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o2 = api.java.lang.Character.TYPE;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    o3 = api.java.lang.Double.TYPE;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    o4 = api.java.lang.Float.TYPE;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    o5 = api.java.lang.Integer.TYPE;
                    o5 = api.kotlin.jvm.internal.Reflection.b(o5);
                    o6 = api.java.lang.Long.TYPE;
                    o6 = api.kotlin.jvm.internal.Reflection.b(o6);
                    o7 = api.java.lang.Short.TYPE;
                    o7 = api.kotlin.jvm.internal.Reflection.b(o7);
                    i8 = 8;
                    o8 = new api.kotlin.reflect.KClass[i8];
                    i9 = 0;
                    o9 = null;
                    ((Object[]) o8)[i9] = o0;
                    i0 = 1;
                    ((Object[]) o8)[i0] = o1;
                    i1 = 2;
                    ((Object[]) o8)[i1] = o2;
                    i1 = 3;
                    ((Object[]) o8)[i1] = o3;
                    i1 = 4;
                    ((Object[]) o8)[i1] = o4;
                    i1 = 5;
                    ((Object[]) o8)[i1] = o5;
                    i1 = 6;
                    ((Object[]) o8)[i1] = o6;
                    i1 = 7;
                    ((Object[]) o8)[i1] = o7;
                    o1 = api.n6.q.p(o8);
                    api.X6.d.a = o1;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.kotlin.reflect.KClass.class);
                    o5 = api.A6.JvmClassMapping.c(o4);
                    o4 = api.A6.JvmClassMapping.d(o4);
                    o4 = api.m6.Tuples$t.a(o5, o4);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 3:
                    o1 = api.n6.L.s(o2);
                    api.X6.d.b = o1;
                    o1 = api.X6.d.a;
                    o2 = api.java.util.ArrayList.$allocate();
                    i4 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.kotlin.reflect.KClass.class);
                    o5 = api.A6.JvmClassMapping.d(o4);
                    o4 = api.A6.JvmClassMapping.c(o4);
                    o4 = api.m6.Tuples$t.a(o5, o4);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 4; continue;
                case 6:
                    o1 = api.n6.L.s(o2);
                    api.X6.d.c = o1;
                    o31 = api.B6.Functions$m.class;
                    o32 = api.B6.Functions$n.class;
                    o10 = api.B6.Functions$a.class;
                    o11 = api.kotlin.jvm.functions.Function1.class;
                    o12 = api.kotlin.jvm.functions.Function2.class;
                    o13 = api.B6.Functions$o.class;
                    o14 = api.B6.Functions$p.class;
                    o15 = api.B6.Functions$q.class;
                    o16 = api.B6.Functions$r.class;
                    o17 = api.B6.Functions$s.class;
                    o18 = api.B6.Functions$t.class;
                    o19 = api.B6.Functions$u.class;
                    o20 = api.B6.Functions$b.class;
                    o21 = api.B6.Functions$c.class;
                    o22 = api.B6.Functions$d.class;
                    o23 = api.B6.Functions$e.class;
                    o24 = api.B6.Functions$f.class;
                    o25 = api.B6.Functions$g.class;
                    o26 = api.B6.Functions$h.class;
                    o27 = api.B6.Functions$i.class;
                    o28 = api.B6.Functions$j.class;
                    o29 = api.B6.Functions$k.class;
                    o30 = api.B6.Functions$l.class;
                    o1 = new api.java.lang.Class[] {(api.java.lang.Class) o10, (api.java.lang.Class) o11, (api.java.lang.Class) o12, (api.java.lang.Class) o13, (api.java.lang.Class) o14, (api.java.lang.Class) o15, (api.java.lang.Class) o16, (api.java.lang.Class) o17, (api.java.lang.Class) o18, (api.java.lang.Class) o19, (api.java.lang.Class) o20, (api.java.lang.Class) o21, (api.java.lang.Class) o22, (api.java.lang.Class) o23, (api.java.lang.Class) o24, (api.java.lang.Class) o25, (api.java.lang.Class) o26, (api.java.lang.Class) o27, (api.java.lang.Class) o28, (api.java.lang.Class) o29, (api.java.lang.Class) o30, (api.java.lang.Class) o31, (api.java.lang.Class) o32};
                    o1 = api.n6.q.p(o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i4 = i9 + 1;
                    if (i9 >= 0) { block = 10; continue; }
                case 9:
                    api.n6.q.w();
                case 10:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Class.class);
                    o5 = api.java.lang.Integer.valueOf(i9);
                    o3 = api.m6.Tuples$t.a(o3, o5);
                    ((api.java.util.Collection) o2).add(o3);
                    i9 = i4;
                    block = 7; continue;
                case 11:
                    o0 = api.n6.L.s(o2);
                    api.X6.d.d = o0;
                    return;
            }
        }
    }

    /** a(Ljava/lang/Class;)Lq7/b; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 != 0) { block = 14; continue; }
                case 1:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 != 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.java.lang.Class) arg1).getEnclosingMethod();
                    if (o0 != null) { block = 11; continue; }
                case 3:
                    o0 = ((api.java.lang.Class) arg1).getEnclosingConstructor();
                    if (o0 != null) { block = 11; continue; }
                case 4:
                    o0 = ((api.java.lang.Class) arg1).getSimpleName();
                    o1 = "getSimpleName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    o0 = ((api.java.lang.Class) arg1).getDeclaringClass();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o0 = api.X6.d.a(o0);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.lang.Class) arg1).getSimpleName();
                    o1 = api.q7.Name.j(o1);
                    o0 = ((api.q7.ClassId) o0).d(o1);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.q7.FqName.$allocate();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.q7.FqName) o0).$init(arg1);
                    o0 = api.q7.ClassId.m(o0);
                case 10:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    block = 12; continue;
                case 11:
                    o0 = api.q7.FqName.$allocate();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.q7.FqName) o0).$init(arg1);
                    arg1 = api.q7.ClassId.$allocate();
                    o1 = ((api.q7.FqName) o0).e();
                    o0 = ((api.q7.FqName) o0).g();
                    o0 = api.q7.FqName.k(o0);
                    i2 = 1;
                    ((api.q7.ClassId) arg1).$init(o1, o0, i2);
                    o0 = arg1;
                case 12:
                    return o0;
                case 13:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Can\'t compute ClassId for array type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 14:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Can\'t compute ClassId for primitive type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 == 0) { block = 22; continue; }
                case 1:
                    o0 = ((api.java.lang.Class) arg1).getName();
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    switch (i1) {
                        case -1325958191: block = 19; continue;
                        case 104431: block = 17; continue;
                        case 3039496: block = 15; continue;
                        case 3052374: block = 13; continue;
                        case 3327612: block = 11; continue;
                        case 3625364: block = 9; continue;
                        case 64711720: block = 7; continue;
                        case 97526364: block = 5; continue;
                        case 109413500: block = 3; continue;
                    }
                case 2:
                    block = 21; continue;
                case 3:
                    o1 = "short";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 4:
                    arg1 = "S";
                    block = 25; continue;
                case 5:
                    o1 = "float";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 6:
                    arg1 = "F";
                    block = 25; continue;
                case 7:
                    o1 = "boolean";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 8:
                    arg1 = "Z";
                    block = 25; continue;
                case 9:
                    o1 = "void";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 10:
                    arg1 = "V";
                    block = 25; continue;
                case 11:
                    o1 = "long";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 12:
                    arg1 = "J";
                    block = 25; continue;
                case 13:
                    o1 = "char";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 14:
                    arg1 = "C";
                    block = 25; continue;
                case 15:
                    o1 = "byte";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 16:
                    arg1 = "B";
                    block = 25; continue;
                case 17:
                    o1 = "int";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 18:
                    arg1 = "I";
                    block = 25; continue;
                case 19:
                    o1 = "double";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg1 = "D";
                    block = 25; continue;
                case 21:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported primitive type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 22:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    o1 = "getName(...)";
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o2 = ((api.java.lang.Class) arg1).getName();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o1);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i3 = 46;
                    i4 = 47;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.V7.o.D(o2, i3, i4, i5, i6, o7);
                    block = 25; continue;
                case 24:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i2 = 76;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    o3 = ((api.java.lang.Class) arg1).getName();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o1);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i4 = 46;
                    i5 = 47;
                    i6 = 0;
                    o6 = null;
                    arg1 = api.V7.o.D(o3, i4, i5, i6, i7, o8);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    iA0 = 59;
                    ((api.java.lang.StringBuilder) o0).append$2(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 25:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/reflect/Type;)Ljava/util/List; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.lang.reflect.ParameterizedType ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.ParameterizedType.class);
                    o1 = ((api.java.lang.reflect.ParameterizedType) o0).getOwnerType();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.reflect.ParameterizedType) o0).getActualTypeArguments();
                    o0 = "getActualTypeArguments(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = api.n6.i.u0(arg1);
                    return arg1;
                case 4:
                    o0 = api.X6.d$a.e;
                    arg1 = api.U7.k.i(arg1, o0);
                    o0 = api.X6.d$b.e;
                    arg1 = api.U7.k.s(arg1, o0);
                    arg1 = api.U7.k.E(arg1);
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.X6.d.b;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
        return arg1;
    }

    /** e(Ljava/lang/Class;)Ljava/lang/ClassLoader; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.java.lang.Class) arg1).getClassLoader();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.ClassLoader.getSystemClassLoader();
                    o0 = "getSystemClassLoader(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                case 2:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.X6.d.c;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
        return arg1;
    }

    /** g(Ljava/lang/Class;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.Enum.class;
        iA0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
        return iA0;
    }
}
