package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.FieldSet.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u, reason: use source file name */
/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes2.dex */
public final class FieldSet<T extends b<T>> {

    /* JADX INFO: renamed from: d */
    public static final FieldSet f11946d = new FieldSet(true);

    /* JADX INFO: renamed from: a */
    public final SmallSortedMap<T, Object> f11947a;

    /* JADX INFO: renamed from: b */
    public boolean f11948b;

    /* JADX INFO: renamed from: c */
    public boolean f11949c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u$a */
    /* JADX INFO: compiled from: FieldSet.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11950a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f11951b;

        static {
            int[] iArr = new int[WireFormat.b.values().length];
            f11951b = iArr;
            try {
                iArr[WireFormat.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11951b[WireFormat.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11951b[WireFormat.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11951b[WireFormat.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11951b[WireFormat.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11951b[WireFormat.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11951b[WireFormat.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11951b[WireFormat.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11951b[WireFormat.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11951b[WireFormat.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11951b[WireFormat.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11951b[WireFormat.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11951b[WireFormat.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11951b[WireFormat.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11951b[WireFormat.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11951b[WireFormat.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11951b[WireFormat.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11951b[WireFormat.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.c.values().length];
            f11950a = iArr2;
            try {
                iArr2[WireFormat.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f11950a[WireFormat.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f11950a[WireFormat.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f11950a[WireFormat.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f11950a[WireFormat.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f11950a[WireFormat.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f11950a[WireFormat.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f11950a[WireFormat.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f11950a[WireFormat.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u$b */
    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: a */
        WireFormat.b mo13881a();

        /* JADX INFO: renamed from: b */
        WireFormat.c mo13882b();

        int getNumber();

        /* JADX INFO: renamed from: h */
        MessageLite.a mo13883h(MessageLite.a aVar, MessageLite messageLite);

        boolean isPacked();

        boolean isRepeated();
    }

    public FieldSet() {
        this.f11947a = SmallSortedMap.m13582q(16);
    }

    /* JADX INFO: renamed from: c */
    public static Object m13856c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public static int m13857d(WireFormat.b bVar, int i9, Object obj) {
        int iM13498T = CodedOutputStream.m13498T(i9);
        if (bVar == WireFormat.b.GROUP) {
            iM13498T *= 2;
        }
        return iM13498T + m13858e(bVar, obj);
    }

    /* JADX INFO: renamed from: e */
    public static int m13858e(WireFormat.b bVar, Object obj) {
        switch (a.f11951b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.m13514j(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m13522r(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m13529y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m13502X(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m13527w(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m13520p(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m13518n(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m13509e(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m13524t((MessageLite) obj);
            case 10:
                return obj instanceof LazyField ? CodedOutputStream.m13480B((LazyField) obj) : CodedOutputStream.m13485G((MessageLite) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.m13512h((ByteString) obj) : CodedOutputStream.m13497S((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.m13512h((ByteString) obj) : CodedOutputStream.m13510f((byte[]) obj);
            case 13:
                return CodedOutputStream.m13500V(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.m13489K(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m13491M(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m13493O(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.m13495Q(((Long) obj).longValue());
            case 18:
                return obj instanceof Internal2.c ? CodedOutputStream.m13516l(((Internal2.c) obj).getNumber()) : CodedOutputStream.m13516l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m13859f(b<?> bVar, Object obj) {
        WireFormat.b bVarMo13881a = bVar.mo13881a();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return m13857d(bVarMo13881a, number, obj);
        }
        int iM13857d = 0;
        if (bVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM13857d += m13858e(bVarMo13881a, it.next());
            }
            return CodedOutputStream.m13498T(number) + iM13857d + CodedOutputStream.m13500V(iM13857d);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iM13857d += m13857d(bVarMo13881a, number, it2.next());
        }
        return iM13857d;
    }

    /* JADX INFO: renamed from: h */
    public static <T extends b<T>> FieldSet<T> m13860h() {
        return f11946d;
    }

    /* JADX INFO: renamed from: p */
    public static <T extends b<T>> boolean m13861p(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo13882b() != WireFormat.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return m13862q(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!m13862q(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m13862q(Object obj) {
        if (obj instanceof MessageLiteOrBuilder) {
            return ((MessageLiteOrBuilder) obj).isInitialized();
        }
        if (obj instanceof LazyField) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: r */
    public static boolean m13863r(WireFormat.b bVar, Object obj) {
        Internal2.m12975a(obj);
        switch (a.f11950a[bVar.getJavaType().ordinal()]) {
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
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof Internal2.c);
            case 9:
                return (obj instanceof MessageLite) || (obj instanceof LazyField);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: w */
    public static <T extends b<T>> FieldSet<T> m13864w() {
        return new FieldSet<>();
    }

    /* JADX INFO: renamed from: a */
    public void m13865a(T t9, Object obj) {
        List arrayList;
        if (!t9.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m13880y(t9, obj);
        Object objM13868i = m13868i(t9);
        if (objM13868i == null) {
            arrayList = new ArrayList();
            this.f11947a.put(t9, arrayList);
        } else {
            arrayList = (List) objM13868i;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FieldSet<T> clone() {
        FieldSet<T> fieldSetM13864w = m13864w();
        for (int i9 = 0; i9 < this.f11947a.m13588k(); i9++) {
            Map.Entry<K, Object> entryM13587j = this.f11947a.m13587j(i9);
            fieldSetM13864w.m13879x((b) entryM13587j.getKey(), entryM13587j.getValue());
        }
        Iterator it = this.f11947a.m13590m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            fieldSetM13864w.m13879x((b) entry.getKey(), entry.getValue());
        }
        fieldSetM13864w.f11949c = this.f11949c;
        return fieldSetM13864w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.f11947a.equals(((FieldSet) obj).f11947a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public Iterator<Map.Entry<T, Object>> m13867g() {
        return this.f11949c ? new LazyField.c(this.f11947a.m13585h().iterator()) : this.f11947a.m13585h().iterator();
    }

    public int hashCode() {
        return this.f11947a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Object m13868i(T t9) {
        Object obj = this.f11947a.get(t9);
        return obj instanceof LazyField ? ((LazyField) obj).m13003f() : obj;
    }

    /* JADX INFO: renamed from: j */
    public int m13869j() {
        int iM13870k = 0;
        for (int i9 = 0; i9 < this.f11947a.m13588k(); i9++) {
            iM13870k += m13870k(this.f11947a.m13587j(i9));
        }
        Iterator it = this.f11947a.m13590m().iterator();
        while (it.hasNext()) {
            iM13870k += m13870k((Map.Entry) it.next());
        }
        return iM13870k;
    }

    /* JADX INFO: renamed from: k */
    public final int m13870k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.mo13882b() != WireFormat.c.MESSAGE || key.isRepeated() || key.isPacked()) {
            return m13859f(key, value);
        }
        return value instanceof LazyField ? CodedOutputStream.m13530z(entry.getKey().getNumber(), (LazyField) value) : CodedOutputStream.m13482D(entry.getKey().getNumber(), (MessageLite) value);
    }

    /* JADX INFO: renamed from: l */
    public int m13871l() {
        int iM13859f = 0;
        for (int i9 = 0; i9 < this.f11947a.m13588k(); i9++) {
            Map.Entry<K, Object> entryM13587j = this.f11947a.m13587j(i9);
            iM13859f += m13859f((b) entryM13587j.getKey(), entryM13587j.getValue());
        }
        Iterator it = this.f11947a.m13590m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM13859f += m13859f((b) entry.getKey(), entry.getValue());
        }
        return iM13859f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m13872m() {
        return this.f11947a.isEmpty();
    }

    /* JADX INFO: renamed from: n */
    public boolean m13873n() {
        return this.f11948b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m13874o() {
        for (int i9 = 0; i9 < this.f11947a.m13588k(); i9++) {
            if (!m13861p(this.f11947a.m13587j(i9))) {
                return false;
            }
        }
        Iterator it = this.f11947a.m13590m().iterator();
        while (it.hasNext()) {
            if (!m13861p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public Iterator<Map.Entry<T, Object>> m13875s() {
        return this.f11949c ? new LazyField.c(this.f11947a.entrySet().iterator()) : this.f11947a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: t */
    public void m13876t() {
        if (this.f11948b) {
            return;
        }
        for (int i9 = 0; i9 < this.f11947a.m13588k(); i9++) {
            Map.Entry<K, Object> entryM13587j = this.f11947a.m13587j(i9);
            if (entryM13587j.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) entryM13587j.getValue()).m13918F();
            }
        }
        this.f11947a.mo13593p();
        this.f11948b = true;
    }

    /* JADX INFO: renamed from: u */
    public void m13877u(FieldSet<T> fieldSet) {
        for (int i9 = 0; i9 < fieldSet.f11947a.m13588k(); i9++) {
            m13878v(fieldSet.f11947a.m13587j(i9));
        }
        Iterator it = fieldSet.f11947a.m13590m().iterator();
        while (it.hasNext()) {
            m13878v((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m13878v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField) {
            value = ((LazyField) value).m13003f();
        }
        if (key.isRepeated()) {
            Object objM13868i = m13868i(key);
            if (objM13868i == null) {
                objM13868i = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM13868i).add(m13856c(it.next()));
            }
            this.f11947a.put(key, objM13868i);
            return;
        }
        if (key.mo13882b() != WireFormat.c.MESSAGE) {
            this.f11947a.put(key, m13856c(value));
            return;
        }
        Object objM13868i2 = m13868i(key);
        if (objM13868i2 == null) {
            this.f11947a.put(key, m13856c(value));
        } else {
            this.f11947a.put(key, key.mo13883h(((MessageLite) objM13868i2).mo13079b(), (MessageLite) value).build());
        }
    }

    /* JADX INFO: renamed from: x */
    public void m13879x(T t9, Object obj) {
        if (!t9.isRepeated()) {
            m13880y(t9, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m13880y(t9, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField) {
            this.f11949c = true;
        }
        this.f11947a.put(t9, obj);
    }

    /* JADX INFO: renamed from: y */
    public final void m13880y(T t9, Object obj) {
        if (!m13863r(t9.mo13881a(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t9.getNumber()), t9.mo13881a().getJavaType(), obj.getClass().getName()));
        }
    }

    public FieldSet(boolean z9) {
        this(SmallSortedMap.m13582q(0));
        m13876t();
    }

    public FieldSet(SmallSortedMap<T, Object> smallSortedMap) {
        this.f11947a = smallSortedMap;
        m13876t();
    }
}
