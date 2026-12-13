package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.FieldSet.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u, reason: use source file name */
/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FieldSet<T extends b<T>> {

    /* JADX INFO: renamed from: d */
    public static final FieldSet f26333d = new FieldSet(true);

    /* JADX INFO: renamed from: a */
    public final SmallSortedMap<T, Object> f26334a;

    /* JADX INFO: renamed from: b */
    public boolean f26335b;

    /* JADX INFO: renamed from: c */
    public boolean f26336c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u$a */
    /* JADX INFO: compiled from: FieldSet.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26337a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f26338b;

        static {
            int[] iArr = new int[WireFormat.b.values().length];
            f26338b = iArr;
            try {
                iArr[WireFormat.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26338b[WireFormat.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26338b[WireFormat.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26338b[WireFormat.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26338b[WireFormat.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26338b[WireFormat.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26338b[WireFormat.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26338b[WireFormat.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26338b[WireFormat.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26338b[WireFormat.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26338b[WireFormat.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26338b[WireFormat.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26338b[WireFormat.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26338b[WireFormat.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26338b[WireFormat.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26338b[WireFormat.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26338b[WireFormat.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26338b[WireFormat.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.c.values().length];
            f26337a = iArr2;
            try {
                iArr2[WireFormat.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f26337a[WireFormat.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f26337a[WireFormat.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f26337a[WireFormat.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f26337a[WireFormat.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f26337a[WireFormat.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f26337a[WireFormat.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f26337a[WireFormat.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f26337a[WireFormat.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u$b */
    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: a */
        WireFormat.b mo25860a();

        /* JADX INFO: renamed from: b */
        WireFormat.c mo25861b();

        int getNumber();

        /* JADX INFO: renamed from: h */
        MessageLite.a mo25862h(MessageLite.a aVar, MessageLite messageLite);

        boolean isPacked();

        boolean isRepeated();
    }

    public FieldSet() {
        this.f26334a = SmallSortedMap.m25561q(16);
    }

    /* JADX INFO: renamed from: c */
    public static Object m25835c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public static int m25836d(WireFormat.b bVar, int i10, Object obj) {
        int iM25477T = CodedOutputStream.m25477T(i10);
        if (bVar == WireFormat.b.GROUP) {
            iM25477T *= 2;
        }
        return iM25477T + m25837e(bVar, obj);
    }

    /* JADX INFO: renamed from: e */
    public static int m25837e(WireFormat.b bVar, Object obj) {
        switch (a.f26338b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.m25493j(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m25501r(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m25508y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m25481X(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m25506w(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m25499p(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m25497n(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m25488e(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m25503t((MessageLite) obj);
            case 10:
                return obj instanceof LazyField ? CodedOutputStream.m25459B((LazyField) obj) : CodedOutputStream.m25464G((MessageLite) obj);
            case 11:
                return obj instanceof ByteString3 ? CodedOutputStream.m25491h((ByteString3) obj) : CodedOutputStream.m25476S((String) obj);
            case 12:
                return obj instanceof ByteString3 ? CodedOutputStream.m25491h((ByteString3) obj) : CodedOutputStream.m25489f((byte[]) obj);
            case 13:
                return CodedOutputStream.m25479V(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.m25468K(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m25470M(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m25472O(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.m25474Q(((Long) obj).longValue());
            case 18:
                return obj instanceof Internal2.c ? CodedOutputStream.m25495l(((Internal2.c) obj).getNumber()) : CodedOutputStream.m25495l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m25838f(b<?> bVar, Object obj) {
        WireFormat.b bVarMo25860a = bVar.mo25860a();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return m25836d(bVarMo25860a, number, obj);
        }
        int iM25836d = 0;
        if (bVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM25836d += m25837e(bVarMo25860a, it.next());
            }
            return CodedOutputStream.m25477T(number) + iM25836d + CodedOutputStream.m25479V(iM25836d);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iM25836d += m25836d(bVarMo25860a, number, it2.next());
        }
        return iM25836d;
    }

    /* JADX INFO: renamed from: h */
    public static <T extends b<T>> FieldSet<T> m25839h() {
        return f26333d;
    }

    /* JADX INFO: renamed from: p */
    public static <T extends b<T>> boolean m25840p(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo25861b() != WireFormat.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return m25841q(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!m25841q(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m25841q(Object obj) {
        if (obj instanceof MessageLiteOrBuilder) {
            return ((MessageLiteOrBuilder) obj).isInitialized();
        }
        if (obj instanceof LazyField) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: r */
    public static boolean m25842r(WireFormat.b bVar, Object obj) {
        Internal2.m24954a(obj);
        switch (a.f26337a[bVar.getJavaType().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString3) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof Internal2.c);
            case 9:
                return (obj instanceof MessageLite) || (obj instanceof LazyField);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: w */
    public static <T extends b<T>> FieldSet<T> m25843w() {
        return new FieldSet<>();
    }

    /* JADX INFO: renamed from: a */
    public void m25844a(T t10, Object obj) {
        List arrayList;
        if (!t10.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m25859y(t10, obj);
        Object objM25847i = m25847i(t10);
        if (objM25847i == null) {
            arrayList = new ArrayList();
            this.f26334a.put(t10, arrayList);
        } else {
            arrayList = (List) objM25847i;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FieldSet<T> clone() {
        FieldSet<T> fieldSetM25843w = m25843w();
        for (int i10 = 0; i10 < this.f26334a.m25567k(); i10++) {
            Map.Entry<K, Object> entryM25566j = this.f26334a.m25566j(i10);
            fieldSetM25843w.m25858x((b) entryM25566j.getKey(), entryM25566j.getValue());
        }
        Iterator it = this.f26334a.m25569m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            fieldSetM25843w.m25858x((b) entry.getKey(), entry.getValue());
        }
        fieldSetM25843w.f26336c = this.f26336c;
        return fieldSetM25843w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.f26334a.equals(((FieldSet) obj).f26334a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public Iterator<Map.Entry<T, Object>> m25846g() {
        return this.f26336c ? new LazyField.c(this.f26334a.m25564h().iterator()) : this.f26334a.m25564h().iterator();
    }

    public int hashCode() {
        return this.f26334a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Object m25847i(T t10) {
        Object obj = this.f26334a.get(t10);
        return obj instanceof LazyField ? ((LazyField) obj).m24982f() : obj;
    }

    /* JADX INFO: renamed from: j */
    public int m25848j() {
        int iM25849k = 0;
        for (int i10 = 0; i10 < this.f26334a.m25567k(); i10++) {
            iM25849k += m25849k(this.f26334a.m25566j(i10));
        }
        Iterator it = this.f26334a.m25569m().iterator();
        while (it.hasNext()) {
            iM25849k += m25849k((Map.Entry) it.next());
        }
        return iM25849k;
    }

    /* JADX INFO: renamed from: k */
    public final int m25849k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.mo25861b() != WireFormat.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            return m25838f(key, value);
        }
        return value instanceof LazyField ? CodedOutputStream.m25509z(entry.getKey().getNumber(), (LazyField) value) : CodedOutputStream.m25461D(entry.getKey().getNumber(), (MessageLite) value);
    }

    /* JADX INFO: renamed from: l */
    public int m25850l() {
        int iM25838f = 0;
        for (int i10 = 0; i10 < this.f26334a.m25567k(); i10++) {
            Map.Entry<K, Object> entryM25566j = this.f26334a.m25566j(i10);
            iM25838f += m25838f((b) entryM25566j.getKey(), entryM25566j.getValue());
        }
        Iterator it = this.f26334a.m25569m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM25838f += m25838f((b) entry.getKey(), entry.getValue());
        }
        return iM25838f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m25851m() {
        return this.f26334a.isEmpty();
    }

    /* JADX INFO: renamed from: n */
    public boolean m25852n() {
        return this.f26335b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m25853o() {
        for (int i10 = 0; i10 < this.f26334a.m25567k(); i10++) {
            if (!m25840p(this.f26334a.m25566j(i10))) {
                return false;
            }
        }
        Iterator it = this.f26334a.m25569m().iterator();
        while (it.hasNext()) {
            if (!m25840p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public Iterator<Map.Entry<T, Object>> m25854s() {
        return this.f26336c ? new LazyField.c(this.f26334a.entrySet().iterator()) : this.f26334a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: t */
    public void m25855t() {
        if (this.f26335b) {
            return;
        }
        for (int i10 = 0; i10 < this.f26334a.m25567k(); i10++) {
            Map.Entry<K, Object> entryM25566j = this.f26334a.m25566j(i10);
            if (entryM25566j.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) entryM25566j.getValue()).m25897F();
            }
        }
        this.f26334a.mo25572p();
        this.f26335b = true;
    }

    /* JADX INFO: renamed from: u */
    public void m25856u(FieldSet<T> fieldSet) {
        for (int i10 = 0; i10 < fieldSet.f26334a.m25567k(); i10++) {
            m25857v(fieldSet.f26334a.m25566j(i10));
        }
        Iterator it = fieldSet.f26334a.m25569m().iterator();
        while (it.hasNext()) {
            m25857v((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m25857v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField) {
            value = ((LazyField) value).m24982f();
        }
        if (key.isRepeated()) {
            Object objM25847i = m25847i(key);
            if (objM25847i == null) {
                objM25847i = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM25847i).add(m25835c(it.next()));
            }
            this.f26334a.put(key, objM25847i);
            return;
        }
        if (key.mo25861b() != WireFormat.c.MESSAGE) {
            this.f26334a.put(key, m25835c(value));
            return;
        }
        Object objM25847i2 = m25847i(key);
        if (objM25847i2 == null) {
            this.f26334a.put(key, m25835c(value));
        } else {
            this.f26334a.put(key, key.mo25862h(((MessageLite) objM25847i2).mo25058b(), (MessageLite) value).build());
        }
    }

    /* JADX INFO: renamed from: x */
    public void m25858x(T t10, Object obj) {
        if (!t10.isRepeated()) {
            m25859y(t10, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m25859y(t10, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField) {
            this.f26336c = true;
        }
        this.f26334a.put(t10, obj);
    }

    /* JADX INFO: renamed from: y */
    public final void m25859y(T t10, Object obj) {
        if (!m25842r(t10.mo25860a(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t10.getNumber()), t10.mo25860a().getJavaType(), obj.getClass().getName()));
        }
    }

    public FieldSet(boolean z9) {
        this(SmallSortedMap.m25561q(0));
        m25855t();
    }

    public FieldSet(SmallSortedMap<T, Object> smallSortedMap) {
        this.f26334a = smallSortedMap;
        m25855t();
    }
}
