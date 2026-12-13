package p088I7;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p068G7.StandardNames;
import p284b8.SignatureBuildingComponents;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p334f7._Sets;
import p368i8.ClassId;
import p368i8.FqNameUnsafe;
import p467r8.JvmPrimitiveType;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I7.l, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInsSignatures.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsSignatures {

    /* JADX INFO: renamed from: a */
    public static final JvmBuiltInsSignatures f5520a;

    /* JADX INFO: renamed from: b */
    public static final Set<String> f5521b;

    /* JADX INFO: renamed from: c */
    public static final Set<String> f5522c;

    /* JADX INFO: renamed from: d */
    public static final Set<String> f5523d;

    /* JADX INFO: renamed from: e */
    public static final Set<String> f5524e;

    /* JADX INFO: renamed from: f */
    public static final Set<String> f5525f;

    /* JADX INFO: renamed from: g */
    public static final Set<String> f5526g;

    /* JADX INFO: renamed from: h */
    public static final Set<String> f5527h;

    static {
        JvmBuiltInsSignatures jvmBuiltInsSignatures = new JvmBuiltInsSignatures();
        f5520a = jvmBuiltInsSignatures;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f14322a;
        f5521b = _Sets.m28330m(signatureBuildingComponents.m15696f("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        f5522c = _Sets.m28329l(_Sets.m28329l(_Sets.m28329l(_Sets.m28329l(_Sets.m28329l(_Sets.m28329l(jvmBuiltInsSignatures.m6466b(), signatureBuildingComponents.m15696f("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), signatureBuildingComponents.m15695e("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), signatureBuildingComponents.m15695e("Double", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m15695e("Float", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m15695e("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), signatureBuildingComponents.m15695e("CharSequence", "isEmpty()Z"));
        f5523d = signatureBuildingComponents.m15696f("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f5524e = _Sets.m28329l(_Sets.m28329l(_Sets.m28329l(_Sets.m28329l(_Sets.m28329l(_Sets.m28329l(signatureBuildingComponents.m15695e("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), signatureBuildingComponents.m15696f("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), signatureBuildingComponents.m15695e("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), signatureBuildingComponents.m15695e("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), signatureBuildingComponents.m15696f("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), signatureBuildingComponents.m15696f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), signatureBuildingComponents.m15696f("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f5525f = _Sets.m28329l(_Sets.m28329l(signatureBuildingComponents.m15696f("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), signatureBuildingComponents.m15696f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), signatureBuildingComponents.m15696f("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Set<String> setM6465a = jvmBuiltInsSignatures.m6465a();
        String[] strArrM15692b = signatureBuildingComponents.m15692b("D");
        Set setM28329l = _Sets.m28329l(setM6465a, signatureBuildingComponents.m15695e("Float", (String[]) Arrays.copyOf(strArrM15692b, strArrM15692b.length)));
        String[] strArrM15692b2 = signatureBuildingComponents.m15692b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f5526g = _Sets.m28329l(setM28329l, signatureBuildingComponents.m15695e("String", (String[]) Arrays.copyOf(strArrM15692b2, strArrM15692b2.length)));
        String[] strArrM15692b3 = signatureBuildingComponents.m15692b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f5527h = signatureBuildingComponents.m15695e("Throwable", (String[]) Arrays.copyOf(strArrM15692b3, strArrM15692b3.length));
    }

    /* JADX INFO: renamed from: a */
    public final Set<String> m6465a() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f14322a;
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.BYTE;
        List listM28627p = Collections4.m28627p(jvmPrimitiveType, jvmPrimitiveType2, JvmPrimitiveType.DOUBLE, JvmPrimitiveType.FLOAT, jvmPrimitiveType2, JvmPrimitiveType.INT, JvmPrimitiveType.LONG, JvmPrimitiveType.SHORT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM28627p.iterator();
        while (it.hasNext()) {
            String strM29900d = ((JvmPrimitiveType) it.next()).getWrapperFqName().m29870g().m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            String[] strArrM15692b = signatureBuildingComponents.m15692b("Ljava/lang/String;");
            MutableCollections.m28640C(linkedHashSet, signatureBuildingComponents.m15695e(strM29900d, (String[]) Arrays.copyOf(strArrM15692b, strArrM15692b.length)));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    public final Set<String> m6466b() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f14322a;
        List<JvmPrimitiveType> listM28627p = Collections4.m28627p(JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JvmPrimitiveType jvmPrimitiveType : listM28627p) {
            String strM29900d = jvmPrimitiveType.getWrapperFqName().m29870g().m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            MutableCollections.m28640C(linkedHashSet, signatureBuildingComponents.m15695e(strM29900d, jvmPrimitiveType.getJavaKeywordName() + "Value()" + jvmPrimitiveType.getDesc()));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: c */
    public final Set<String> m6467c() {
        return f5523d;
    }

    /* JADX INFO: renamed from: d */
    public final Set<String> m6468d() {
        return f5521b;
    }

    /* JADX INFO: renamed from: e */
    public final Set<String> m6469e() {
        return f5526g;
    }

    /* JADX INFO: renamed from: f */
    public final Set<String> m6470f() {
        return f5522c;
    }

    /* JADX INFO: renamed from: g */
    public final Set<String> m6471g() {
        return f5525f;
    }

    /* JADX INFO: renamed from: h */
    public final Set<String> m6472h() {
        return f5527h;
    }

    /* JADX INFO: renamed from: i */
    public final Set<String> m6473i() {
        return f5524e;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m6474j(FqNameUnsafe fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return Intrinsics3.m34262b(fqName, StandardNames.a.f2808i) || StandardNames.m4021e(fqName);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m6475k(FqNameUnsafe fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        if (m6474j(fqName)) {
            return true;
        }
        ClassId classIdM6390n = JavaToKotlinClassMap.f5450a.m6390n(fqName);
        if (classIdM6390n == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(classIdM6390n.m29854b().m29865b()));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
