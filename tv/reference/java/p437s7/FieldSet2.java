package p437s7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p437s7.FieldSet2.b;

/* JADX INFO: renamed from: s7.h, reason: use source file name */
/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FieldSet2<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d */
    public static final FieldSet2 f20285d = new FieldSet2(true);

    /* JADX INFO: renamed from: b */
    public boolean f20287b;

    /* JADX INFO: renamed from: c */
    public boolean f20288c = false;

    /* JADX INFO: renamed from: a */
    public final SmallSortedMap2<FieldDescriptorType, Object> f20286a = SmallSortedMap2.m24204n(16);

    /* JADX INFO: renamed from: s7.h$a */
    /* JADX INFO: compiled from: FieldSet.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20289a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f20290b;

        static {
            int[] iArr = new int[WireFormat2.b.values().length];
            f20290b = iArr;
            try {
                iArr[WireFormat2.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20290b[WireFormat2.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20290b[WireFormat2.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20290b[WireFormat2.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20290b[WireFormat2.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20290b[WireFormat2.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20290b[WireFormat2.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20290b[WireFormat2.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20290b[WireFormat2.b.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20290b[WireFormat2.b.BYTES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20290b[WireFormat2.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20290b[WireFormat2.b.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20290b[WireFormat2.b.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20290b[WireFormat2.b.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20290b[WireFormat2.b.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f20290b[WireFormat2.b.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f20290b[WireFormat2.b.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f20290b[WireFormat2.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat2.c.values().length];
            f20289a = iArr2;
            try {
                iArr2[WireFormat2.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f20289a[WireFormat2.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f20289a[WireFormat2.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f20289a[WireFormat2.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f20289a[WireFormat2.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f20289a[WireFormat2.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f20289a[WireFormat2.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f20289a[WireFormat2.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f20289a[WireFormat2.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: s7.h$b */
    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: a */
        WireFormat2.b mo24115a();

        /* JADX INFO: renamed from: b */
        WireFormat2.c mo24116b();

        /* JADX INFO: renamed from: c */
        MessageLite2.a mo24117c(MessageLite2.a aVar, MessageLite2 messageLite2);

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    public FieldSet2() {
    }

    /* JADX INFO: renamed from: d */
    public static int m24089d(WireFormat2.b bVar, int i9, Object obj) {
        int iM24010D = CodedOutputStream2.m24010D(i9);
        if (bVar == WireFormat2.b.GROUP) {
            iM24010D *= 2;
        }
        return iM24010D + m24090e(bVar, obj);
    }

    /* JADX INFO: renamed from: e */
    public static int m24090e(WireFormat2.b bVar, Object obj) {
        switch (a.f20290b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream2.m24022g(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream2.m24028m(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream2.m24032q(((Long) obj).longValue());
            case 4:
                return CodedOutputStream2.m24012F(((Long) obj).longValue());
            case 5:
                return CodedOutputStream2.m24031p(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream2.m24026k(((Long) obj).longValue());
            case 7:
                return CodedOutputStream2.m24025j(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream2.m24017b(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream2.m24009C((String) obj);
            case 10:
                return obj instanceof ByteString4 ? CodedOutputStream2.m24020e((ByteString4) obj) : CodedOutputStream2.m24018c((byte[]) obj);
            case 11:
                return CodedOutputStream2.m24011E(((Integer) obj).intValue());
            case 12:
                return CodedOutputStream2.m24039x(((Integer) obj).intValue());
            case 13:
                return CodedOutputStream2.m24040y(((Long) obj).longValue());
            case 14:
                return CodedOutputStream2.m24041z(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream2.m24008B(((Long) obj).longValue());
            case 16:
                return CodedOutputStream2.m24029n((MessageLite2) obj);
            case 17:
                return obj instanceof LazyField2 ? CodedOutputStream2.m24033r((LazyField2) obj) : CodedOutputStream2.m24035t((MessageLite2) obj);
            case 18:
                return obj instanceof Internal3.a ? CodedOutputStream2.m24024i(((Internal3.a) obj).getNumber()) : CodedOutputStream2.m24024i(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m24091f(b<?> bVar, Object obj) {
        WireFormat2.b bVarMo24115a = bVar.mo24115a();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return m24089d(bVarMo24115a, number, obj);
        }
        int iM24089d = 0;
        if (bVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM24089d += m24090e(bVarMo24115a, it.next());
            }
            return CodedOutputStream2.m24010D(number) + iM24089d + CodedOutputStream2.m24037v(iM24089d);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iM24089d += m24089d(bVarMo24115a, number, it2.next());
        }
        return iM24089d;
    }

    /* JADX INFO: renamed from: g */
    public static <T extends b<T>> FieldSet2<T> m24092g() {
        return f20285d;
    }

    /* JADX INFO: renamed from: l */
    public static int m24093l(WireFormat2.b bVar, boolean z9) {
        if (z9) {
            return 2;
        }
        return bVar.getWireType();
    }

    /* JADX INFO: renamed from: t */
    public static <T extends b<T>> FieldSet2<T> m24094t() {
        return new FieldSet2<>();
    }

    /* JADX INFO: renamed from: u */
    public static Object m24095u(CodedInputStream2 codedInputStream2, WireFormat2.b bVar, boolean z9) {
        switch (a.f20290b[bVar.ordinal()]) {
            case 1:
                return Double.valueOf(codedInputStream2.m23993m());
            case 2:
                return Float.valueOf(codedInputStream2.m23997q());
            case 3:
                return Long.valueOf(codedInputStream2.m24000t());
            case 4:
                return Long.valueOf(codedInputStream2.m23977M());
            case 5:
                return Integer.valueOf(codedInputStream2.m23999s());
            case 6:
                return Long.valueOf(codedInputStream2.m23996p());
            case 7:
                return Integer.valueOf(codedInputStream2.m23995o());
            case 8:
                return Boolean.valueOf(codedInputStream2.m23991k());
            case 9:
                return z9 ? codedInputStream2.m23974J() : codedInputStream2.m23973I();
            case 10:
                return codedInputStream2.m23992l();
            case 11:
                return Integer.valueOf(codedInputStream2.m23976L());
            case 12:
                return Integer.valueOf(codedInputStream2.m23969E());
            case 13:
                return Long.valueOf(codedInputStream2.m23970F());
            case 14:
                return Integer.valueOf(codedInputStream2.m23971G());
            case 15:
                return Long.valueOf(codedInputStream2.m23972H());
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
    public static void m24096w(WireFormat2.b bVar, Object obj) {
        boolean z9;
        obj.getClass();
        switch (a.f20289a[bVar.getJavaType().ordinal()]) {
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
    public static void m24097x(CodedOutputStream2 codedOutputStream2, WireFormat2.b bVar, int i9, Object obj) throws IOException {
        if (bVar == WireFormat2.b.GROUP) {
            codedOutputStream2.m24057Y(i9, (MessageLite2) obj);
        } else {
            codedOutputStream2.m24081w0(i9, m24093l(bVar, false));
            m24098y(codedOutputStream2, bVar, obj);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m24098y(CodedOutputStream2 codedOutputStream2, WireFormat2.b bVar, Object obj) throws IOException {
        switch (a.f20290b[bVar.ordinal()]) {
            case 1:
                codedOutputStream2.m24050R(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream2.m24056X(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream2.m24061c0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream2.m24084z0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream2.m24060b0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream2.m24054V(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream2.m24053U(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream2.m24045M(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream2.m24080v0((String) obj);
                break;
            case 10:
                if (!(obj instanceof ByteString4)) {
                    codedOutputStream2.m24046N((byte[]) obj);
                } else {
                    codedOutputStream2.m24048P((ByteString4) obj);
                }
                break;
            case 11:
                codedOutputStream2.m24083y0(((Integer) obj).intValue());
                break;
            case 12:
                codedOutputStream2.m24075q0(((Integer) obj).intValue());
                break;
            case 13:
                codedOutputStream2.m24076r0(((Long) obj).longValue());
                break;
            case 14:
                codedOutputStream2.m24077s0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream2.m24079u0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream2.m24058Z((MessageLite2) obj);
                break;
            case 17:
                codedOutputStream2.m24063e0((MessageLite2) obj);
                break;
            case 18:
                if (!(obj instanceof Internal3.a)) {
                    codedOutputStream2.m24052T(((Integer) obj).intValue());
                } else {
                    codedOutputStream2.m24052T(((Internal3.a) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m24099z(b<?> bVar, Object obj, CodedOutputStream2 codedOutputStream2) throws IOException {
        WireFormat2.b bVarMo24115a = bVar.mo24115a();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            if (obj instanceof LazyField2) {
                m24097x(codedOutputStream2, bVarMo24115a, number, ((LazyField2) obj).m24163e());
                return;
            } else {
                m24097x(codedOutputStream2, bVarMo24115a, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!bVar.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m24097x(codedOutputStream2, bVarMo24115a, number, it.next());
            }
            return;
        }
        codedOutputStream2.m24081w0(number, 2);
        Iterator it2 = list.iterator();
        int iM24090e = 0;
        while (it2.hasNext()) {
            iM24090e += m24090e(bVarMo24115a, it2.next());
        }
        codedOutputStream2.m24073o0(iM24090e);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            m24098y(codedOutputStream2, bVarMo24115a, it3.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24100a(FieldDescriptorType fielddescriptortype, Object obj) {
        List arrayList;
        if (!fielddescriptortype.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m24096w(fielddescriptortype.mo24115a(), obj);
        Object objM24103h = m24103h(fielddescriptortype);
        if (objM24103h == null) {
            arrayList = new ArrayList();
            this.f20286a.m24214o(fielddescriptortype, arrayList);
        } else {
            arrayList = (List) objM24103h;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FieldSet2<FieldDescriptorType> clone() {
        FieldSet2<FieldDescriptorType> fieldSet2M24094t = m24094t();
        for (int i9 = 0; i9 < this.f20286a.m24209i(); i9++) {
            Map.Entry<K, Object> entryM24208h = this.f20286a.m24208h(i9);
            fieldSet2M24094t.m24114v((b) entryM24208h.getKey(), entryM24208h.getValue());
        }
        Iterator it = this.f20286a.m24210j().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            fieldSet2M24094t.m24114v((b) entry.getKey(), entry.getValue());
        }
        fieldSet2M24094t.f20288c = this.f20288c;
        return fieldSet2M24094t;
    }

    /* JADX INFO: renamed from: c */
    public final Object m24102c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: h */
    public Object m24103h(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f20286a.get(fielddescriptortype);
        return obj instanceof LazyField2 ? ((LazyField2) obj).m24163e() : obj;
    }

    /* JADX INFO: renamed from: i */
    public Object m24104i(FieldDescriptorType fielddescriptortype, int i9) {
        if (!fielddescriptortype.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM24103h = m24103h(fielddescriptortype);
        if (objM24103h != null) {
            return ((List) objM24103h).get(i9);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: j */
    public int m24105j(FieldDescriptorType fielddescriptortype) {
        if (!fielddescriptortype.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM24103h = m24103h(fielddescriptortype);
        if (objM24103h == null) {
            return 0;
        }
        return ((List) objM24103h).size();
    }

    /* JADX INFO: renamed from: k */
    public int m24106k() {
        int iM24091f = 0;
        for (int i9 = 0; i9 < this.f20286a.m24209i(); i9++) {
            Map.Entry<K, Object> entryM24208h = this.f20286a.m24208h(i9);
            iM24091f += m24091f((b) entryM24208h.getKey(), entryM24208h.getValue());
        }
        Iterator it = this.f20286a.m24210j().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM24091f += m24091f((b) entry.getKey(), entry.getValue());
        }
        return iM24091f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m24107m(FieldDescriptorType fielddescriptortype) {
        if (fielddescriptortype.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f20286a.get(fielddescriptortype) != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m24108n() {
        for (int i9 = 0; i9 < this.f20286a.m24209i(); i9++) {
            if (!m24109o(this.f20286a.m24208h(i9))) {
                return false;
            }
        }
        Iterator it = this.f20286a.m24210j().iterator();
        while (it.hasNext()) {
            if (!m24109o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m24109o(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.mo24116b() == WireFormat2.c.MESSAGE) {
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
    public Iterator<Map.Entry<FieldDescriptorType, Object>> m24110p() {
        return this.f20288c ? new LazyField2.c(this.f20286a.entrySet().iterator()) : this.f20286a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: q */
    public void m24111q() {
        if (this.f20287b) {
            return;
        }
        this.f20286a.mo24213m();
        this.f20287b = true;
    }

    /* JADX INFO: renamed from: r */
    public void m24112r(FieldSet2<FieldDescriptorType> fieldSet2) {
        for (int i9 = 0; i9 < fieldSet2.f20286a.m24209i(); i9++) {
            m24113s(fieldSet2.f20286a.m24208h(i9));
        }
        Iterator it = fieldSet2.f20286a.m24210j().iterator();
        while (it.hasNext()) {
            m24113s((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m24113s(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField2) {
            value = ((LazyField2) value).m24163e();
        }
        if (key.isRepeated()) {
            Object objM24103h = m24103h(key);
            if (objM24103h == null) {
                objM24103h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM24103h).add(m24102c(it.next()));
            }
            this.f20286a.m24214o(key, objM24103h);
            return;
        }
        if (key.mo24116b() != WireFormat2.c.MESSAGE) {
            this.f20286a.m24214o(key, m24102c(value));
            return;
        }
        Object objM24103h2 = m24103h(key);
        if (objM24103h2 == null) {
            this.f20286a.m24214o(key, m24102c(value));
        } else {
            this.f20286a.m24214o(key, key.mo24117c(((MessageLite2) objM24103h2).mo20063b(), (MessageLite2) value).build());
        }
    }

    /* JADX INFO: renamed from: v */
    public void m24114v(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.isRepeated()) {
            m24096w(fielddescriptortype.mo24115a(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m24096w(fielddescriptortype.mo24115a(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField2) {
            this.f20288c = true;
        }
        this.f20286a.m24214o(fielddescriptortype, obj);
    }

    public FieldSet2(boolean z9) {
        m24111q();
    }
}
