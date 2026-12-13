package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j0, reason: use source file name */
/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SchemaUtil {

    /* JADX INFO: renamed from: a */
    public static final Class<?> f11854a = m13423B();

    /* JADX INFO: renamed from: b */
    public static final UnknownFieldSchema<?, ?> f11855b = m13424C(false);

    /* JADX INFO: renamed from: c */
    public static final UnknownFieldSchema<?, ?> f11856c = m13424C(true);

    /* JADX INFO: renamed from: d */
    public static final UnknownFieldSchema<?, ?> f11857d = new UnknownFieldSetLiteSchema();

    /* JADX INFO: renamed from: A */
    public static <UT, UB> UB m13422A(Object obj, int i9, List<Integer> list, Internal2.e eVar, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (eVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                Integer num = list.get(i11);
                int iIntValue = num.intValue();
                if (eVar.mo12986a(iIntValue)) {
                    if (i11 != i10) {
                        list.set(i10, num);
                    }
                    i10++;
                } else {
                    ub = (UB) m13433L(obj, i9, iIntValue, ub, unknownFieldSchema);
                }
            }
            if (i10 != size) {
                list.subList(i10, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!eVar.mo12986a(iIntValue2)) {
                    ub = (UB) m13433L(obj, i9, iIntValue2, ub, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return ub;
    }

    /* JADX INFO: renamed from: B */
    public static Class<?> m13423B() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public static UnknownFieldSchema<?, ?> m13424C(boolean z9) {
        try {
            Class<?> clsM13425D = m13425D();
            if (clsM13425D == null) {
                return null;
            }
            return (UnknownFieldSchema) clsM13425D.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z9));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    public static Class<?> m13425D() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static <T, FT extends FieldSet.b<FT>> void m13426E(ExtensionSchema<FT> extensionSchema, T t9, T t10) {
        FieldSet<T> fieldSetMo13714c = extensionSchema.mo13714c(t10);
        if (fieldSetMo13714c.m13872m()) {
            return;
        }
        extensionSchema.mo13715d(t9).m13877u(fieldSetMo13714c);
    }

    /* JADX INFO: renamed from: F */
    public static <T> void m13427F(MapFieldSchema mapFieldSchema, T t9, T t10, long j9) {
        UnsafeUtil.m13765R(t9, j9, mapFieldSchema.mo13063a(UnsafeUtil.m13750C(t9, j9), UnsafeUtil.m13750C(t10, j9)));
    }

    /* JADX INFO: renamed from: G */
    public static <T, UT, UB> void m13428G(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t9, T t10) {
        unknownFieldSchema.mo13687p(t9, unknownFieldSchema.mo13682k(unknownFieldSchema.mo13678g(t9), unknownFieldSchema.mo13678g(t10)));
    }

    /* JADX INFO: renamed from: H */
    public static UnknownFieldSchema<?, ?> m13429H() {
        return f11855b;
    }

    /* JADX INFO: renamed from: I */
    public static UnknownFieldSchema<?, ?> m13430I() {
        return f11856c;
    }

    /* JADX INFO: renamed from: J */
    public static void m13431J(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f11854a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: K */
    public static boolean m13432K(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: L */
    public static <UT, UB> UB m13433L(Object obj, int i9, int i10, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (ub == null) {
            ub = unknownFieldSchema.mo13677f(obj);
        }
        unknownFieldSchema.mo13676e(ub, i9, i10);
        return ub;
    }

    /* JADX INFO: renamed from: M */
    public static UnknownFieldSchema<?, ?> m13434M() {
        return f11857d;
    }

    /* JADX INFO: renamed from: N */
    public static void m13435N(int i9, List<Boolean> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13608B(i9, list, z9);
    }

    /* JADX INFO: renamed from: O */
    public static void m13436O(int i9, List<ByteString> list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13621O(i9, list);
    }

    /* JADX INFO: renamed from: P */
    public static void m13437P(int i9, List<Double> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13619M(i9, list, z9);
    }

    /* JADX INFO: renamed from: Q */
    public static void m13438Q(int i9, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13618L(i9, list, z9);
    }

    /* JADX INFO: renamed from: R */
    public static void m13439R(int i9, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13607A(i9, list, z9);
    }

    /* JADX INFO: renamed from: S */
    public static void m13440S(int i9, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13647x(i9, list, z9);
    }

    /* JADX INFO: renamed from: T */
    public static void m13441T(int i9, List<Float> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13624a(i9, list, z9);
    }

    /* JADX INFO: renamed from: U */
    public static void m13442U(int i9, List<?> list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13639p(i9, list, schema);
    }

    /* JADX INFO: renamed from: V */
    public static void m13443V(int i9, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13640q(i9, list, z9);
    }

    /* JADX INFO: renamed from: W */
    public static void m13444W(int i9, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13617K(i9, list, z9);
    }

    /* JADX INFO: renamed from: X */
    public static void m13445X(int i9, List<?> list, Writer writer, Schema schema) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13643t(i9, list, schema);
    }

    /* JADX INFO: renamed from: Y */
    public static void m13446Y(int i9, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13648y(i9, list, z9);
    }

    /* JADX INFO: renamed from: Z */
    public static void m13447Z(int i9, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13629f(i9, list, z9);
    }

    /* JADX INFO: renamed from: a */
    public static int m13448a(int i9, List<?> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(size) : size * CodedOutputStream.m13507d(i9, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m13449a0(int i9, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13615I(i9, list, z9);
    }

    /* JADX INFO: renamed from: b */
    public static int m13450b(List<?> list) {
        return list.size();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m13451b0(int i9, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13611E(i9, list, z9);
    }

    /* JADX INFO: renamed from: c */
    public static int m13452c(int i9, List<ByteString> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13498T = size * CodedOutputStream.m13498T(i9);
        for (int i10 = 0; i10 < list.size(); i10++) {
            iM13498T += CodedOutputStream.m13512h(list.get(i10));
        }
        return iM13498T;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m13453c0(int i9, List<String> list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13635l(i9, list);
    }

    /* JADX INFO: renamed from: d */
    public static int m13454d(int i9, List<Integer> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13456e = m13456e(list);
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(iM13456e) : iM13456e + (size * CodedOutputStream.m13498T(i9));
    }

    /* JADX INFO: renamed from: d0 */
    public static void m13455d0(int i9, List<Integer> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13610D(i9, list, z9);
    }

    /* JADX INFO: renamed from: e */
    public static int m13456e(List<Integer> list) {
        int iM13516l;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM13516l = 0;
            while (i9 < size) {
                iM13516l += CodedOutputStream.m13516l(intArrayList.m13960j(i9));
                i9++;
            }
        } else {
            iM13516l = 0;
            while (i9 < size) {
                iM13516l += CodedOutputStream.m13516l(list.get(i9).intValue());
                i9++;
            }
        }
        return iM13516l;
    }

    /* JADX INFO: renamed from: e0 */
    public static void m13457e0(int i9, List<Long> list, Writer writer, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo13631h(i9, list, z9);
    }

    /* JADX INFO: renamed from: f */
    public static int m13458f(int i9, List<?> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(size * 4) : size * CodedOutputStream.m13517m(i9, 0);
    }

    /* JADX INFO: renamed from: g */
    public static int m13459g(List<?> list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    public static int m13460h(int i9, List<?> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(size * 8) : size * CodedOutputStream.m13519o(i9, 0L);
    }

    /* JADX INFO: renamed from: i */
    public static int m13461i(List<?> list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    public static int m13462j(int i9, List<MessageLite> list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13523s = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM13523s += CodedOutputStream.m13523s(i9, list.get(i10), schema);
        }
        return iM13523s;
    }

    /* JADX INFO: renamed from: k */
    public static int m13463k(int i9, List<Integer> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13464l = m13464l(list);
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(iM13464l) : iM13464l + (size * CodedOutputStream.m13498T(i9));
    }

    /* JADX INFO: renamed from: l */
    public static int m13464l(List<Integer> list) {
        int iM13527w;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM13527w = 0;
            while (i9 < size) {
                iM13527w += CodedOutputStream.m13527w(intArrayList.m13960j(i9));
                i9++;
            }
        } else {
            iM13527w = 0;
            while (i9 < size) {
                iM13527w += CodedOutputStream.m13527w(list.get(i9).intValue());
                i9++;
            }
        }
        return iM13527w;
    }

    /* JADX INFO: renamed from: m */
    public static int m13465m(int i9, List<Long> list, boolean z9) {
        if (list.size() == 0) {
            return 0;
        }
        int iM13466n = m13466n(list);
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(iM13466n) : iM13466n + (list.size() * CodedOutputStream.m13498T(i9));
    }

    /* JADX INFO: renamed from: n */
    public static int m13466n(List<Long> list) {
        int iM13529y;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM13529y = 0;
            while (i9 < size) {
                iM13529y += CodedOutputStream.m13529y(longArrayList.m13036j(i9));
                i9++;
            }
        } else {
            iM13529y = 0;
            while (i9 < size) {
                iM13529y += CodedOutputStream.m13529y(list.get(i9).longValue());
                i9++;
            }
        }
        return iM13529y;
    }

    /* JADX INFO: renamed from: o */
    public static int m13467o(int i9, Object obj, Schema schema) {
        return obj instanceof LazyFieldLite ? CodedOutputStream.m13479A(i9, (LazyFieldLite) obj) : CodedOutputStream.m13484F(i9, (MessageLite) obj, schema);
    }

    /* JADX INFO: renamed from: p */
    public static int m13468p(int i9, List<?> list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13498T = CodedOutputStream.m13498T(i9) * size;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            iM13498T += obj instanceof LazyFieldLite ? CodedOutputStream.m13480B((LazyFieldLite) obj) : CodedOutputStream.m13486H((MessageLite) obj, schema);
        }
        return iM13498T;
    }

    /* JADX INFO: renamed from: q */
    public static int m13469q(int i9, List<Integer> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13470r = m13470r(list);
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(iM13470r) : iM13470r + (size * CodedOutputStream.m13498T(i9));
    }

    /* JADX INFO: renamed from: r */
    public static int m13470r(List<Integer> list) {
        int iM13493O;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM13493O = 0;
            while (i9 < size) {
                iM13493O += CodedOutputStream.m13493O(intArrayList.m13960j(i9));
                i9++;
            }
        } else {
            iM13493O = 0;
            while (i9 < size) {
                iM13493O += CodedOutputStream.m13493O(list.get(i9).intValue());
                i9++;
            }
        }
        return iM13493O;
    }

    /* JADX INFO: renamed from: s */
    public static int m13471s(int i9, List<Long> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13472t = m13472t(list);
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(iM13472t) : iM13472t + (size * CodedOutputStream.m13498T(i9));
    }

    /* JADX INFO: renamed from: t */
    public static int m13472t(List<Long> list) {
        int iM13495Q;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM13495Q = 0;
            while (i9 < size) {
                iM13495Q += CodedOutputStream.m13495Q(longArrayList.m13036j(i9));
                i9++;
            }
        } else {
            iM13495Q = 0;
            while (i9 < size) {
                iM13495Q += CodedOutputStream.m13495Q(list.get(i9).longValue());
                i9++;
            }
        }
        return iM13495Q;
    }

    /* JADX INFO: renamed from: u */
    public static int m13473u(int i9, List<?> list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        int iM13498T = CodedOutputStream.m13498T(i9) * size;
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i10 < size) {
                Object objMo13012D0 = lazyStringList.mo13012D0(i10);
                iM13498T += objMo13012D0 instanceof ByteString ? CodedOutputStream.m13512h((ByteString) objMo13012D0) : CodedOutputStream.m13497S((String) objMo13012D0);
                i10++;
            }
        } else {
            while (i10 < size) {
                Object obj = list.get(i10);
                iM13498T += obj instanceof ByteString ? CodedOutputStream.m13512h((ByteString) obj) : CodedOutputStream.m13497S((String) obj);
                i10++;
            }
        }
        return iM13498T;
    }

    /* JADX INFO: renamed from: v */
    public static int m13474v(int i9, List<Integer> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13475w = m13475w(list);
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(iM13475w) : iM13475w + (size * CodedOutputStream.m13498T(i9));
    }

    /* JADX INFO: renamed from: w */
    public static int m13475w(List<Integer> list) {
        int iM13500V;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iM13500V = 0;
            while (i9 < size) {
                iM13500V += CodedOutputStream.m13500V(intArrayList.m13960j(i9));
                i9++;
            }
        } else {
            iM13500V = 0;
            while (i9 < size) {
                iM13500V += CodedOutputStream.m13500V(list.get(i9).intValue());
                i9++;
            }
        }
        return iM13500V;
    }

    /* JADX INFO: renamed from: x */
    public static int m13476x(int i9, List<Long> list, boolean z9) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM13477y = m13477y(list);
        return z9 ? CodedOutputStream.m13498T(i9) + CodedOutputStream.m13481C(iM13477y) : iM13477y + (size * CodedOutputStream.m13498T(i9));
    }

    /* JADX INFO: renamed from: y */
    public static int m13477y(List<Long> list) {
        int iM13502X;
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iM13502X = 0;
            while (i9 < size) {
                iM13502X += CodedOutputStream.m13502X(longArrayList.m13036j(i9));
                i9++;
            }
        } else {
            iM13502X = 0;
            while (i9 < size) {
                iM13502X += CodedOutputStream.m13502X(list.get(i9).longValue());
                i9++;
            }
        }
        return iM13502X;
    }

    /* JADX INFO: renamed from: z */
    public static <UT, UB> UB m13478z(Object obj, int i9, List<Integer> list, Internal2.d<?> dVar, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (dVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                Integer num = list.get(i11);
                int iIntValue = num.intValue();
                if (dVar.mo12985a(iIntValue) != null) {
                    if (i11 != i10) {
                        list.set(i10, num);
                    }
                    i10++;
                } else {
                    ub = (UB) m13433L(obj, i9, iIntValue, ub, unknownFieldSchema);
                }
            }
            if (i10 != size) {
                list.subList(i10, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (dVar.mo12985a(iIntValue2) == null) {
                    ub = (UB) m13433L(obj, i9, iIntValue2, ub, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return ub;
    }
}
