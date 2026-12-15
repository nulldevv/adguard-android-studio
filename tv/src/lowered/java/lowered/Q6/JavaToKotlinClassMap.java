package lowered.Q6;

/** JavaToKotlinClassMap.kt (Q6.c) */
public final class JavaToKotlinClassMap {
    /** LQ6/c; */
    public static Object a;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    /** Lq7/b; */
    public static Object f;
    /** Lq7/c; */
    public static Object g;
    /** Lq7/b; */
    public static Object h;
    /** Lq7/b; */
    public static Object i;
    /** Lq7/b; */
    public static Object j;
    /** Ljava/util/HashMap; */
    public static Object k;
    /** Ljava/util/HashMap; */
    public static Object l;
    /** Ljava/util/HashMap; */
    public static Object m;
    /** Ljava/util/HashMap; */
    public static Object n;
    /** Ljava/util/HashMap; */
    public static Object o;
    /** Ljava/util/HashMap; */
    public static Object p;
    /** Ljava/util/List; */
    public static Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Q6.JavaToKotlinClassMap.$allocate();
                    ((api.Q6.JavaToKotlinClassMap) o0).$init();
                    api.Q6.JavaToKotlinClassMap.a = o0;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.P6.FunctionTypeKind$a.e;
                    o3 = ((api.P6.FunctionTypeKind) o2).b();
                    o3 = ((api.q7.FqName) o3).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i3 = 46;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    o2 = ((api.P6.FunctionTypeKind) o2).a();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.Q6.JavaToKotlinClassMap.b = o1;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.P6.FunctionTypeKind$b.e;
                    o4 = ((api.P6.FunctionTypeKind) o2).b();
                    o4 = ((api.q7.FqName) o4).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    o2 = ((api.P6.FunctionTypeKind) o2).a();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.Q6.JavaToKotlinClassMap.c = o1;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.P6.FunctionTypeKind$d.e;
                    o4 = ((api.P6.FunctionTypeKind) o2).b();
                    o4 = ((api.q7.FqName) o4).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    o2 = ((api.P6.FunctionTypeKind) o2).a();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.Q6.JavaToKotlinClassMap.d = o1;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.P6.FunctionTypeKind$c.e;
                    o4 = ((api.P6.FunctionTypeKind) o2).b();
                    o4 = ((api.q7.FqName) o4).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    o2 = ((api.P6.FunctionTypeKind) o2).a();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.Q6.JavaToKotlinClassMap.e = o1;
                    o1 = api.q7.FqName.$allocate();
                    o2 = "kotlin.jvm.functions.FunctionN";
                    ((api.q7.FqName) o1).$init(o2);
                    o1 = api.q7.ClassId.m(o1);
                    o2 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    api.Q6.JavaToKotlinClassMap.f = o1;
                    o1 = ((api.q7.ClassId) o1).b();
                    o4 = "asSingleFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    api.Q6.JavaToKotlinClassMap.g = o1;
                    o1 = api.q7.StandardClassIds$i.a;
                    o4 = ((api.q7.StandardClassIds$i) o1).k();
                    api.Q6.JavaToKotlinClassMap.h = o4;
                    o1 = ((api.q7.StandardClassIds$i) o1).j();
                    api.Q6.JavaToKotlinClassMap.i = o1;
                    o1 = api.java.lang.Class.class;
                    o1 = ((api.Q6.JavaToKotlinClassMap) o0).g(o1);
                    api.Q6.JavaToKotlinClassMap.j = o1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    api.Q6.JavaToKotlinClassMap.k = o1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    api.Q6.JavaToKotlinClassMap.l = o1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    api.Q6.JavaToKotlinClassMap.m = o1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    api.Q6.JavaToKotlinClassMap.n = o1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    api.Q6.JavaToKotlinClassMap.o = o1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    api.Q6.JavaToKotlinClassMap.p = o1;
                    o1 = api.O6.StandardNames$a.U;
                    o1 = api.q7.ClassId.m(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o4 = api.O6.StandardNames$a.c0;
                    o5 = api.q7.ClassId.$allocate();
                    o6 = ((api.q7.ClassId) o1).h();
                    o7 = ((api.q7.ClassId) o1).h();
                    o8 = "getPackageFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                    o4 = api.q7.FqNamesUtil$e.g(o4, o7);
                    i7 = 0;
                    o7 = null;
                    ((api.q7.ClassId) o5).$init(o6, o4, i7);
                    o9 = api.Q6.JavaToKotlinClassMap$a.$allocate();
                    o4 = api.java.lang.Iterable.class;
                    o4 = ((api.Q6.JavaToKotlinClassMap) o0).g(o4);
                    ((api.Q6.JavaToKotlinClassMap$a) o9).$init(o4, o1, o5);
                    o1 = api.O6.StandardNames$a.T;
                    o1 = api.q7.ClassId.m(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o4 = api.O6.StandardNames$a.b0;
                    o5 = api.q7.ClassId.$allocate();
                    o6 = ((api.q7.ClassId) o1).h();
                    o10 = ((api.q7.ClassId) o1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o10, o8);
                    o4 = api.q7.FqNamesUtil$e.g(o4, o10);
                    ((api.q7.ClassId) o5).$init(o6, o4, i7);
                    o10 = api.Q6.JavaToKotlinClassMap$a.$allocate();
                    o4 = api.java.util.Iterator.class;
                    o4 = ((api.Q6.JavaToKotlinClassMap) o0).g(o4);
                    ((api.Q6.JavaToKotlinClassMap$a) o10).$init(o4, o1, o5);
                    o1 = api.O6.StandardNames$a.V;
                    o1 = api.q7.ClassId.m(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o4 = api.O6.StandardNames$a.d0;
                    o5 = api.q7.ClassId.$allocate();
                    o6 = ((api.q7.ClassId) o1).h();
                    o11 = ((api.q7.ClassId) o1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o11, o8);
                    o4 = api.q7.FqNamesUtil$e.g(o4, o11);
                    ((api.q7.ClassId) o5).$init(o6, o4, i7);
                    o11 = api.Q6.JavaToKotlinClassMap$a.$allocate();
                    o4 = api.java.util.Collection.class;
                    o4 = ((api.Q6.JavaToKotlinClassMap) o0).g(o4);
                    ((api.Q6.JavaToKotlinClassMap$a) o11).$init(o4, o1, o5);
                    o1 = api.O6.StandardNames$a.W;
                    o1 = api.q7.ClassId.m(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o4 = api.O6.StandardNames$a.e0;
                    o5 = api.q7.ClassId.$allocate();
                    o6 = ((api.q7.ClassId) o1).h();
                    o12 = ((api.q7.ClassId) o1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o12, o8);
                    o4 = api.q7.FqNamesUtil$e.g(o4, o12);
                    ((api.q7.ClassId) o5).$init(o6, o4, i7);
                    o12 = api.Q6.JavaToKotlinClassMap$a.$allocate();
                    o4 = api.java.util.List.class;
                    o4 = ((api.Q6.JavaToKotlinClassMap) o0).g(o4);
                    ((api.Q6.JavaToKotlinClassMap$a) o12).$init(o4, o1, o5);
                    o1 = api.O6.StandardNames$a.Y;
                    o1 = api.q7.ClassId.m(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o4 = api.O6.StandardNames$a.g0;
                    o5 = api.q7.ClassId.$allocate();
                    o6 = ((api.q7.ClassId) o1).h();
                    o13 = ((api.q7.ClassId) o1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o13, o8);
                    o4 = api.q7.FqNamesUtil$e.g(o4, o13);
                    ((api.q7.ClassId) o5).$init(o6, o4, i7);
                    o13 = api.Q6.JavaToKotlinClassMap$a.$allocate();
                    o4 = api.java.util.Set.class;
                    o4 = ((api.Q6.JavaToKotlinClassMap) o0).g(o4);
                    ((api.Q6.JavaToKotlinClassMap$a) o13).$init(o4, o1, o5);
                    o1 = api.O6.StandardNames$a.X;
                    o1 = api.q7.ClassId.m(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o4 = api.O6.StandardNames$a.f0;
                    o5 = api.q7.ClassId.$allocate();
                    o6 = ((api.q7.ClassId) o1).h();
                    o14 = ((api.q7.ClassId) o1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o14, o8);
                    o4 = api.q7.FqNamesUtil$e.g(o4, o14);
                    ((api.q7.ClassId) o5).$init(o6, o4, i7);
                    o14 = api.Q6.JavaToKotlinClassMap$a.$allocate();
                    o4 = api.java.util.ListIterator.class;
                    o4 = ((api.Q6.JavaToKotlinClassMap) o0).g(o4);
                    ((api.Q6.JavaToKotlinClassMap$a) o14).$init(o4, o1, o5);
                    o1 = api.O6.StandardNames$a.Z;
                    o4 = api.q7.ClassId.m(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o2);
                    o5 = api.O6.StandardNames$a.h0;
                    o6 = api.q7.ClassId.$allocate();
                    o15 = ((api.q7.ClassId) o4).h();
                    o3 = ((api.q7.ClassId) o4).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o8);
                    o3 = api.q7.FqNamesUtil$e.g(o5, o3);
                    ((api.q7.ClassId) o6).$init(o15, o3, i7);
                    o15 = api.Q6.JavaToKotlinClassMap$a.$allocate();
                    o3 = api.java.util.Map.class;
                    o3 = ((api.Q6.JavaToKotlinClassMap) o0).g(o3);
                    ((api.Q6.JavaToKotlinClassMap$a) o15).$init(o3, o4, o6);
                    o1 = api.q7.ClassId.m(o1);
                    o3 = api.O6.StandardNames$a.a0;
                    o3 = ((api.q7.FqName) o3).g();
                    o1 = ((api.q7.ClassId) o1).d(o3);
                    o3 = "createNestedClassId(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    o4 = api.O6.StandardNames$a.i0;
                    o5 = api.q7.ClassId.$allocate();
                    o6 = ((api.q7.ClassId) o1).h();
                    o7 = ((api.q7.ClassId) o1).h();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                    o4 = api.q7.FqNamesUtil$e.g(o4, o7);
                    i7 = 0;
                    o7 = null;
                    ((api.q7.ClassId) o5).$init(o6, o4, i7);
                    o4 = api.Q6.JavaToKotlinClassMap$a.$allocate();
                    o6 = api.java.util.Map$Entry.class;
                    o6 = ((api.Q6.JavaToKotlinClassMap) o0).g(o6);
                    ((api.Q6.JavaToKotlinClassMap$a) o4).$init(o6, o1, o5);
                    o16 = o4;
                    o1 = new api.Q6.JavaToKotlinClassMap$a[] {(api.Q6.JavaToKotlinClassMap$a) o9, (api.Q6.JavaToKotlinClassMap$a) o10, (api.Q6.JavaToKotlinClassMap$a) o11, (api.Q6.JavaToKotlinClassMap$a) o12, (api.Q6.JavaToKotlinClassMap$a) o13, (api.Q6.JavaToKotlinClassMap$a) o14, (api.Q6.JavaToKotlinClassMap$a) o15, (api.Q6.JavaToKotlinClassMap$a) o16};
                    o1 = api.n6.q.p(o1);
                    api.Q6.JavaToKotlinClassMap.q = o1;
                    o4 = api.java.lang.Object.class;
                    o5 = api.O6.StandardNames$a.b;
                    ((api.Q6.JavaToKotlinClassMap) o0).f(o4, o5);
                    o4 = api.java.lang.String.class;
                    o5 = api.O6.StandardNames$a.h;
                    ((api.Q6.JavaToKotlinClassMap) o0).f(o4, o5);
                    o4 = api.java.lang.CharSequence.class;
                    o5 = api.O6.StandardNames$a.g;
                    ((api.Q6.JavaToKotlinClassMap) o0).f(o4, o5);
                    o4 = api.java.lang.Throwable.class;
                    o5 = api.O6.StandardNames$a.u;
                    ((api.Q6.JavaToKotlinClassMap) o0).e(o4, o5);
                    o4 = api.java.lang.Cloneable.class;
                    o5 = api.O6.StandardNames$a.d;
                    ((api.Q6.JavaToKotlinClassMap) o0).f(o4, o5);
                    o4 = api.java.lang.Number.class;
                    o5 = api.O6.StandardNames$a.r;
                    ((api.Q6.JavaToKotlinClassMap) o0).f(o4, o5);
                    o4 = api.java.lang.Comparable.class;
                    o5 = api.O6.StandardNames$a.v;
                    ((api.Q6.JavaToKotlinClassMap) o0).e(o4, o5);
                    o4 = api.java.lang.Enum.class;
                    o5 = api.O6.StandardNames$a.s;
                    ((api.Q6.JavaToKotlinClassMap) o0).f(o4, o5);
                    o4 = api.java.lang.annotation.Annotation.class;
                    o5 = api.O6.StandardNames$a.G;
                    ((api.Q6.JavaToKotlinClassMap) o0).e(o4, o5);
                    o0 = ((api.java.util.List) o1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.Q6.JavaToKotlinClassMap$a.class);
                    o4 = api.Q6.JavaToKotlinClassMap.a;
                    ((api.Q6.JavaToKotlinClassMap) o4).d(o1);
                    block = 1; continue;
                case 3:
                    o0 = api.z7.JvmPrimitiveType.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i4 = i7;
                case 4:
                    if (i4 >= i1) { block = 6; continue; }
                case 5:
                    o5 = ((Object[]) o0)[i4];
                    o6 = api.Q6.JavaToKotlinClassMap.a;
                    o8 = ((api.z7.JvmPrimitiveType) o5).getWrapperFqName();
                    o8 = api.q7.ClassId.m(o8);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o2);
                    o5 = ((api.z7.JvmPrimitiveType) o5).getPrimitiveType();
                    o9 = "getPrimitiveType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o9);
                    o5 = api.O6.StandardNames.c(o5);
                    o5 = api.q7.ClassId.m(o5);
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o2);
                    ((api.Q6.JavaToKotlinClassMap) o6).a(o8, o5);
                    i4 = i4 + 1;
                    block = 4; continue;
                case 6:
                    o0 = api.O6.CompanionObjectMapping.a;
                    o0 = ((api.O6.CompanionObjectMapping) o0).a();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.q7.ClassId.class);
                    o4 = api.Q6.JavaToKotlinClassMap.a;
                    o5 = api.q7.FqName.$allocate();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "kotlin.jvm.internal.";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    o8 = ((api.q7.ClassId) o1).j();
                    o8 = ((api.q7.Name) o8).e();
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    o8 = "CompanionObject";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.q7.FqName) o5).$init(o6);
                    o5 = api.q7.ClassId.m(o5);
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o2);
                    o6 = api.q7.SpecialNames.d;
                    o1 = ((api.q7.ClassId) o1).d(o6);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    ((api.Q6.JavaToKotlinClassMap) o4).a(o5, o1);
                    block = 7; continue;
                case 9:
                    i0 = i7;
                case 10:
                    i1 = 23;
                    if (i0 >= i1) { block = 12; continue; }
                case 11:
                    o1 = api.Q6.JavaToKotlinClassMap.a;
                    o3 = api.q7.FqName.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "kotlin.jvm.functions.Function";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.q7.FqName) o3).$init(o4);
                    o3 = api.q7.ClassId.m(o3);
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o2);
                    o4 = api.O6.StandardNames.a(i0);
                    ((api.Q6.JavaToKotlinClassMap) o1).a(o3, o4);
                    o3 = api.q7.FqName.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = api.Q6.JavaToKotlinClassMap.c;
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.q7.FqName) o3).$init(o4);
                    o4 = api.Q6.JavaToKotlinClassMap.h;
                    ((api.Q6.JavaToKotlinClassMap) o1).c(o3, o4);
                    i0 = i0 + 1;
                    block = 10; continue;
                case 12:
                    i0 = 22;
                    if (i7 >= i0) { block = 14; continue; }
                case 13:
                    o0 = api.P6.FunctionTypeKind$c.e;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.P6.FunctionTypeKind) o0).b();
                    o2 = ((api.q7.FqName) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = 46;
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    o0 = ((api.P6.FunctionTypeKind) o0).a();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.Q6.JavaToKotlinClassMap.a;
                    o3 = api.q7.FqName.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(i7);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.q7.FqName) o3).$init(o0);
                    o0 = api.Q6.JavaToKotlinClassMap.h;
                    ((api.Q6.JavaToKotlinClassMap) o1).c(o3, o0);
                    i7 = i7 + 1;
                    block = 12; continue;
                case 14:
                    o0 = api.Q6.JavaToKotlinClassMap.a;
                    o1 = api.O6.StandardNames$a.c;
                    o1 = ((api.q7.FqNameUnsafe) o1).l();
                    o2 = "toSafe(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = api.java.lang.Void.class;
                    o2 = ((api.Q6.JavaToKotlinClassMap) o0).g(o2);
                    ((api.Q6.JavaToKotlinClassMap) o0).c(o1, o2);
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lq7/b;Lq7/b;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.Q6.JavaToKotlinClassMap) self).b(arg1, arg2);
        arg2 = ((api.q7.ClassId) arg2).b();
        o0 = "asSingleFqName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
        ((api.Q6.JavaToKotlinClassMap) self).c(arg2, arg1);
        return;
    }

    /** b(Lq7/b;Lq7/b;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Q6.JavaToKotlinClassMap.k;
        arg1 = ((api.q7.ClassId) arg1).b();
        arg1 = ((api.q7.FqName) arg1).j();
        o1 = "toUnsafe(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** c(Lq7/c;Lq7/b;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Q6.JavaToKotlinClassMap.l;
        arg1 = ((api.q7.FqName) arg1).j();
        o1 = "toUnsafe(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** d(LQ6/c$a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.Q6.JavaToKotlinClassMap$a) arg1).a();
        o1 = ((api.Q6.JavaToKotlinClassMap$a) arg1).b();
        arg1 = ((api.Q6.JavaToKotlinClassMap$a) arg1).c();
        ((api.Q6.JavaToKotlinClassMap) self).a(o0, o1);
        o2 = ((api.q7.ClassId) arg1).b();
        o3 = "asSingleFqName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        ((api.Q6.JavaToKotlinClassMap) self).c(o2, o0);
        o0 = api.Q6.JavaToKotlinClassMap.o;
        ((api.java.util.Map) o0).put(arg1, o1);
        o0 = api.Q6.JavaToKotlinClassMap.p;
        ((api.java.util.Map) o0).put(o1, arg1);
        o0 = ((api.q7.ClassId) o1).b();
        api.kotlin.jvm.internal.Intrinsics.e(o0, o3);
        o1 = ((api.q7.ClassId) arg1).b();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
        o2 = api.Q6.JavaToKotlinClassMap.m;
        arg1 = ((api.q7.ClassId) arg1).b();
        arg1 = ((api.q7.FqName) arg1).j();
        o3 = "toUnsafe(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o3);
        ((api.java.util.Map) o2).put(arg1, o0);
        arg1 = api.Q6.JavaToKotlinClassMap.n;
        o0 = ((api.q7.FqName) o0).j();
        api.kotlin.jvm.internal.Intrinsics.e(o0, o3);
        ((api.java.util.Map) arg1).put(o0, o1);
        return;
    }

    /** e(Ljava/lang/Class;Lq7/c;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = ((api.Q6.JavaToKotlinClassMap) self).g(arg1);
        arg2 = api.q7.ClassId.m(arg2);
        o0 = "topLevel(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
        ((api.Q6.JavaToKotlinClassMap) self).a(arg1, arg2);
        return;
    }

    /** f(Ljava/lang/Class;Lq7/d;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = ((api.q7.FqNameUnsafe) arg2).l();
        o0 = "toSafe(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
        ((api.Q6.JavaToKotlinClassMap) self).e(arg1, arg2);
        return;
    }

    /** g(Ljava/lang/Class;)Lq7/b; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                case 2:
                    o0 = ((api.java.lang.Class) arg1).getDeclaringClass();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.q7.FqName.$allocate();
                    arg1 = ((api.java.lang.Class) arg1).getCanonicalName();
                    ((api.q7.FqName) o0).$init(arg1);
                    arg1 = api.q7.ClassId.m(o0);
                    o0 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    block = 5; continue;
                case 4:
                    o0 = ((api.Q6.JavaToKotlinClassMap) self).g(o0);
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    arg1 = api.q7.Name.j(arg1);
                    arg1 = ((api.q7.ClassId) o0).d(arg1);
                    o0 = "createNestedClassId(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                case 5:
                    return arg1;
            }
        }
    }

    /** h()Lq7/c; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JavaToKotlinClassMap.g;
        return o0;
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JavaToKotlinClassMap.q;
        return o0;
    }

    /** j(Lq7/d;Ljava/lang/String;)Z */
    public static int j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.q7.FqNameUnsafe) arg1).b();
                    o0 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o0 = "";
                    arg1 = api.V7.o.O0(arg1, arg2, o0);
                    iA2 = ((api.java.lang.CharSequence) arg1).length();
                    i0 = 0;
                    o0 = null;
                    if (iA2 <= 0) { block = 5; continue; }
                case 1:
                    iA2 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 48;
                    iA2 = api.V7.o.J0(arg1, i2, i0, iA2, o1);
                    if (iA2 != 0) { block = 5; continue; }
                case 2:
                    arg1 = api.V7.o.m(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    iA2 = 23;
                    if (iA1 < iA2) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** k(Lq7/d;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.Q6.JavaToKotlinClassMap.m;
        iA1 = ((api.java.util.Map) o0).containsKey(arg1);
        return iA1;
    }

    /** l(Lq7/d;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.Q6.JavaToKotlinClassMap.n;
        iA1 = ((api.java.util.Map) o0).containsKey(arg1);
        return iA1;
    }

    /** m(Lq7/c;)Lq7/b; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.Q6.JavaToKotlinClassMap.k;
        arg1 = ((api.q7.FqName) arg1).j();
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.q7.ClassId.class);
        return arg1;
    }

    /** n(Lq7/d;)Lq7/b; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinFqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.Q6.JavaToKotlinClassMap.b;
                    i0 = ((api.Q6.JavaToKotlinClassMap) self).j(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.Q6.JavaToKotlinClassMap.f;
                    block = 9; continue;
                case 2:
                    o0 = api.Q6.JavaToKotlinClassMap.d;
                    i0 = ((api.Q6.JavaToKotlinClassMap) self).j(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.Q6.JavaToKotlinClassMap.f;
                    block = 9; continue;
                case 4:
                    o0 = api.Q6.JavaToKotlinClassMap.c;
                    i0 = ((api.Q6.JavaToKotlinClassMap) self).j(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.Q6.JavaToKotlinClassMap.h;
                    block = 9; continue;
                case 6:
                    o0 = api.Q6.JavaToKotlinClassMap.e;
                    i0 = ((api.Q6.JavaToKotlinClassMap) self).j(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.Q6.JavaToKotlinClassMap.h;
                    block = 9; continue;
                case 8:
                    o0 = api.Q6.JavaToKotlinClassMap.l;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.q7.ClassId.class);
                case 9:
                    return arg1;
            }
        }
    }

    /** o(Lq7/d;)Lq7/c; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JavaToKotlinClassMap.m;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.q7.FqName.class);
        return arg1;
    }

    /** p(Lq7/d;)Lq7/c; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JavaToKotlinClassMap.n;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.q7.FqName.class);
        return arg1;
    }
}
