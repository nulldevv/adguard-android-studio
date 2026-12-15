package lowered.a7;

/** SpecialGenericSignatures.kt (a7.I) */
public final class SpecialGenericSignatures {
    /** La7/I$a; */
    public static Object a;
    /** Ljava/util/List; */
    public static Object b;
    /** Ljava/util/List; */
    public static Object c;
    /** Ljava/util/List; */
    public static Object d;
    /** Ljava/util/Map; */
    public static Object e;
    /** Ljava/util/Map; */
    public static Object f;
    /** Ljava/util/Set; */
    public static Object g;
    /** Ljava/util/Set; */
    public static Object h;
    /** La7/I$a$a; */
    public static Object i;
    /** Ljava/util/Map; */
    public static Object j;
    /** Ljava/util/Map; */
    public static Object k;
    /** Ljava/util/Set; */
    public static Object l;
    /** Ljava/util/List; */
    public static Object m;
    /** Ljava/util/Map; */
    public static Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a7.SpecialGenericSignatures$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.a7.SpecialGenericSignatures$a) o0).$init(o1);
                    api.a7.SpecialGenericSignatures.a = o0;
                    o0 = "removeAll";
                    o1 = "retainAll";
                    o2 = "containsAll";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
                    o0 = api.n6.V.i(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    o4 = "getDesc(...)";
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o5 = api.a7.SpecialGenericSignatures.a;
                    o6 = api.z7.JvmPrimitiveType.BOOLEAN;
                    o6 = ((api.z7.JvmPrimitiveType) o6).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o4);
                    o4 = "java/util/Collection";
                    o7 = "Ljava/util/Collection;";
                    o3 = api.a7.SpecialGenericSignatures$a.a(o5, o4, o3, o7, o6);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    api.a7.SpecialGenericSignatures.b = o1;
                    o0 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.a7.SpecialGenericSignatures$a$a.class);
                    o3 = ((api.a7.SpecialGenericSignatures$a$a) o3).d();
                    ((api.java.util.Collection) o0).add(o3);
                    block = 4; continue;
                case 6:
                    api.a7.SpecialGenericSignatures.c = o0;
                    o0 = api.a7.SpecialGenericSignatures.b;
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.a7.SpecialGenericSignatures$a$a.class);
                    o3 = ((api.a7.SpecialGenericSignatures$a$a) o3).c();
                    o3 = ((api.q7.Name) o3).e();
                    ((api.java.util.Collection) o1).add(o3);
                    block = 7; continue;
                case 9:
                    api.a7.SpecialGenericSignatures.d = o1;
                    o0 = api.j7.SignatureBuildingComponents.a;
                    o1 = api.a7.SpecialGenericSignatures.a;
                    o3 = "Collection";
                    o5 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o6 = api.z7.JvmPrimitiveType.BOOLEAN;
                    o7 = ((api.z7.JvmPrimitiveType) o6).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    o8 = "contains";
                    o9 = "Ljava/lang/Object;";
                    o5 = api.a7.SpecialGenericSignatures$a.a(o1, o5, o8, o9, o7);
                    o7 = api.a7.SpecialGenericSignatures$c.FALSE;
                    o10 = api.m6.Tuples$t.a(o5, o7);
                    o3 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o5 = ((api.z7.JvmPrimitiveType) o6).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o4);
                    o8 = "remove";
                    o3 = api.a7.SpecialGenericSignatures$a.a(o1, o3, o8, o9, o5);
                    o11 = api.m6.Tuples$t.a(o3, o7);
                    o3 = "Map";
                    o5 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o12 = ((api.z7.JvmPrimitiveType) o6).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o12, o4);
                    o13 = "containsKey";
                    o5 = api.a7.SpecialGenericSignatures$a.a(o1, o5, o13, o9, o12);
                    o12 = api.m6.Tuples$t.a(o5, o7);
                    o5 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o13 = ((api.z7.JvmPrimitiveType) o6).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o13, o4);
                    o14 = "containsValue";
                    o5 = api.a7.SpecialGenericSignatures$a.a(o1, o5, o14, o9, o13);
                    o13 = api.m6.Tuples$t.a(o5, o7);
                    o5 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o6 = ((api.z7.JvmPrimitiveType) o6).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o4);
                    o14 = "Ljava/lang/Object;Ljava/lang/Object;";
                    o5 = api.a7.SpecialGenericSignatures$a.a(o1, o5, o8, o14, o6);
                    o5 = api.m6.Tuples$t.a(o5, o7);
                    o6 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o7 = "getOrDefault";
                    o6 = api.a7.SpecialGenericSignatures$a.a(o1, o6, o7, o14, o9);
                    o7 = api.a7.SpecialGenericSignatures$c.MAP_GET_OR_DEFAULT;
                    o15 = api.m6.Tuples$t.a(o6, o7);
                    o6 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o7 = "get";
                    o6 = api.a7.SpecialGenericSignatures$a.a(o1, o6, o7, o9, o9);
                    o14 = api.a7.SpecialGenericSignatures$c.NULL;
                    o16 = api.m6.Tuples$t.a(o6, o14);
                    o3 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o3 = api.a7.SpecialGenericSignatures$a.a(o1, o3, o8, o9, o9);
                    o17 = api.m6.Tuples$t.a(o3, o14);
                    o3 = "List";
                    o6 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o14 = api.z7.JvmPrimitiveType.INT;
                    o2 = ((api.z7.JvmPrimitiveType) o14).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o4);
                    o20 = o7;
                    o7 = "indexOf";
                    o2 = api.a7.SpecialGenericSignatures$a.a(o1, o6, o7, o9, o2);
                    o6 = api.a7.SpecialGenericSignatures$c.INDEX;
                    o18 = api.m6.Tuples$t.a(o2, o6);
                    o0 = ((api.j7.SignatureBuildingComponents) o0).i(o3);
                    o2 = ((api.z7.JvmPrimitiveType) o14).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o4);
                    o3 = "lastIndexOf";
                    o0 = api.a7.SpecialGenericSignatures$a.a(o1, o0, o3, o9, o2);
                    o19 = api.m6.Tuples$t.a(o0, o6);
                    o14 = o5;
                    o0 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o10, (api.m6.Tuples$n) o11, (api.m6.Tuples$n) o12, (api.m6.Tuples$n) o13, (api.m6.Tuples$n) o14, (api.m6.Tuples$n) o15, (api.m6.Tuples$n) o16, (api.m6.Tuples$n) o17, (api.m6.Tuples$n) o18, (api.m6.Tuples$n) o19};
                    o0 = api.n6.L.k(o0);
                    api.a7.SpecialGenericSignatures.e = o0;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.a7.SpecialGenericSignatures$a$a.class);
                    o3 = ((api.a7.SpecialGenericSignatures$a$a) o3).d();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 10; continue;
                case 12:
                    api.a7.SpecialGenericSignatures.f = o1;
                    o0 = api.a7.SpecialGenericSignatures.e;
                    o0 = ((api.java.util.Map) o0).keySet();
                    o1 = api.a7.SpecialGenericSignatures.b;
                    o0 = api.n6.V.l(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o2 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.a7.SpecialGenericSignatures$a$a.class);
                    o3 = ((api.a7.SpecialGenericSignatures$a$a) o3).c();
                    ((api.java.util.Collection) o1).add(o3);
                    block = 13; continue;
                case 15:
                    o1 = api.n6.q.d1(o1);
                    api.a7.SpecialGenericSignatures.g = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.a7.SpecialGenericSignatures$a$a.class);
                    o2 = ((api.a7.SpecialGenericSignatures$a$a) o2).d();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 16; continue;
                case 18:
                    o0 = api.n6.q.d1(o1);
                    api.a7.SpecialGenericSignatures.h = o0;
                    o0 = api.a7.SpecialGenericSignatures.a;
                    o1 = api.z7.JvmPrimitiveType.INT;
                    o2 = ((api.z7.JvmPrimitiveType) o1).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o4);
                    o3 = "java/util/List";
                    o5 = "removeAt";
                    o2 = api.a7.SpecialGenericSignatures$a.a(o0, o3, o5, o2, o9);
                    api.a7.SpecialGenericSignatures.i = o2;
                    o3 = api.j7.SignatureBuildingComponents.a;
                    o5 = "Number";
                    o6 = ((api.j7.SignatureBuildingComponents) o3).h(o5);
                    o7 = api.z7.JvmPrimitiveType.BYTE;
                    o7 = ((api.z7.JvmPrimitiveType) o7).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    o9 = "toByte";
                    o10 = "";
                    o6 = api.a7.SpecialGenericSignatures$a.a(o0, o6, o9, o10, o7);
                    o7 = "byteValue";
                    o7 = api.q7.Name.j(o7);
                    o11 = api.m6.Tuples$t.a(o6, o7);
                    o6 = ((api.j7.SignatureBuildingComponents) o3).h(o5);
                    o7 = api.z7.JvmPrimitiveType.SHORT;
                    o7 = ((api.z7.JvmPrimitiveType) o7).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    o9 = "toShort";
                    o6 = api.a7.SpecialGenericSignatures$a.a(o0, o6, o9, o10, o7);
                    o7 = "shortValue";
                    o7 = api.q7.Name.j(o7);
                    o12 = api.m6.Tuples$t.a(o6, o7);
                    o6 = ((api.j7.SignatureBuildingComponents) o3).h(o5);
                    o7 = ((api.z7.JvmPrimitiveType) o1).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    o9 = "toInt";
                    o6 = api.a7.SpecialGenericSignatures$a.a(o0, o6, o9, o10, o7);
                    o7 = "intValue";
                    o7 = api.q7.Name.j(o7);
                    o13 = api.m6.Tuples$t.a(o6, o7);
                    o6 = ((api.j7.SignatureBuildingComponents) o3).h(o5);
                    o7 = api.z7.JvmPrimitiveType.LONG;
                    o7 = ((api.z7.JvmPrimitiveType) o7).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    o9 = "toLong";
                    o6 = api.a7.SpecialGenericSignatures$a.a(o0, o6, o9, o10, o7);
                    o7 = "longValue";
                    o7 = api.q7.Name.j(o7);
                    o14 = api.m6.Tuples$t.a(o6, o7);
                    o6 = ((api.j7.SignatureBuildingComponents) o3).h(o5);
                    o7 = api.z7.JvmPrimitiveType.FLOAT;
                    o7 = ((api.z7.JvmPrimitiveType) o7).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    o9 = "toFloat";
                    o6 = api.a7.SpecialGenericSignatures$a.a(o0, o6, o9, o10, o7);
                    o7 = "floatValue";
                    o7 = api.q7.Name.j(o7);
                    o15 = api.m6.Tuples$t.a(o6, o7);
                    o5 = ((api.j7.SignatureBuildingComponents) o3).h(o5);
                    o6 = api.z7.JvmPrimitiveType.DOUBLE;
                    o6 = ((api.z7.JvmPrimitiveType) o6).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o4);
                    o7 = "toDouble";
                    o5 = api.a7.SpecialGenericSignatures$a.a(o0, o5, o7, o10, o6);
                    o6 = "doubleValue";
                    o6 = api.q7.Name.j(o6);
                    o16 = api.m6.Tuples$t.a(o5, o6);
                    o5 = api.q7.Name.j(o8);
                    o17 = api.m6.Tuples$t.a(o2, o5);
                    o2 = "CharSequence";
                    o2 = ((api.j7.SignatureBuildingComponents) o3).h(o2);
                    o1 = ((api.z7.JvmPrimitiveType) o1).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    o3 = api.z7.JvmPrimitiveType.CHAR;
                    o3 = ((api.z7.JvmPrimitiveType) o3).getDesc();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o4 = o20;
                    o0 = api.a7.SpecialGenericSignatures$a.a(o0, o2, o4, o1, o3);
                    o1 = "charAt";
                    o1 = api.q7.Name.j(o1);
                    o18 = api.m6.Tuples$t.a(o0, o1);
                    o0 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o11, (api.m6.Tuples$n) o12, (api.m6.Tuples$n) o13, (api.m6.Tuples$n) o14, (api.m6.Tuples$n) o15, (api.m6.Tuples$n) o16, (api.m6.Tuples$n) o17, (api.m6.Tuples$n) o18};
                    o0 = api.n6.L.k(o0);
                    api.a7.SpecialGenericSignatures.j = o0;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 19:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.a7.SpecialGenericSignatures$a$a.class);
                    o3 = ((api.a7.SpecialGenericSignatures$a$a) o3).d();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 19; continue;
                case 21:
                    api.a7.SpecialGenericSignatures.k = o1;
                    o0 = api.a7.SpecialGenericSignatures.j;
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 22:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.a7.SpecialGenericSignatures$a$a.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o6 = o2;
                    o6 = bridge.Runtime.cast(o6, api.q7.Name.class);
                    i9 = 13;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = api.a7.SpecialGenericSignatures$a$a.b(o4, o5, o6, o7, o8, i9, o10);
                    o2 = ((api.a7.SpecialGenericSignatures$a$a) o2).d();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 22; continue;
                case 24:
                    api.a7.SpecialGenericSignatures.l = o1;
                    o0 = api.a7.SpecialGenericSignatures.j;
                    o0 = ((api.java.util.Map) o0).keySet();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 25:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 27; continue; }
                case 26:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.a7.SpecialGenericSignatures$a$a.class);
                    o2 = ((api.a7.SpecialGenericSignatures$a$a) o2).c();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 25; continue;
                case 27:
                    api.a7.SpecialGenericSignatures.m = o1;
                    o0 = api.a7.SpecialGenericSignatures.j;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 28:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 30; continue; }
                case 29:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = api.m6.Tuples$n.$allocate();
                    o4 = ((api.java.util.Map$Entry) o2).getKey();
                    o4 = bridge.Runtime.cast(o4, api.a7.SpecialGenericSignatures$a$a.class);
                    o4 = ((api.a7.SpecialGenericSignatures$a$a) o4).c();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.m6.Tuples$n) o3).$init(o4, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 28; continue;
                case 30:
                    i2 = 10;
                    i0 = api.n6.q.x(o1, i2);
                    i0 = api.n6.L.d(i0);
                    i2 = 16;
                    i0 = api.H6.l.c(i0, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 31:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 33; continue; }
                case 32:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.m6.Tuples$n.class);
                    o3 = ((api.m6.Tuples$n) o1).d();
                    o3 = bridge.Runtime.cast(o3, api.q7.Name.class);
                    o1 = ((api.m6.Tuples$n) o1).c();
                    o1 = bridge.Runtime.cast(o1, api.q7.Name.class);
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 31; continue;
                case 33:
                    api.a7.SpecialGenericSignatures.n = o2;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.a7.SpecialGenericSignatures.c;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.a7.SpecialGenericSignatures.g;
        return o0;
    }

    /** c()Ljava/util/Set; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.a7.SpecialGenericSignatures.h;
        return o0;
    }

    /** d()Ljava/util/Map; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.a7.SpecialGenericSignatures.n;
        return o0;
    }

    /** e()Ljava/util/List; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.a7.SpecialGenericSignatures.m;
        return o0;
    }

    /** f()La7/I$a$a; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.a7.SpecialGenericSignatures.i;
        return o0;
    }

    /** g()Ljava/util/Map; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.a7.SpecialGenericSignatures.f;
        return o0;
    }

    /** h()Ljava/util/Map; */
    public static Object h() throws Throwable {
        Object o0 = null;
        o0 = api.a7.SpecialGenericSignatures.k;
        return o0;
    }
}
