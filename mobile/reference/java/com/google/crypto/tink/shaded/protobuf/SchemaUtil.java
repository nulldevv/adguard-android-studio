package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j0, reason: use source file name */
/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SchemaUtil {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f26241a = m25402B();

    /* JADX INFO: renamed from: b */
    public static final UnknownFieldSchema<?, ?> f26242b = m25403C(false);

    /* JADX INFO: renamed from: c */
    public static final UnknownFieldSchema<?, ?> f26243c = m25403C(true);

    /* JADX INFO: renamed from: d */
    public static final UnknownFieldSchema<?, ?> f26244d = new UnknownFieldSetLiteSchema();

    /* JADX INFO: renamed from: A */
    public static <UT, UB> UB m25401A(Object obj, int i10, List<Integer> list, Internal2.e eVar, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (eVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                Integer num = list.get(i12);
                int iIntValue = num.intValue();
                if (eVar.mo24965a(iIntValue)) {
                    if (i12 != i11) {
                        list.set(i11, num);
                    }
                    i11++;
                } else {
                    ub = (UB) m25412L(obj, i10, iIntValue, ub, unknownFieldSchema);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!eVar.mo24965a(iIntValue2)) {
                    ub = (UB) m25412L(obj, i10, iIntValue2, ub, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return ub;
    }

    /* JADX INFO: renamed from: B */
    public static Class<?> m25402B() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public static UnknownFieldSchema<?, ?> m25403C(boolean z9) {
        try {
            Class<?> clsM25404D = m25404D();
            if (clsM25404D == null) {
                return null;
            }
            return (UnknownFieldSchema) clsM25404D.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z9));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    public static Class<?> m25404D() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static <T, FT extends FieldSet.b<FT>> void m25405E(ExtensionSchema<FT> extensionSchema, T t10, T t11) {
        FieldSet<T> fieldSetMo25693c = extensionSchema.mo25693c(t11);
        if (fieldSetMo25693c.m25851m()) {
            return;
        }
        extensionSchema.mo25694d(t10).m25856u(fieldSetMo25693c);
    }

    /* JADX INFO: renamed from: F */
    public static <T> void m25406F(MapFieldSchema mapFieldSchema, T t10, T t11, long j10) {
        UnsafeUtil.m25744R(t10, j10, mapFieldSchema.mo25042a(UnsafeUtil.m25729C(t10, j10), UnsafeUtil.m25729C(t11, j10)));
    }

    /* JADX INFO: renamed from: G */
    public static <T, UT, UB> void m25407G(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t10, T t11) {
        unknownFieldSchema.mo25666p(t10, unknownFieldSchema.mo25661k(unknownFieldSchema.mo25657g(t10), unknownFieldSchema.mo25657g(t11)));
    }

    /* JADX INFO: renamed from: H */
    public static UnknownFieldSchema<?, ?> m25408H() {
        return f26242b;
    }

    /* JADX INFO: renamed from: I */
    public static UnknownFieldSchema<?, ?> m25409I() {
        return f26243c;
    }

    /* JADX INFO: renamed from: J */
    public static void m25410J(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f26241a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: K */
    public static boolean m25411K(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: L */
    public static <UT, UB> UB m25412L(Object obj, int i10, int i11, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (ub == null) {
            ub = unknownFieldSchema.mo25656f(obj);
        }
        unknownFieldSchema.mo25655e(ub, i10, i11);
        return ub;
    }

    /* JADX INFO: renamed from: M */
    public static UnknownFieldSchema<?, ?> m25413M() {
        return f26244d;
    }

    /* JADX INFO: renamed from: N */
    public static void m25414N(int i10, List<Boolean> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25587B(i10, list, z9);
    }

    /* JADX INFO: renamed from: O */
    public static void m25415O(int i10, List<ByteString3> list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25600O(i10, list);
    }

    /* JADX INFO: renamed from: P */
    public static void m25416P(int i10, List<Double> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25598M(i10, list, z9);
    }

    /* JADX INFO: renamed from: Q */
    public static void m25417Q(int i10, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25597L(i10, list, z9);
    }

    /* JADX INFO: renamed from: R */
    public static void m25418R(int i10, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25586A(i10, list, z9);
    }

    /* JADX INFO: renamed from: S */
    public static void m25419S(int i10, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25626x(i10, list, z9);
    }

    /* JADX INFO: renamed from: T */
    public static void m25420T(int i10, List<Float> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25603a(i10, list, z9);
    }

    /* JADX INFO: renamed from: U */
    public static void m25421U(int i10, List<?> list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25618p(i10, list, schema);
    }

    /* JADX INFO: renamed from: V */
    public static void m25422V(int i10, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25619q(i10, list, z9);
    }

    /* JADX INFO: renamed from: W */
    public static void m25423W(int i10, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25596K(i10, list, z9);
    }

    /* JADX INFO: renamed from: X */
    public static void m25424X(int i10, List<?> list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25622t(i10, list, schema);
    }

    /* JADX INFO: renamed from: Y */
    public static void m25425Y(int i10, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25627y(i10, list, z9);
    }

    /* JADX INFO: renamed from: Z */
    public static void m25426Z(int i10, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25608f(i10, list, z9);
    }

    /* JADX INFO: renamed from: a */
    public static int m25427a(int i10, List<?> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(size) : size * CodedOutputStream.m25486d(i10, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m25428a0(int i10, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25594I(i10, list, z9);
    }

    /* JADX INFO: renamed from: b */
    public static int m25429b(List<?> list) {
        return list.size();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m25430b0(int i10, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25590E(i10, list, z9);
    }

    /* JADX INFO: renamed from: c */
    public static int m25431c(int i10, List<ByteString3> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25477T = size * CodedOutputStream.m25477T(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM25477T += CodedOutputStream.m25491h(list.get(i11));
        }
        return iM25477T;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m25432c0(int i10, List<String> list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25614l(i10, list);
    }

    /* JADX INFO: renamed from: d */
    public static int m25433d(int i10, List<Integer> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25435e = m25435e(list);
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(iM25435e) : iM25435e + (size * CodedOutputStream.m25477T(i10));
    }

    /* JADX INFO: renamed from: d0 */
    public static void m25434d0(int i10, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25589D(i10, list, z9);
    }

    /* JADX INFO: renamed from: e */
    public static int m25435e(List<Integer> list) {
        int iM25495l;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM25495l = 0;
            while (i10 < size) {
                iM25495l += CodedOutputStream.m25495l(intArrayList.m25939j(i10));
                i10++;
            }
        } else {
            iM25495l = 0;
            while (i10 < size) {
                iM25495l += CodedOutputStream.m25495l(list.get(i10).intValue());
                i10++;
            }
        }
        return iM25495l;
    }

    /* JADX INFO: renamed from: e0 */
    public static void m25436e0(int i10, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo25610h(i10, list, z9);
    }

    /* JADX INFO: renamed from: f */
    public static int m25437f(int i10, List<?> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(size * 4) : size * CodedOutputStream.m25496m(i10, 0);
    }

    /* JADX INFO: renamed from: g */
    public static int m25438g(List<?> list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    public static int m25439h(int i10, List<?> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(size * 8) : size * CodedOutputStream.m25498o(i10, 0L);
    }

    /* JADX INFO: renamed from: i */
    public static int m25440i(List<?> list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    public static int m25441j(int i10, List<MessageLite> list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25502s = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM25502s += CodedOutputStream.m25502s(i10, list.get(i11), schema);
        }
        return iM25502s;
    }

    /* JADX INFO: renamed from: k */
    public static int m25442k(int i10, List<Integer> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25443l = m25443l(list);
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(iM25443l) : iM25443l + (size * CodedOutputStream.m25477T(i10));
    }

    /* JADX INFO: renamed from: l */
    public static int m25443l(List<Integer> list) {
        int iM25506w;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM25506w = 0;
            while (i10 < size) {
                iM25506w += CodedOutputStream.m25506w(intArrayList.m25939j(i10));
                i10++;
            }
        } else {
            iM25506w = 0;
            while (i10 < size) {
                iM25506w += CodedOutputStream.m25506w(list.get(i10).intValue());
                i10++;
            }
        }
        return iM25506w;
    }

    /* JADX INFO: renamed from: m */
    public static int m25444m(int i10, List<Long> list, boolean z9) {
        if (list.size() == 0) {
            return 0;
        }
        int iM25445n = m25445n(list);
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(iM25445n) : iM25445n + (list.size() * CodedOutputStream.m25477T(i10));
    }

    /* JADX INFO: renamed from: n */
    public static int m25445n(List<Long> list) {
        int iM25508y;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM25508y = 0;
            while (i10 < size) {
                iM25508y += CodedOutputStream.m25508y(longArrayList.m25015j(i10));
                i10++;
            }
        } else {
            iM25508y = 0;
            while (i10 < size) {
                iM25508y += CodedOutputStream.m25508y(list.get(i10).longValue());
                i10++;
            }
        }
        return iM25508y;
    }

    /* JADX INFO: renamed from: o */
    public static int m25446o(int i10, Object obj, Schema schema) {
        return obj instanceof LazyFieldLite ? CodedOutputStream.m25458A(i10, (LazyFieldLite) obj) : CodedOutputStream.m25463F(i10, (MessageLite) obj, schema);
    }

    /* JADX INFO: renamed from: p */
    public static int m25447p(int i10, List<?> list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25477T = CodedOutputStream.m25477T(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iM25477T += obj instanceof LazyFieldLite ? CodedOutputStream.m25459B((LazyFieldLite) obj) : CodedOutputStream.m25465H((MessageLite) obj, schema);
        }
        return iM25477T;
    }

    /* JADX INFO: renamed from: q */
    public static int m25448q(int i10, List<Integer> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25449r = m25449r(list);
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(iM25449r) : iM25449r + (size * CodedOutputStream.m25477T(i10));
    }

    /* JADX INFO: renamed from: r */
    public static int m25449r(List<Integer> list) {
        int iM25472O;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM25472O = 0;
            while (i10 < size) {
                iM25472O += CodedOutputStream.m25472O(intArrayList.m25939j(i10));
                i10++;
            }
        } else {
            iM25472O = 0;
            while (i10 < size) {
                iM25472O += CodedOutputStream.m25472O(list.get(i10).intValue());
                i10++;
            }
        }
        return iM25472O;
    }

    /* JADX INFO: renamed from: s */
    public static int m25450s(int i10, List<Long> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25451t = m25451t(list);
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(iM25451t) : iM25451t + (size * CodedOutputStream.m25477T(i10));
    }

    /* JADX INFO: renamed from: t */
    public static int m25451t(List<Long> list) {
        int iM25474Q;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM25474Q = 0;
            while (i10 < size) {
                iM25474Q += CodedOutputStream.m25474Q(longArrayList.m25015j(i10));
                i10++;
            }
        } else {
            iM25474Q = 0;
            while (i10 < size) {
                iM25474Q += CodedOutputStream.m25474Q(list.get(i10).longValue());
                i10++;
            }
        }
        return iM25474Q;
    }

    /* JADX INFO: renamed from: u */
    public static int m25452u(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iM25477T = CodedOutputStream.m25477T(i10) * size;
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i11 < size) {
                Object objMo24991I0 = lazyStringList.mo24991I0(i11);
                iM25477T += objMo24991I0 instanceof ByteString3 ? CodedOutputStream.m25491h((ByteString3) objMo24991I0) : CodedOutputStream.m25476S((String) objMo24991I0);
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                iM25477T += obj instanceof ByteString3 ? CodedOutputStream.m25491h((ByteString3) obj) : CodedOutputStream.m25476S((String) obj);
                i11++;
            }
        }
        return iM25477T;
    }

    /* JADX INFO: renamed from: v */
    public static int m25453v(int i10, List<Integer> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25454w = m25454w(list);
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(iM25454w) : iM25454w + (size * CodedOutputStream.m25477T(i10));
    }

    /* JADX INFO: renamed from: w */
    public static int m25454w(List<Integer> list) {
        int iM25479V;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM25479V = 0;
            while (i10 < size) {
                iM25479V += CodedOutputStream.m25479V(intArrayList.m25939j(i10));
                i10++;
            }
        } else {
            iM25479V = 0;
            while (i10 < size) {
                iM25479V += CodedOutputStream.m25479V(list.get(i10).intValue());
                i10++;
            }
        }
        return iM25479V;
    }

    /* JADX INFO: renamed from: x */
    public static int m25455x(int i10, List<Long> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM25456y = m25456y(list);
        return z9 ? CodedOutputStream.m25477T(i10) + CodedOutputStream.m25460C(iM25456y) : iM25456y + (size * CodedOutputStream.m25477T(i10));
    }

    /* JADX INFO: renamed from: y */
    public static int m25456y(List<Long> list) {
        int iM25481X;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM25481X = 0;
            while (i10 < size) {
                iM25481X += CodedOutputStream.m25481X(longArrayList.m25015j(i10));
                i10++;
            }
        } else {
            iM25481X = 0;
            while (i10 < size) {
                iM25481X += CodedOutputStream.m25481X(list.get(i10).longValue());
                i10++;
            }
        }
        return iM25481X;
    }

    /* JADX INFO: renamed from: z */
    public static <UT, UB> UB m25457z(Object obj, int i10, List<Integer> list, Internal2.d<?> dVar, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (dVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                Integer num = list.get(i12);
                int iIntValue = num.intValue();
                if (dVar.mo24964a(iIntValue) != null) {
                    if (i12 != i11) {
                        list.set(i11, num);
                    }
                    i11++;
                } else {
                    ub = (UB) m25412L(obj, i10, iIntValue, ub, unknownFieldSchema);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (dVar.mo24964a(iIntValue2) == null) {
                    ub = (UB) m25412L(obj, i10, iIntValue2, ub, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return ub;
    }
}
