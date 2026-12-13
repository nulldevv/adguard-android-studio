package p390k8;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p390k8.FieldSet2.b;

/* JADX INFO: renamed from: k8.h, reason: use source file name */
/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FieldSet2<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d */
    public static final FieldSet2 f36606d = new FieldSet2(true);

    /* JADX INFO: renamed from: b */
    public boolean f36608b;

    /* JADX INFO: renamed from: c */
    public boolean f36609c = false;

    /* JADX INFO: renamed from: a */
    public final SmallSortedMap2<FieldDescriptorType, Object> f36607a = SmallSortedMap2.m34144n(16);

    /* JADX INFO: renamed from: k8.h$a */
    /* JADX INFO: compiled from: FieldSet.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36610a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f36611b;

        static {
            int[] iArr = new int[WireFormat2.b.values().length];
            f36611b = iArr;
            try {
                iArr[WireFormat2.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36611b[WireFormat2.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36611b[WireFormat2.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36611b[WireFormat2.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36611b[WireFormat2.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36611b[WireFormat2.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36611b[WireFormat2.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36611b[WireFormat2.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36611b[WireFormat2.b.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36611b[WireFormat2.b.BYTES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36611b[WireFormat2.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36611b[WireFormat2.b.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f36611b[WireFormat2.b.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f36611b[WireFormat2.b.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f36611b[WireFormat2.b.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f36611b[WireFormat2.b.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f36611b[WireFormat2.b.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f36611b[WireFormat2.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat2.c.values().length];
            f36610a = iArr2;
            try {
                iArr2[WireFormat2.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f36610a[WireFormat2.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f36610a[WireFormat2.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f36610a[WireFormat2.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f36610a[WireFormat2.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f36610a[WireFormat2.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f36610a[WireFormat2.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f36610a[WireFormat2.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f36610a[WireFormat2.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: k8.h$b */
    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: a */
        WireFormat2.b mo34055a();

        /* JADX INFO: renamed from: b */
        WireFormat2.c mo34056b();

        /* JADX INFO: renamed from: g */
        MessageLite2.a mo34057g(MessageLite2.a aVar, MessageLite2 messageLite2);

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    public FieldSet2() {
    }

    /* JADX INFO: renamed from: d */
    public static int m34029d(WireFormat2.b bVar, int i10, Object obj) {
        int iM33950D = CodedOutputStream2.m33950D(i10);
        if (bVar == WireFormat2.b.GROUP) {
            iM33950D *= 2;
        }
        return iM33950D + m34030e(bVar, obj);
    }

    /* JADX INFO: renamed from: e */
    public static int m34030e(WireFormat2.b bVar, Object obj) {
        switch (a.f36611b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream2.m33962g(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream2.m33968m(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream2.m33972q(((Long) obj).longValue());
            case 4:
                return CodedOutputStream2.m33952F(((Long) obj).longValue());
            case 5:
                return CodedOutputStream2.m33971p(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream2.m33966k(((Long) obj).longValue());
            case 7:
                return CodedOutputStream2.m33965j(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream2.m33957b(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream2.m33949C((String) obj);
            case 10:
                return obj instanceof ByteString4 ? CodedOutputStream2.m33960e((ByteString4) obj) : CodedOutputStream2.m33958c((byte[]) obj);
            case 11:
                return CodedOutputStream2.m33951E(((Integer) obj).intValue());
            case 12:
                return CodedOutputStream2.m33979x(((Integer) obj).intValue());
            case 13:
                return CodedOutputStream2.m33980y(((Long) obj).longValue());
            case 14:
                return CodedOutputStream2.m33981z(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream2.m33948B(((Long) obj).longValue());
            case 16:
                return CodedOutputStream2.m33969n((MessageLite2) obj);
            case 17:
                return obj instanceof LazyField2 ? CodedOutputStream2.m33973r((LazyField2) obj) : CodedOutputStream2.m33975t((MessageLite2) obj);
            case 18:
                return obj instanceof Internal3.a ? CodedOutputStream2.m33964i(((Internal3.a) obj).getNumber()) : CodedOutputStream2.m33964i(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m34031f(b<?> bVar, Object obj) {
        WireFormat2.b bVarMo34055a = bVar.mo34055a();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return m34029d(bVarMo34055a, number, obj);
        }
        int iM34029d = 0;
        if (bVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM34029d += m34030e(bVarMo34055a, it.next());
            }
            return CodedOutputStream2.m33950D(number) + iM34029d + CodedOutputStream2.m33977v(iM34029d);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iM34029d += m34029d(bVarMo34055a, number, it2.next());
        }
        return iM34029d;
    }

    /* JADX INFO: renamed from: g */
    public static <T extends b<T>> FieldSet2<T> m34032g() {
        return f36606d;
    }

    /* JADX INFO: renamed from: l */
    public static int m34033l(WireFormat2.b bVar, boolean z9) {
        if (z9) {
            return 2;
        }
        return bVar.getWireType();
    }

    /* JADX INFO: renamed from: t */
    public static <T extends b<T>> FieldSet2<T> m34034t() {
        return new FieldSet2<>();
    }

    /* JADX INFO: renamed from: u */
    public static Object m34035u(CodedInputStream2 codedInputStream2, WireFormat2.b bVar, boolean z9) {
        switch (a.f36611b[bVar.ordinal()]) {
            case 1:
                return Double.valueOf(codedInputStream2.m33933m());
            case 2:
                return Float.valueOf(codedInputStream2.m33937q());
            case 3:
                return Long.valueOf(codedInputStream2.m33940t());
            case 4:
                return Long.valueOf(codedInputStream2.m33917M());
            case 5:
                return Integer.valueOf(codedInputStream2.m33939s());
            case 6:
                return Long.valueOf(codedInputStream2.m33936p());
            case 7:
                return Integer.valueOf(codedInputStream2.m33935o());
            case 8:
                return Boolean.valueOf(codedInputStream2.m33931k());
            case 9:
                return z9 ? codedInputStream2.m33914J() : codedInputStream2.m33913I();
            case 10:
                return codedInputStream2.m33932l();
            case 11:
                return Integer.valueOf(codedInputStream2.m33916L());
            case 12:
                return Integer.valueOf(codedInputStream2.m33909E());
            case 13:
                return Long.valueOf(codedInputStream2.m33910F());
            case 14:
                return Integer.valueOf(codedInputStream2.m33911G());
            case 15:
                return Long.valueOf(codedInputStream2.m33912H());
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    public static void m34036w(WireFormat2.b bVar, Object obj) {
        boolean z9;
        obj.getClass();
        switch (a.f36610a[bVar.getJavaType().ordinal()]) {
            case 1:
                z9 = obj instanceof Integer;
                if (z9) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 2:
                z9 = obj instanceof Long;
                if (z9) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 3:
                z9 = obj instanceof Float;
                if (z9) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 4:
                z9 = obj instanceof Double;
                if (z9) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 5:
                z9 = obj instanceof Boolean;
                if (z9) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 6:
                z9 = obj instanceof String;
                if (z9) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 7:
                if ((obj instanceof ByteString4) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 8:
                if ((obj instanceof Integer) || (obj instanceof Internal3.a)) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case 9:
                if ((obj instanceof MessageLite2) || (obj instanceof LazyField2)) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            default:
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m34037x(CodedOutputStream2 codedOutputStream2, WireFormat2.b bVar, int i10, Object obj) throws IOException {
        if (bVar == WireFormat2.b.GROUP) {
            codedOutputStream2.m33997Y(i10, (MessageLite2) obj);
        } else {
            codedOutputStream2.m34021w0(i10, m34033l(bVar, false));
            m34038y(codedOutputStream2, bVar, obj);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m34038y(CodedOutputStream2 codedOutputStream2, WireFormat2.b bVar, Object obj) throws IOException {
        switch (a.f36611b[bVar.ordinal()]) {
            case 1:
                codedOutputStream2.m33990R(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream2.m33996X(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream2.m34001c0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream2.m34024z0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream2.m34000b0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream2.m33994V(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream2.m33993U(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream2.m33985M(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream2.m34020v0((String) obj);
                break;
            case 10:
                if (!(obj instanceof ByteString4)) {
                    codedOutputStream2.m33986N((byte[]) obj);
                } else {
                    codedOutputStream2.m33988P((ByteString4) obj);
                }
                break;
            case 11:
                codedOutputStream2.m34023y0(((Integer) obj).intValue());
                break;
            case 12:
                codedOutputStream2.m34015q0(((Integer) obj).intValue());
                break;
            case 13:
                codedOutputStream2.m34016r0(((Long) obj).longValue());
                break;
            case 14:
                codedOutputStream2.m34017s0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream2.m34019u0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream2.m33998Z((MessageLite2) obj);
                break;
            case 17:
                codedOutputStream2.m34003e0((MessageLite2) obj);
                break;
            case 18:
                if (!(obj instanceof Internal3.a)) {
                    codedOutputStream2.m33992T(((Integer) obj).intValue());
                } else {
                    codedOutputStream2.m33992T(((Internal3.a) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m34039z(b<?> bVar, Object obj, CodedOutputStream2 codedOutputStream2) throws IOException {
        WireFormat2.b bVarMo34055a = bVar.mo34055a();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            if (obj instanceof LazyField2) {
                m34037x(codedOutputStream2, bVarMo34055a, number, ((LazyField2) obj).m34103e());
                return;
            } else {
                m34037x(codedOutputStream2, bVarMo34055a, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!bVar.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m34037x(codedOutputStream2, bVarMo34055a, number, it.next());
            }
            return;
        }
        codedOutputStream2.m34021w0(number, 2);
        Iterator it2 = list.iterator();
        int iM34030e = 0;
        while (it2.hasNext()) {
            iM34030e += m34030e(bVarMo34055a, it2.next());
        }
        codedOutputStream2.m34013o0(iM34030e);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            m34038y(codedOutputStream2, bVarMo34055a, it3.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34040a(FieldDescriptorType fielddescriptortype, Object obj) {
        List arrayList;
        if (!fielddescriptortype.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m34036w(fielddescriptortype.mo34055a(), obj);
        Object objM34043h = m34043h(fielddescriptortype);
        if (objM34043h == null) {
            arrayList = new ArrayList();
            this.f36607a.m34154o(fielddescriptortype, arrayList);
        } else {
            arrayList = (List) objM34043h;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FieldSet2<FieldDescriptorType> clone() {
        FieldSet2<FieldDescriptorType> fieldSet2M34034t = m34034t();
        for (int i10 = 0; i10 < this.f36607a.m34149i(); i10++) {
            Map.Entry<K, Object> entryM34148h = this.f36607a.m34148h(i10);
            fieldSet2M34034t.m34054v((b) entryM34148h.getKey(), entryM34148h.getValue());
        }
        Iterator it = this.f36607a.m34150j().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            fieldSet2M34034t.m34054v((b) entry.getKey(), entry.getValue());
        }
        fieldSet2M34034t.f36609c = this.f36609c;
        return fieldSet2M34034t;
    }

    /* JADX INFO: renamed from: c */
    public final Object m34042c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: h */
    public Object m34043h(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f36607a.get(fielddescriptortype);
        return obj instanceof LazyField2 ? ((LazyField2) obj).m34103e() : obj;
    }

    /* JADX INFO: renamed from: i */
    public Object m34044i(FieldDescriptorType fielddescriptortype, int i10) {
        if (!fielddescriptortype.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM34043h = m34043h(fielddescriptortype);
        if (objM34043h != null) {
            return ((List) objM34043h).get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: j */
    public int m34045j(FieldDescriptorType fielddescriptortype) {
        if (!fielddescriptortype.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM34043h = m34043h(fielddescriptortype);
        if (objM34043h == null) {
            return 0;
        }
        return ((List) objM34043h).size();
    }

    /* JADX INFO: renamed from: k */
    public int m34046k() {
        int iM34031f = 0;
        for (int i10 = 0; i10 < this.f36607a.m34149i(); i10++) {
            Map.Entry<K, Object> entryM34148h = this.f36607a.m34148h(i10);
            iM34031f += m34031f((b) entryM34148h.getKey(), entryM34148h.getValue());
        }
        Iterator it = this.f36607a.m34150j().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM34031f += m34031f((b) entry.getKey(), entry.getValue());
        }
        return iM34031f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m34047m(FieldDescriptorType fielddescriptortype) {
        if (fielddescriptortype.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f36607a.get(fielddescriptortype) != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m34048n() {
        for (int i10 = 0; i10 < this.f36607a.m34149i(); i10++) {
            if (!m34049o(this.f36607a.m34148h(i10))) {
                return false;
            }
        }
        Iterator it = this.f36607a.m34150j().iterator();
        while (it.hasNext()) {
            if (!m34049o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m34049o(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.mo34056b() == WireFormat2.c.MESSAGE) {
            if (key.isRepeated()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((MessageLite2) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof MessageLite2)) {
                    if (value instanceof LazyField2) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((MessageLite2) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public Iterator<Map.Entry<FieldDescriptorType, Object>> m34050p() {
        return this.f36609c ? new LazyField2.c(this.f36607a.entrySet().iterator()) : this.f36607a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: q */
    public void m34051q() {
        if (this.f36608b) {
            return;
        }
        this.f36607a.mo34153m();
        this.f36608b = true;
    }

    /* JADX INFO: renamed from: r */
    public void m34052r(FieldSet2<FieldDescriptorType> fieldSet2) {
        for (int i10 = 0; i10 < fieldSet2.f36607a.m34149i(); i10++) {
            m34053s(fieldSet2.f36607a.m34148h(i10));
        }
        Iterator it = fieldSet2.f36607a.m34150j().iterator();
        while (it.hasNext()) {
            m34053s((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m34053s(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField2) {
            value = ((LazyField2) value).m34103e();
        }
        if (key.isRepeated()) {
            Object objM34043h = m34043h(key);
            if (objM34043h == null) {
                objM34043h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM34043h).add(m34042c(it.next()));
            }
            this.f36607a.m34154o(key, objM34043h);
            return;
        }
        if (key.mo34056b() != WireFormat2.c.MESSAGE) {
            this.f36607a.m34154o(key, m34042c(value));
            return;
        }
        Object objM34043h2 = m34043h(key);
        if (objM34043h2 == null) {
            this.f36607a.m34154o(key, m34042c(value));
        } else {
            this.f36607a.m34154o(key, key.mo34057g(((MessageLite2) objM34043h2).mo26450b(), (MessageLite2) value).build());
        }
    }

    /* JADX INFO: renamed from: v */
    public void m34054v(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.isRepeated()) {
            m34036w(fielddescriptortype.mo34055a(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m34036w(fielddescriptortype.mo34055a(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField2) {
            this.f36609c = true;
        }
        this.f36607a.m34154o(fielddescriptortype, obj);
    }

    public FieldSet2(boolean z9) {
        m34051q();
    }
}
