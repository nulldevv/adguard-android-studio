package lowered.Q6;

/** JvmBuiltInsSignatures.kt (Q6.l) */
public final class JvmBuiltInsSignatures {
    /** LQ6/l; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object b;
    /** Ljava/util/Set; */
    public static Object c;
    /** Ljava/util/Set; */
    public static Object d;
    /** Ljava/util/Set; */
    public static Object e;
    /** Ljava/util/Set; */
    public static Object f;
    /** Ljava/util/Set; */
    public static Object g;
    /** Ljava/util/Set; */
    public static Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null;
        int i2 = 0, i3 = 0;
        o0 = api.Q6.JvmBuiltInsSignatures.$allocate();
        ((api.Q6.JvmBuiltInsSignatures) o0).$init();
        api.Q6.JvmBuiltInsSignatures.a = o0;
        o1 = api.j7.SignatureBuildingComponents.a;
        o2 = "toArray()[Ljava/lang/Object;";
        o3 = "toArray([Ljava/lang/Object;)[Ljava/lang/Object;";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3};
        o3 = "Collection";
        o2 = ((api.j7.SignatureBuildingComponents) o1).f(o3, o2);
        o4 = "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;";
        o2 = api.n6.V.m(o2, o4);
        api.Q6.JvmBuiltInsSignatures.b = o2;
        o2 = ((api.Q6.JvmBuiltInsSignatures) o0).b();
        o4 = "sort(Ljava/util/Comparator;)V";
        o5 = "reversed()Ljava/util/List;";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o5};
        o5 = "List";
        o4 = ((api.j7.SignatureBuildingComponents) o1).f(o5, o4);
        o2 = api.n6.V.l(o2, o4);
        o52 = "lines()Ljava/util/stream/Stream;";
        o53 = "repeat(I)Ljava/lang/String;";
        o6 = "codePointAt(I)I";
        o7 = "codePointBefore(I)I";
        o8 = "codePointCount(II)I";
        o9 = "compareToIgnoreCase(Ljava/lang/String;)I";
        o10 = "concat(Ljava/lang/String;)Ljava/lang/String;";
        o11 = "contains(Ljava/lang/CharSequence;)Z";
        o12 = "contentEquals(Ljava/lang/CharSequence;)Z";
        o13 = "contentEquals(Ljava/lang/StringBuffer;)Z";
        o14 = "endsWith(Ljava/lang/String;)Z";
        o15 = "equalsIgnoreCase(Ljava/lang/String;)Z";
        o16 = "getBytes()[B";
        o17 = "getBytes(II[BI)V";
        o18 = "getBytes(Ljava/lang/String;)[B";
        o19 = "getBytes(Ljava/nio/charset/Charset;)[B";
        o20 = "getChars(II[CI)V";
        o21 = "indexOf(I)I";
        o22 = "indexOf(II)I";
        o23 = "indexOf(Ljava/lang/String;)I";
        o24 = "indexOf(Ljava/lang/String;I)I";
        o25 = "intern()Ljava/lang/String;";
        o26 = "isEmpty()Z";
        o27 = "lastIndexOf(I)I";
        o28 = "lastIndexOf(II)I";
        o29 = "lastIndexOf(Ljava/lang/String;)I";
        o30 = "lastIndexOf(Ljava/lang/String;I)I";
        o31 = "matches(Ljava/lang/String;)Z";
        o32 = "offsetByCodePoints(II)I";
        o33 = "regionMatches(ILjava/lang/String;II)Z";
        o34 = "regionMatches(ZILjava/lang/String;II)Z";
        o35 = "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;";
        o36 = "replace(CC)Ljava/lang/String;";
        o37 = "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;";
        o38 = "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;";
        o39 = "split(Ljava/lang/String;I)[Ljava/lang/String;";
        o40 = "split(Ljava/lang/String;)[Ljava/lang/String;";
        o41 = "startsWith(Ljava/lang/String;I)Z";
        o42 = "startsWith(Ljava/lang/String;)Z";
        o43 = "substring(II)Ljava/lang/String;";
        o44 = "substring(I)Ljava/lang/String;";
        o45 = "toCharArray()[C";
        o46 = "toLowerCase()Ljava/lang/String;";
        o47 = "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;";
        o48 = "toUpperCase()Ljava/lang/String;";
        o49 = "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;";
        o50 = "trim()Ljava/lang/String;";
        o51 = "isBlank()Z";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22, (api.java.lang.String) o23, (api.java.lang.String) o24, (api.java.lang.String) o25, (api.java.lang.String) o26, (api.java.lang.String) o27, (api.java.lang.String) o28, (api.java.lang.String) o29, (api.java.lang.String) o30, (api.java.lang.String) o31, (api.java.lang.String) o32, (api.java.lang.String) o33, (api.java.lang.String) o34, (api.java.lang.String) o35, (api.java.lang.String) o36, (api.java.lang.String) o37, (api.java.lang.String) o38, (api.java.lang.String) o39, (api.java.lang.String) o40, (api.java.lang.String) o41, (api.java.lang.String) o42, (api.java.lang.String) o43, (api.java.lang.String) o44, (api.java.lang.String) o45, (api.java.lang.String) o46, (api.java.lang.String) o47, (api.java.lang.String) o48, (api.java.lang.String) o49, (api.java.lang.String) o50, (api.java.lang.String) o51, (api.java.lang.String) o52, (api.java.lang.String) o53};
        o6 = "String";
        o4 = ((api.j7.SignatureBuildingComponents) o1).e(o6, o4);
        o2 = api.n6.V.l(o2, o4);
        o4 = "isInfinite()Z";
        o7 = "isNaN()Z";
        o8 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o7};
        o9 = "Double";
        o8 = ((api.j7.SignatureBuildingComponents) o1).e(o9, o8);
        o2 = api.n6.V.l(o2, o8);
        o4 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o7};
        o7 = "Float";
        o4 = ((api.j7.SignatureBuildingComponents) o1).e(o7, o4);
        o2 = api.n6.V.l(o2, o4);
        o4 = "getDeclaringClass()Ljava/lang/Class;";
        o8 = "finalize()V";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o8};
        o8 = "Enum";
        o4 = ((api.j7.SignatureBuildingComponents) o1).e(o8, o4);
        o2 = api.n6.V.l(o2, o4);
        o4 = "isEmpty()Z";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o4};
        o8 = "CharSequence";
        o4 = ((api.j7.SignatureBuildingComponents) o1).e(o8, o4);
        o2 = api.n6.V.l(o2, o4);
        api.Q6.JvmBuiltInsSignatures.c = o2;
        o2 = "getFirst()Ljava/lang/Object;";
        o4 = "getLast()Ljava/lang/Object;";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o4};
        o2 = ((api.j7.SignatureBuildingComponents) o1).f(o5, o2);
        api.Q6.JvmBuiltInsSignatures.d = o2;
        o2 = "codePoints()Ljava/util/stream/IntStream;";
        o4 = "chars()Ljava/util/stream/IntStream;";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o4};
        o2 = ((api.j7.SignatureBuildingComponents) o1).e(o8, o2);
        o4 = "forEachRemaining(Ljava/util/function/Consumer;)V";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o4};
        o8 = "Iterator";
        o4 = ((api.j7.SignatureBuildingComponents) o1).f(o8, o4);
        o2 = api.n6.V.l(o2, o4);
        o4 = "forEach(Ljava/util/function/Consumer;)V";
        o8 = "spliterator()Ljava/util/Spliterator;";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o8};
        o9 = "Iterable";
        o4 = ((api.j7.SignatureBuildingComponents) o1).e(o9, o4);
        o2 = api.n6.V.l(o2, o4);
        o17 = "getSuppressed()[Ljava/lang/Throwable;";
        o18 = "addSuppressed(Ljava/lang/Throwable;)V";
        o9 = "setStackTrace([Ljava/lang/StackTraceElement;)V";
        o10 = "fillInStackTrace()Ljava/lang/Throwable;";
        o11 = "getLocalizedMessage()Ljava/lang/String;";
        o12 = "printStackTrace()V";
        o13 = "printStackTrace(Ljava/io/PrintStream;)V";
        o14 = "printStackTrace(Ljava/io/PrintWriter;)V";
        o15 = "getStackTrace()[Ljava/lang/StackTraceElement;";
        o16 = "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18};
        o9 = "Throwable";
        o4 = ((api.j7.SignatureBuildingComponents) o1).e(o9, o4);
        o2 = api.n6.V.l(o2, o4);
        o4 = "parallelStream()Ljava/util/stream/Stream;";
        o10 = "stream()Ljava/util/stream/Stream;";
        o11 = "removeIf(Ljava/util/function/Predicate;)Z";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o8, (api.java.lang.String) o4, (api.java.lang.String) o10, (api.java.lang.String) o11};
        o4 = ((api.j7.SignatureBuildingComponents) o1).f(o3, o4);
        o2 = api.n6.V.l(o2, o4);
        o4 = "removeFirst()Ljava/lang/Object;";
        o8 = "removeLast()Ljava/lang/Object;";
        o10 = "replaceAll(Ljava/util/function/UnaryOperator;)V";
        o12 = "addFirst(Ljava/lang/Object;)V";
        o13 = "addLast(Ljava/lang/Object;)V";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o10, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o4, (api.java.lang.String) o8};
        o4 = ((api.j7.SignatureBuildingComponents) o1).f(o5, o4);
        o2 = api.n6.V.l(o2, o4);
        o20 = "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;";
        o21 = "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;";
        o12 = "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;";
        o13 = "forEach(Ljava/util/function/BiConsumer;)V";
        o14 = "replaceAll(Ljava/util/function/BiFunction;)V";
        o15 = "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;";
        o16 = "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;";
        o17 = "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;";
        o18 = "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z";
        o19 = "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21};
        o8 = "Map";
        o4 = ((api.j7.SignatureBuildingComponents) o1).f(o8, o4);
        o2 = api.n6.V.l(o2, o4);
        api.Q6.JvmBuiltInsSignatures.e = o2;
        o2 = new api.java.lang.String[] {(api.java.lang.String) o11};
        o2 = ((api.j7.SignatureBuildingComponents) o1).f(o3, o2);
        o14 = "removeFirst()Ljava/lang/Object;";
        o15 = "removeLast()Ljava/lang/Object;";
        o10 = "replaceAll(Ljava/util/function/UnaryOperator;)V";
        o11 = "sort(Ljava/util/Comparator;)V";
        o12 = "addFirst(Ljava/lang/Object;)V";
        o13 = "addLast(Ljava/lang/Object;)V";
        o3 = new api.java.lang.String[] {(api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15};
        o3 = ((api.j7.SignatureBuildingComponents) o1).f(o5, o3);
        o2 = api.n6.V.l(o2, o3);
        o17 = "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;";
        o18 = "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z";
        o10 = "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;";
        o11 = "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;";
        o12 = "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;";
        o13 = "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;";
        o14 = "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;";
        o15 = "remove(Ljava/lang/Object;Ljava/lang/Object;)Z";
        o16 = "replaceAll(Ljava/util/function/BiFunction;)V";
        o3 = new api.java.lang.String[] {(api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18};
        o3 = ((api.j7.SignatureBuildingComponents) o1).f(o8, o3);
        o2 = api.n6.V.l(o2, o3);
        api.Q6.JvmBuiltInsSignatures.f = o2;
        o0 = ((api.Q6.JvmBuiltInsSignatures) o0).a();
        o2 = "D";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2};
        o2 = ((api.j7.SignatureBuildingComponents) o1).b(o2);
        i3 = java.lang.reflect.Array.getLength(o2);
        o2 = api.java.util.Arrays.copyOf$2(o2, i3);
        o2 = bridge.Runtime.cast(o2, api.java.lang.String[].class);
        o2 = ((api.j7.SignatureBuildingComponents) o1).e(o7, o2);
        o0 = api.n6.V.l(o0, o2);
        o19 = "Ljava/lang/StringBuffer;";
        o20 = "Ljava/lang/StringBuilder;";
        o10 = "[C";
        o11 = "[CII";
        o12 = "[III";
        o13 = "[BIILjava/lang/String;";
        o14 = "[BIILjava/nio/charset/Charset;";
        o15 = "[BLjava/lang/String;";
        o16 = "[BLjava/nio/charset/Charset;";
        o17 = "[BII";
        o18 = "[B";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20};
        o2 = ((api.j7.SignatureBuildingComponents) o1).b(o2);
        i3 = java.lang.reflect.Array.getLength(o2);
        o2 = api.java.util.Arrays.copyOf$2(o2, i3);
        o2 = bridge.Runtime.cast(o2, api.java.lang.String[].class);
        o2 = ((api.j7.SignatureBuildingComponents) o1).e(o6, o2);
        o0 = api.n6.V.l(o0, o2);
        api.Q6.JvmBuiltInsSignatures.g = o0;
        o0 = "Ljava/lang/String;Ljava/lang/Throwable;ZZ";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = ((api.j7.SignatureBuildingComponents) o1).b(o0);
        i2 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$2(o0, i2);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
        o0 = ((api.j7.SignatureBuildingComponents) o1).e(o9, o0);
        api.Q6.JvmBuiltInsSignatures.h = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j7.SignatureBuildingComponents.a;
                    o1 = api.z7.JvmPrimitiveType.BOOLEAN;
                    o5 = api.z7.JvmPrimitiveType.BYTE;
                    o3 = api.z7.JvmPrimitiveType.DOUBLE;
                    o4 = api.z7.JvmPrimitiveType.FLOAT;
                    o6 = api.z7.JvmPrimitiveType.INT;
                    o7 = api.z7.JvmPrimitiveType.LONG;
                    o8 = api.z7.JvmPrimitiveType.SHORT;
                    o2 = o5;
                    o1 = new api.z7.JvmPrimitiveType[] {(api.z7.JvmPrimitiveType) o1, (api.z7.JvmPrimitiveType) o2, (api.z7.JvmPrimitiveType) o3, (api.z7.JvmPrimitiveType) o4, (api.z7.JvmPrimitiveType) o5, (api.z7.JvmPrimitiveType) o6, (api.z7.JvmPrimitiveType) o7, (api.z7.JvmPrimitiveType) o8};
                    o1 = api.n6.q.p(o1);
                    o2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.z7.JvmPrimitiveType.class);
                    o3 = ((api.z7.JvmPrimitiveType) o3).getWrapperFqName();
                    o3 = ((api.q7.FqName) o3).g();
                    o3 = ((api.q7.Name) o3).e();
                    o4 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o4 = "Ljava/lang/String;";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o4};
                    o4 = ((api.j7.SignatureBuildingComponents) o0).b(o4);
                    i5 = java.lang.reflect.Array.getLength(o4);
                    o4 = api.java.util.Arrays.copyOf$2(o4, i5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String[].class);
                    o3 = ((api.j7.SignatureBuildingComponents) o0).e(o3, o4);
                    api.n6.q.C(o2, o3);
                    block = 1; continue;
                case 3:
                    return o2;
            }
        }
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j7.SignatureBuildingComponents.a;
                    o1 = api.z7.JvmPrimitiveType.BOOLEAN;
                    o2 = api.z7.JvmPrimitiveType.CHAR;
                    o1 = new api.z7.JvmPrimitiveType[] {(api.z7.JvmPrimitiveType) o1, (api.z7.JvmPrimitiveType) o2};
                    o1 = api.n6.q.p(o1);
                    o2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.z7.JvmPrimitiveType.class);
                    o4 = ((api.z7.JvmPrimitiveType) o3).getWrapperFqName();
                    o4 = ((api.q7.FqName) o4).g();
                    o4 = ((api.q7.Name) o4).e();
                    o5 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = ((api.z7.JvmPrimitiveType) o3).getJavaKeywordName();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = "Value()";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o3 = ((api.z7.JvmPrimitiveType) o3).getDesc();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o3 = ((api.j7.SignatureBuildingComponents) o0).e(o4, o3);
                    api.n6.q.C(o2, o3);
                    block = 1; continue;
                case 3:
                    return o2;
            }
        }
    }

    /** c()Ljava/util/Set; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JvmBuiltInsSignatures.d;
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JvmBuiltInsSignatures.b;
        return o0;
    }

    /** e()Ljava/util/Set; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JvmBuiltInsSignatures.g;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JvmBuiltInsSignatures.c;
        return o0;
    }

    /** g()Ljava/util/Set; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JvmBuiltInsSignatures.f;
        return o0;
    }

    /** h()Ljava/util/Set; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JvmBuiltInsSignatures.h;
        return o0;
    }

    /** i()Ljava/util/Set; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JvmBuiltInsSignatures.e;
        return o0;
    }

    /** j(Lq7/d;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.O6.StandardNames$a.i;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = api.O6.StandardNames.e(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** k(Lq7/d;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.Q6.JvmBuiltInsSignatures) self).j(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    o0 = api.Q6.JavaToKotlinClassMap.a;
                    arg1 = ((api.Q6.JavaToKotlinClassMap) o0).n(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    try {
                        arg1 = ((api.q7.ClassId) arg1).b();
                        arg1 = ((api.q7.FqName) arg1).b();
                        arg1 = api.java.lang.Class.forName(arg1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    o0 = api.java.io.Serializable.class;
                    iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }
}
