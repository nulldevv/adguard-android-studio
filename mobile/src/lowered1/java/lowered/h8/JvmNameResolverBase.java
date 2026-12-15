package lowered.h8;

/** JvmNameResolverBase.kt (h8.g) */
public final class JvmNameResolverBase {
    /** Lh8/g$a; */
    public static Object d;
    public static String e;
    /** Ljava/util/List; */
    public static Object f;
    /** Ljava/util/Map; */
    public static Object g;
    /** [Ljava/lang/String; */
    public String[] a;
    /** Ljava/util/Set; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h8.JvmNameResolverBase$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.h8.JvmNameResolverBase$a) o0).$init(o1);
                    api.h8.JvmNameResolverBase.d = o0;
                    i0 = 107;
                    o1 = api.java.lang.Character.valueOf(i0);
                    i0 = 111;
                    o2 = api.java.lang.Character.valueOf(i0);
                    i0 = 116;
                    o3 = api.java.lang.Character.valueOf(i0);
                    i0 = 108;
                    o4 = api.java.lang.Character.valueOf(i0);
                    i0 = 105;
                    o5 = api.java.lang.Character.valueOf(i0);
                    i0 = 110;
                    o6 = api.java.lang.Character.valueOf(i0);
                    o0 = new api.java.lang.Character[] {(api.java.lang.Character) o1, (api.java.lang.Character) o2, (api.java.lang.Character) o3, (api.java.lang.Character) o4, (api.java.lang.Character) o5, (api.java.lang.Character) o6};
                    o1 = api.f7.q.p(o0);
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = "";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    api.h8.JvmNameResolverBase.e = o0;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Any";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o3 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Nothing";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o4 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Unit";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o5 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Throwable";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o6 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Number";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o7 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Byte";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o8 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Double";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o9 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Float";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o10 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Int";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o11 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Long";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o12 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Short";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o13 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Boolean";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o14 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Char";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o15 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/CharSequence";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o16 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/String";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o17 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Comparable";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o18 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Enum";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o19 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Array";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o20 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/ByteArray";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o21 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/DoubleArray";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o22 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/FloatArray";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o23 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/IntArray";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o24 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/LongArray";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o25 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/ShortArray";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o26 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/BooleanArray";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o27 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/CharArray";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o28 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Cloneable";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o29 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/Annotation";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o30 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/Iterable";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o31 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/MutableIterable";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o32 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/Collection";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o33 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/MutableCollection";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o34 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/List";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o35 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/MutableList";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o36 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/Set";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o37 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/MutableSet";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o38 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/Map";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o39 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/MutableMap";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o40 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/Map.Entry";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o41 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/MutableMap.MutableEntry";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o42 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/Iterator";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o43 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/MutableIterator";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o44 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/collections/ListIterator";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o45 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "/collections/MutableListIterator";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o46 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22, (api.java.lang.String) o23, (api.java.lang.String) o24, (api.java.lang.String) o25, (api.java.lang.String) o26, (api.java.lang.String) o27, (api.java.lang.String) o28, (api.java.lang.String) o29, (api.java.lang.String) o30, (api.java.lang.String) o31, (api.java.lang.String) o32, (api.java.lang.String) o33, (api.java.lang.String) o34, (api.java.lang.String) o35, (api.java.lang.String) o36, (api.java.lang.String) o37, (api.java.lang.String) o38, (api.java.lang.String) o39, (api.java.lang.String) o40, (api.java.lang.String) o41, (api.java.lang.String) o42, (api.java.lang.String) o43, (api.java.lang.String) o44, (api.java.lang.String) o45, (api.java.lang.String) o46};
                    o0 = api.f7.q.p(o0);
                    api.h8.JvmNameResolverBase.f = o0;
                    o0 = api.f7.q.g1(o0);
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.f7.IndexedValue.class);
                    o3 = ((api.f7.IndexedValue) o1).d();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i1 = ((api.f7.IndexedValue) o1).c();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    api.h8.JvmNameResolverBase.g = o2;
                    return;
            }
        }
    }

    /** <init>([Ljava/lang/String;Ljava/util/Set;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "strings";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "localNameIndices";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "records";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h8.JvmNameResolverBase) self).a = arg1;
        ((api.h8.JvmNameResolverBase) self).b = arg2;
        ((api.h8.JvmNameResolverBase) self).c = arg3;
        return;
    }

    /** a(I)Ljava/lang/String; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.h8.JvmNameResolverBase) self).getString(arg1);
        return oA1;
    }

    /** b(I)Z */
    public static int b(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.h8.JvmNameResolverBase) self).b;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        arg1 = ((api.java.util.Set) o0).contains(oA1);
        return arg1;
    }

    /** getString(I)Ljava/lang/String; */
    public static Object getString(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h8.JvmNameResolverBase) self).c;
                    o0 = ((api.java.util.List) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.g8.JvmProtoBuf$e$c.class);
                    i1 = ((api.g8.JvmProtoBuf$e$c) o0).P();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.g8.JvmProtoBuf$e$c) o0).I();
                    block = 7; continue;
                case 2:
                    i1 = ((api.g8.JvmProtoBuf$e$c) o0).N();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = api.h8.JvmNameResolverBase.f;
                    i2 = ((api.java.util.List) o1).size();
                    i3 = ((api.g8.JvmProtoBuf$e$c) o0).E();
                    if (i3 < 0) { block = 6; continue; }
                case 4:
                    if (i3 >= i2) { block = 6; continue; }
                case 5:
                    arg1 = ((api.g8.JvmProtoBuf$e$c) o0).E();
                    oA1 = ((api.java.util.List) o1).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
                    block = 7; continue;
                case 6:
                    o1 = ((api.h8.JvmNameResolverBase) self).a;
                    oA1 = ((Object[]) o1)[arg1];
                case 7:
                    i1 = ((api.g8.JvmProtoBuf$e$c) o0).K();
                    o2 = "substring(...)";
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i5 = 2;
                    if (i1 < i5) { block = 12; continue; }
                case 8:
                    o1 = ((api.g8.JvmProtoBuf$e$c) o0).L();
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o6 = ((api.java.util.List) o1).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    o1 = ((api.java.util.List) o1).get(i4);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    i7 = ((api.java.lang.Integer) o6).intValue();
                    if (i7 < 0) { block = 12; continue; }
                case 9:
                    i7 = ((api.java.lang.Integer) o6).intValue();
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i8 = ((api.java.lang.Integer) o1).intValue();
                    if (i7 > i8) { block = 12; continue; }
                case 10:
                    i7 = ((api.java.lang.Integer) o1).intValue();
                    i8 = ((api.java.lang.String) oA1).length();
                    if (i7 > i8) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    oA1 = ((api.java.lang.String) oA1).substring(i6, i1);
                    api.kotlin.jvm.internal.Intrinsics.f(oA1, o2);
                case 12:
                    o6 = oA1;
                    arg1 = ((api.g8.JvmProtoBuf$e$c) o0).G();
                    if (arg1 < i5) { block = 14; continue; }
                case 13:
                    oA1 = ((api.g8.JvmProtoBuf$e$c) o0).H();
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    o1 = ((api.java.util.List) oA1).get(i3);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    oA1 = ((api.java.util.List) oA1).get(i4);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i7 = (char) i1;
                    arg1 = ((api.java.lang.Integer) oA1).intValue();
                    i8 = (char) arg1;
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o6 = api.N8.o.D(o6, i7, i8, i9, i10, o11);
                case 14:
                    o7 = o6;
                    oA1 = ((api.g8.JvmProtoBuf$e$c) o0).D();
                    if (oA1 != null) { block = 16; continue; }
                case 15:
                    oA1 = api.g8.JvmProtoBuf$e$c$c.NONE;
                case 16:
                    o0 = api.h8.JvmNameResolverBase$b.a;
                    arg1 = ((api.java.lang.Enum) oA1).ordinal();
                    arg1 = ((int[]) o0)[arg1];
                    if (arg1 == i5) { block = 22; continue; }
                case 17:
                    i0 = 3;
                    if (arg1 == i0) { block = 19; continue; }
                case 18:
                    block = 23; continue;
                case 19:
                    arg1 = ((api.java.lang.String) o7).length();
                    if (arg1 < i5) { block = 21; continue; }
                case 20:
                    api.kotlin.jvm.internal.Intrinsics.d(o7);
                    arg1 = ((api.java.lang.String) o7).length();
                    arg1 = arg1 - i4;
                    o7 = ((api.java.lang.String) o7).substring(i4, arg1);
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o2);
                case 21:
                    o8 = o7;
                    api.kotlin.jvm.internal.Intrinsics.d(o8);
                    i12 = 4;
                    i13 = 0;
                    o13 = null;
                    i9 = 36;
                    i10 = 46;
                    i11 = 0;
                    o11 = null;
                    o7 = api.N8.o.D(o8, i9, i10, i11, i12, o13);
                    block = 23; continue;
                case 22:
                    api.kotlin.jvm.internal.Intrinsics.d(o7);
                    i11 = 4;
                    i12 = 0;
                    o12 = null;
                    i8 = 36;
                    i9 = 46;
                    i10 = 0;
                    o10 = null;
                    o7 = api.N8.o.D(o7, i8, i9, i10, i11, o12);
                case 23:
                    api.kotlin.jvm.internal.Intrinsics.d(o7);
                    return o7;
            }
        }
    }
}
