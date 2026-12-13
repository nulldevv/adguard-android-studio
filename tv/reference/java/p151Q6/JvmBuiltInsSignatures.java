package p151Q6;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p133O6.StandardNames;
import p347j7.SignatureBuildingComponents;
import p386n6.Collections5;
import p386n6.MutableCollections;
import p386n6._Sets;
import p417q7.ClassId;
import p417q7.FqNameUnsafe;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q6.l, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInsSignatures.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsSignatures {

    /* JADX INFO: renamed from: a */
    public static final JvmBuiltInsSignatures f4951a;

    /* JADX INFO: renamed from: b */
    public static final Set<String> f4952b;

    /* JADX INFO: renamed from: c */
    public static final Set<String> f4953c;

    /* JADX INFO: renamed from: d */
    public static final Set<String> f4954d;

    /* JADX INFO: renamed from: e */
    public static final Set<String> f4955e;

    /* JADX INFO: renamed from: f */
    public static final Set<String> f4956f;

    /* JADX INFO: renamed from: g */
    public static final Set<String> f4957g;

    /* JADX INFO: renamed from: h */
    public static final Set<String> f4958h;

    static {
        JvmBuiltInsSignatures jvmBuiltInsSignatures = new JvmBuiltInsSignatures();
        f4951a = jvmBuiltInsSignatures;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f16287a;
        f4952b = _Sets.m22038m(signatureBuildingComponents.m18867f("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        f4953c = _Sets.m22037l(_Sets.m22037l(_Sets.m22037l(_Sets.m22037l(_Sets.m22037l(_Sets.m22037l(jvmBuiltInsSignatures.m5615b(), signatureBuildingComponents.m18867f("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), signatureBuildingComponents.m18866e("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), signatureBuildingComponents.m18866e("Double", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m18866e("Float", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m18866e("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), signatureBuildingComponents.m18866e("CharSequence", "isEmpty()Z"));
        f4954d = signatureBuildingComponents.m18867f("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f4955e = _Sets.m22037l(_Sets.m22037l(_Sets.m22037l(_Sets.m22037l(_Sets.m22037l(_Sets.m22037l(signatureBuildingComponents.m18866e("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), signatureBuildingComponents.m18867f("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), signatureBuildingComponents.m18866e("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), signatureBuildingComponents.m18866e("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), signatureBuildingComponents.m18867f("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), signatureBuildingComponents.m18867f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), signatureBuildingComponents.m18867f("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f4956f = _Sets.m22037l(_Sets.m22037l(signatureBuildingComponents.m18867f("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), signatureBuildingComponents.m18867f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), signatureBuildingComponents.m18867f("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Set<String> setM5614a = jvmBuiltInsSignatures.m5614a();
        String[] strArrM18863b = signatureBuildingComponents.m18863b("D");
        Set setM22037l = _Sets.m22037l(setM5614a, signatureBuildingComponents.m18866e("Float", (String[]) Arrays.copyOf(strArrM18863b, strArrM18863b.length)));
        String[] strArrM18863b2 = signatureBuildingComponents.m18863b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f4957g = _Sets.m22037l(setM22037l, signatureBuildingComponents.m18866e("String", (String[]) Arrays.copyOf(strArrM18863b2, strArrM18863b2.length)));
        String[] strArrM18863b3 = signatureBuildingComponents.m18863b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f4958h = signatureBuildingComponents.m18866e("Throwable", (String[]) Arrays.copyOf(strArrM18863b3, strArrM18863b3.length));
    }

    /* JADX INFO: renamed from: a */
    public final Set<String> m5614a() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f16287a;
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.BYTE;
        List listM22328p = Collections5.m22328p(jvmPrimitiveType, jvmPrimitiveType2, JvmPrimitiveType.DOUBLE, JvmPrimitiveType.FLOAT, jvmPrimitiveType2, JvmPrimitiveType.INT, JvmPrimitiveType.LONG, JvmPrimitiveType.SHORT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM22328p.iterator();
        while (it.hasNext()) {
            String strM23597e = ((JvmPrimitiveType) it.next()).getWrapperFqName().m23567g().m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            String[] strArrM18863b = signatureBuildingComponents.m18863b("Ljava/lang/String;");
            MutableCollections.m22341C(linkedHashSet, signatureBuildingComponents.m18866e(strM23597e, (String[]) Arrays.copyOf(strArrM18863b, strArrM18863b.length)));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    public final Set<String> m5615b() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f16287a;
        List<JvmPrimitiveType> listM22328p = Collections5.m22328p(JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JvmPrimitiveType jvmPrimitiveType : listM22328p) {
            String strM23597e = jvmPrimitiveType.getWrapperFqName().m23567g().m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            MutableCollections.m22341C(linkedHashSet, signatureBuildingComponents.m18866e(strM23597e, jvmPrimitiveType.getJavaKeywordName() + "Value()" + jvmPrimitiveType.getDesc()));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: c */
    public final Set<String> m5616c() {
        return f4954d;
    }

    /* JADX INFO: renamed from: d */
    public final Set<String> m5617d() {
        return f4952b;
    }

    /* JADX INFO: renamed from: e */
    public final Set<String> m5618e() {
        return f4957g;
    }

    /* JADX INFO: renamed from: f */
    public final Set<String> m5619f() {
        return f4953c;
    }

    /* JADX INFO: renamed from: g */
    public final Set<String> m5620g() {
        return f4956f;
    }

    /* JADX INFO: renamed from: h */
    public final Set<String> m5621h() {
        return f4958h;
    }

    /* JADX INFO: renamed from: i */
    public final Set<String> m5622i() {
        return f4955e;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m5623j(FqNameUnsafe fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return Intrinsics.m19854a(fqName, StandardNames.a.f4142i) || StandardNames.m4962e(fqName);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m5624k(FqNameUnsafe fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        if (m5623j(fqName)) {
            return true;
        }
        ClassId classIdM5541n = JavaToKotlinClassMap.f4881a.m5541n(fqName);
        if (classIdM5541n == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(classIdM5541n.m23551b().m23562b()));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
