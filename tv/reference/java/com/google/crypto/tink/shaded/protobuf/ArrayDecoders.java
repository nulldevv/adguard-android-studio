package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e, reason: use source file name */
/* JADX INFO: compiled from: ArrayDecoders.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ArrayDecoders {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    /* JADX INFO: compiled from: ArrayDecoders.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11800a;

        static {
            int[] iArr = new int[WireFormat.b.values().length];
            f11800a = iArr;
            try {
                iArr[WireFormat.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11800a[WireFormat.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11800a[WireFormat.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11800a[WireFormat.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11800a[WireFormat.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11800a[WireFormat.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11800a[WireFormat.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11800a[WireFormat.b.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11800a[WireFormat.b.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11800a[WireFormat.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11800a[WireFormat.b.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11800a[WireFormat.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11800a[WireFormat.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11800a[WireFormat.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11800a[WireFormat.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11800a[WireFormat.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11800a[WireFormat.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11800a[WireFormat.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$b */
    /* JADX INFO: compiled from: ArrayDecoders.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f11801a;

        /* JADX INFO: renamed from: b */
        public long f11802b;

        /* JADX INFO: renamed from: c */
        public Object f11803c;

        /* JADX INFO: renamed from: d */
        public final ExtensionRegistryLite f11804d;

        public b(ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            this.f11804d = extensionRegistryLite;
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m13211A(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM13219I = m13219I(bArr, i10, bVar);
        intArrayList.m13957d(CodedInputStream.m13346b(bVar.f11801a));
        while (iM13219I < i11) {
            int iM13219I2 = m13219I(bArr, iM13219I, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13219I = m13219I(bArr, iM13219I2, bVar);
            intArrayList.m13957d(CodedInputStream.m13346b(bVar.f11801a));
        }
        return iM13219I;
    }

    /* JADX INFO: renamed from: B */
    public static int m13212B(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM13222L = m13222L(bArr, i10, bVar);
        longArrayList.m13034e(CodedInputStream.m13347c(bVar.f11802b));
        while (iM13222L < i11) {
            int iM13219I = m13219I(bArr, iM13222L, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13222L = m13222L(bArr, iM13219I, bVar);
            longArrayList.m13034e(CodedInputStream.m13347c(bVar.f11802b));
        }
        return iM13222L;
    }

    /* JADX INFO: renamed from: C */
    public static int m13213C(byte[] bArr, int i9, b bVar) throws InvalidProtocolBufferException {
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.m12995g();
        }
        if (i10 == 0) {
            bVar.f11803c = "";
            return iM13219I;
        }
        bVar.f11803c = new String(bArr, iM13219I, i10, Internal2.f11735b);
        return iM13219I + i10;
    }

    /* JADX INFO: renamed from: D */
    public static int m13214D(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM13219I = m13219I(bArr, i10, bVar);
        int i12 = bVar.f11801a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.m12995g();
        }
        if (i12 == 0) {
            iVar.add("");
        } else {
            iVar.add(new String(bArr, iM13219I, i12, Internal2.f11735b));
            iM13219I += i12;
        }
        while (iM13219I < i11) {
            int iM13219I2 = m13219I(bArr, iM13219I, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13219I = m13219I(bArr, iM13219I2, bVar);
            int i13 = bVar.f11801a;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            if (i13 == 0) {
                iVar.add("");
            } else {
                iVar.add(new String(bArr, iM13219I, i13, Internal2.f11735b));
                iM13219I += i13;
            }
        }
        return iM13219I;
    }

    /* JADX INFO: renamed from: E */
    public static int m13215E(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM13219I = m13219I(bArr, i10, bVar);
        int i12 = bVar.f11801a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.m12995g();
        }
        if (i12 == 0) {
            iVar.add("");
        } else {
            int i13 = iM13219I + i12;
            if (!Utf82.m13827n(bArr, iM13219I, i13)) {
                throw InvalidProtocolBufferException.m12992d();
            }
            iVar.add(new String(bArr, iM13219I, i12, Internal2.f11735b));
            iM13219I = i13;
        }
        while (iM13219I < i11) {
            int iM13219I2 = m13219I(bArr, iM13219I, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13219I = m13219I(bArr, iM13219I2, bVar);
            int i14 = bVar.f11801a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            if (i14 == 0) {
                iVar.add("");
            } else {
                int i15 = iM13219I + i14;
                if (!Utf82.m13827n(bArr, iM13219I, i15)) {
                    throw InvalidProtocolBufferException.m12992d();
                }
                iVar.add(new String(bArr, iM13219I, i14, Internal2.f11735b));
                iM13219I = i15;
            }
        }
        return iM13219I;
    }

    /* JADX INFO: renamed from: F */
    public static int m13216F(byte[] bArr, int i9, b bVar) throws InvalidProtocolBufferException {
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.m12995g();
        }
        if (i10 == 0) {
            bVar.f11803c = "";
            return iM13219I;
        }
        bVar.f11803c = Utf82.m13818e(bArr, iM13219I, i10);
        return iM13219I + i10;
    }

    /* JADX INFO: renamed from: G */
    public static int m13217G(int i9, byte[] bArr, int i10, int i11, UnknownFieldSetLite unknownFieldSetLite, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.m13884a(i9) == 0) {
            throw InvalidProtocolBufferException.m12991c();
        }
        int iM13885b = WireFormat.m13885b(i9);
        if (iM13885b == 0) {
            int iM13222L = m13222L(bArr, i10, bVar);
            unknownFieldSetLite.m13709n(i9, Long.valueOf(bVar.f11802b));
            return iM13222L;
        }
        if (iM13885b == 1) {
            unknownFieldSetLite.m13709n(i9, Long.valueOf(m13236j(bArr, i10)));
            return i10 + 8;
        }
        if (iM13885b == 2) {
            int iM13219I = m13219I(bArr, i10, bVar);
            int i12 = bVar.f11801a;
            if (i12 < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            if (i12 > bArr.length - iM13219I) {
                throw InvalidProtocolBufferException.m12999m();
            }
            if (i12 == 0) {
                unknownFieldSetLite.m13709n(i9, ByteString.f11815i);
            } else {
                unknownFieldSetLite.m13709n(i9, ByteString.m13320g(bArr, iM13219I, i12));
            }
            return iM13219I + i12;
        }
        if (iM13885b != 3) {
            if (iM13885b != 5) {
                throw InvalidProtocolBufferException.m12991c();
            }
            unknownFieldSetLite.m13709n(i9, Integer.valueOf(m13234h(bArr, i10)));
            return i10 + 4;
        }
        UnknownFieldSetLite unknownFieldSetLiteM13698k = UnknownFieldSetLite.m13698k();
        int i13 = (i9 & (-8)) | 4;
        int i14 = 0;
        while (i10 < i11) {
            int iM13219I2 = m13219I(bArr, i10, bVar);
            int i15 = bVar.f11801a;
            if (i15 == i13) {
                i14 = i15;
                i10 = iM13219I2;
                break;
            }
            i14 = i15;
            i10 = m13217G(i15, bArr, iM13219I2, i11, unknownFieldSetLiteM13698k, bVar);
        }
        if (i10 > i11 || i14 != i13) {
            throw InvalidProtocolBufferException.m12996h();
        }
        unknownFieldSetLite.m13709n(i9, unknownFieldSetLiteM13698k);
        return i10;
    }

    /* JADX INFO: renamed from: H */
    public static int m13218H(int i9, byte[] bArr, int i10, b bVar) {
        int i11 = i9 & 127;
        int i12 = i10 + 1;
        byte b9 = bArr[i10];
        if (b9 >= 0) {
            bVar.f11801a = i11 | (b9 << 7);
            return i12;
        }
        int i13 = i11 | ((b9 & 127) << 7);
        int i14 = i10 + 2;
        byte b10 = bArr[i12];
        if (b10 >= 0) {
            bVar.f11801a = i13 | (b10 << 14);
            return i14;
        }
        int i15 = i13 | ((b10 & 127) << 14);
        int i16 = i10 + 3;
        byte b11 = bArr[i14];
        if (b11 >= 0) {
            bVar.f11801a = i15 | (b11 << 21);
            return i16;
        }
        int i17 = i15 | ((b11 & 127) << 21);
        int i18 = i10 + 4;
        byte b12 = bArr[i16];
        if (b12 >= 0) {
            bVar.f11801a = i17 | (b12 << 28);
            return i18;
        }
        int i19 = i17 | ((b12 & 127) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                bVar.f11801a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    /* JADX INFO: renamed from: I */
    public static int m13219I(byte[] bArr, int i9, b bVar) {
        int i10 = i9 + 1;
        byte b9 = bArr[i9];
        if (b9 < 0) {
            return m13218H(b9, bArr, i10, bVar);
        }
        bVar.f11801a = b9;
        return i10;
    }

    /* JADX INFO: renamed from: J */
    public static int m13220J(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM13219I = m13219I(bArr, i10, bVar);
        intArrayList.m13957d(bVar.f11801a);
        while (iM13219I < i11) {
            int iM13219I2 = m13219I(bArr, iM13219I, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13219I = m13219I(bArr, iM13219I2, bVar);
            intArrayList.m13957d(bVar.f11801a);
        }
        return iM13219I;
    }

    /* JADX INFO: renamed from: K */
    public static int m13221K(long j9, byte[] bArr, int i9, b bVar) {
        int i10 = i9 + 1;
        byte b9 = bArr[i9];
        long j10 = (j9 & 127) | (((long) (b9 & 127)) << 7);
        int i11 = 7;
        while (b9 < 0) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            i11 += 7;
            j10 |= ((long) (b10 & 127)) << i11;
            i10 = i12;
            b9 = b10;
        }
        bVar.f11802b = j10;
        return i10;
    }

    /* JADX INFO: renamed from: L */
    public static int m13222L(byte[] bArr, int i9, b bVar) {
        int i10 = i9 + 1;
        long j9 = bArr[i9];
        if (j9 < 0) {
            return m13221K(j9, bArr, i10, bVar);
        }
        bVar.f11802b = j9;
        return i10;
    }

    /* JADX INFO: renamed from: M */
    public static int m13223M(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM13222L = m13222L(bArr, i10, bVar);
        longArrayList.m13034e(bVar.f11802b);
        while (iM13222L < i11) {
            int iM13219I = m13219I(bArr, iM13222L, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13222L = m13222L(bArr, iM13219I, bVar);
            longArrayList.m13034e(bVar.f11802b);
        }
        return iM13222L;
    }

    /* JADX INFO: renamed from: N */
    public static int m13224N(Object obj, Schema schema, byte[] bArr, int i9, int i10, int i11, b bVar) {
        int iM13146g0 = ((MessageSchema) schema).m13146g0(obj, bArr, i9, i10, i11, bVar);
        bVar.f11803c = obj;
        return iM13146g0;
    }

    /* JADX INFO: renamed from: O */
    public static int m13225O(Object obj, Schema schema, byte[] bArr, int i9, int i10, b bVar) throws InvalidProtocolBufferException {
        int iM13218H = i9 + 1;
        int i11 = bArr[i9];
        if (i11 < 0) {
            iM13218H = m13218H(i11, bArr, iM13218H, bVar);
            i11 = bVar.f11801a;
        }
        int i12 = iM13218H;
        if (i11 < 0 || i11 > i10 - i12) {
            throw InvalidProtocolBufferException.m12999m();
        }
        int i13 = i11 + i12;
        schema.mo13140d(obj, bArr, i12, i13, bVar);
        bVar.f11803c = obj;
        return i13;
    }

    /* JADX INFO: renamed from: P */
    public static int m13226P(int i9, byte[] bArr, int i10, int i11, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.m13884a(i9) == 0) {
            throw InvalidProtocolBufferException.m12991c();
        }
        int iM13885b = WireFormat.m13885b(i9);
        if (iM13885b == 0) {
            return m13222L(bArr, i10, bVar);
        }
        if (iM13885b == 1) {
            return i10 + 8;
        }
        if (iM13885b == 2) {
            return m13219I(bArr, i10, bVar) + bVar.f11801a;
        }
        if (iM13885b != 3) {
            if (iM13885b == 5) {
                return i10 + 4;
            }
            throw InvalidProtocolBufferException.m12991c();
        }
        int i12 = (i9 & (-8)) | 4;
        int i13 = 0;
        while (i10 < i11) {
            i10 = m13219I(bArr, i10, bVar);
            i13 = bVar.f11801a;
            if (i13 == i12) {
                break;
            }
            i10 = m13226P(i13, bArr, i10, i11, bVar);
        }
        if (i10 > i11 || i13 != i12) {
            throw InvalidProtocolBufferException.m12996h();
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static int m13227a(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        BooleanArrayList booleanArrayList = (BooleanArrayList) iVar;
        int iM13222L = m13222L(bArr, i10, bVar);
        booleanArrayList.m13261e(bVar.f11802b != 0);
        while (iM13222L < i11) {
            int iM13219I = m13219I(bArr, iM13222L, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13222L = m13222L(bArr, iM13219I, bVar);
            booleanArrayList.m13261e(bVar.f11802b != 0);
        }
        return iM13222L;
    }

    /* JADX INFO: renamed from: b */
    public static int m13228b(byte[] bArr, int i9, b bVar) throws InvalidProtocolBufferException {
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.m12995g();
        }
        if (i10 > bArr.length - iM13219I) {
            throw InvalidProtocolBufferException.m12999m();
        }
        if (i10 == 0) {
            bVar.f11803c = ByteString.f11815i;
            return iM13219I;
        }
        bVar.f11803c = ByteString.m13320g(bArr, iM13219I, i10);
        return iM13219I + i10;
    }

    /* JADX INFO: renamed from: c */
    public static int m13229c(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM13219I = m13219I(bArr, i10, bVar);
        int i12 = bVar.f11801a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.m12995g();
        }
        if (i12 > bArr.length - iM13219I) {
            throw InvalidProtocolBufferException.m12999m();
        }
        if (i12 == 0) {
            iVar.add(ByteString.f11815i);
        } else {
            iVar.add(ByteString.m13320g(bArr, iM13219I, i12));
            iM13219I += i12;
        }
        while (iM13219I < i11) {
            int iM13219I2 = m13219I(bArr, iM13219I, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13219I = m13219I(bArr, iM13219I2, bVar);
            int i13 = bVar.f11801a;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            if (i13 > bArr.length - iM13219I) {
                throw InvalidProtocolBufferException.m12999m();
            }
            if (i13 == 0) {
                iVar.add(ByteString.f11815i);
            } else {
                iVar.add(ByteString.m13320g(bArr, iM13219I, i13));
                iM13219I += i13;
            }
        }
        return iM13219I;
    }

    /* JADX INFO: renamed from: d */
    public static double m13230d(byte[] bArr, int i9) {
        return Double.longBitsToDouble(m13236j(bArr, i9));
    }

    /* JADX INFO: renamed from: e */
    public static int m13231e(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        DoubleArrayList doubleArrayList = (DoubleArrayList) iVar;
        doubleArrayList.m13656d(m13230d(bArr, i10));
        int i12 = i10 + 8;
        while (i12 < i11) {
            int iM13219I = m13219I(bArr, i12, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            doubleArrayList.m13656d(m13230d(bArr, iM13219I));
            i12 = iM13219I + 8;
        }
        return i12;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: f */
    public static int m13232f(int i9, byte[] bArr, int i10, int i11, GeneratedMessageLite.c<?, ?> cVar, GeneratedMessageLite.e<?, ?> eVar, UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> unknownFieldSchema, b bVar) throws InvalidProtocolBufferException {
        FieldSet<GeneratedMessageLite.d> fieldSet = cVar.extensions;
        int i12 = i9 >>> 3;
        if (eVar.f11972b.isRepeated() && eVar.f11972b.isPacked()) {
            switch (a.f11800a[eVar.m13949a().ordinal()]) {
                case 1:
                    DoubleArrayList doubleArrayList = new DoubleArrayList();
                    int iM13245s = m13245s(bArr, i10, doubleArrayList, bVar);
                    fieldSet.m13879x(eVar.f11972b, doubleArrayList);
                    return iM13245s;
                case 2:
                    FloatArrayList floatArrayList = new FloatArrayList();
                    int iM13248v = m13248v(bArr, i10, floatArrayList, bVar);
                    fieldSet.m13879x(eVar.f11972b, floatArrayList);
                    return iM13248v;
                case 3:
                case 4:
                    LongArrayList longArrayList = new LongArrayList();
                    int iM13252z = m13252z(bArr, i10, longArrayList, bVar);
                    fieldSet.m13879x(eVar.f11972b, longArrayList);
                    return iM13252z;
                case 5:
                case 6:
                    IntArrayList intArrayList = new IntArrayList();
                    int iM13251y = m13251y(bArr, i10, intArrayList, bVar);
                    fieldSet.m13879x(eVar.f11972b, intArrayList);
                    return iM13251y;
                case 7:
                case 8:
                    LongArrayList longArrayList2 = new LongArrayList();
                    int iM13247u = m13247u(bArr, i10, longArrayList2, bVar);
                    fieldSet.m13879x(eVar.f11972b, longArrayList2);
                    return iM13247u;
                case 9:
                case 10:
                    IntArrayList intArrayList2 = new IntArrayList();
                    int iM13246t = m13246t(bArr, i10, intArrayList2, bVar);
                    fieldSet.m13879x(eVar.f11972b, intArrayList2);
                    return iM13246t;
                case 11:
                    BooleanArrayList booleanArrayList = new BooleanArrayList();
                    int iM13244r = m13244r(bArr, i10, booleanArrayList, bVar);
                    fieldSet.m13879x(eVar.f11972b, booleanArrayList);
                    return iM13244r;
                case 12:
                    IntArrayList intArrayList3 = new IntArrayList();
                    int iM13249w = m13249w(bArr, i10, intArrayList3, bVar);
                    fieldSet.m13879x(eVar.f11972b, intArrayList3);
                    return iM13249w;
                case 13:
                    LongArrayList longArrayList3 = new LongArrayList();
                    int iM13250x = m13250x(bArr, i10, longArrayList3, bVar);
                    fieldSet.m13879x(eVar.f11972b, longArrayList3);
                    return iM13250x;
                case 14:
                    IntArrayList intArrayList4 = new IntArrayList();
                    int iM13251y2 = m13251y(bArr, i10, intArrayList4, bVar);
                    SchemaUtil.m13478z(cVar, i12, intArrayList4, eVar.f11972b.m13948e(), null, unknownFieldSchema);
                    fieldSet.m13879x(eVar.f11972b, intArrayList4);
                    return iM13251y2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f11972b.mo13881a());
            }
        }
        Object objValueOf = null;
        if (eVar.m13949a() == WireFormat.b.ENUM) {
            i10 = m13219I(bArr, i10, bVar);
            if (eVar.f11972b.m13948e().mo12985a(bVar.f11801a) == null) {
                SchemaUtil.m13433L(cVar, i12, bVar.f11801a, null, unknownFieldSchema);
                return i10;
            }
            objValueOf = Integer.valueOf(bVar.f11801a);
        } else {
            switch (a.f11800a[eVar.m13949a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(m13230d(bArr, i10));
                    i10 += 8;
                    break;
                case 2:
                    objValueOf = Float.valueOf(m13238l(bArr, i10));
                    i10 += 4;
                    break;
                case 3:
                case 4:
                    i10 = m13222L(bArr, i10, bVar);
                    objValueOf = Long.valueOf(bVar.f11802b);
                    break;
                case 5:
                case 6:
                    i10 = m13219I(bArr, i10, bVar);
                    objValueOf = Integer.valueOf(bVar.f11801a);
                    break;
                case 7:
                case 8:
                    objValueOf = Long.valueOf(m13236j(bArr, i10));
                    i10 += 8;
                    break;
                case 9:
                case 10:
                    objValueOf = Integer.valueOf(m13234h(bArr, i10));
                    i10 += 4;
                    break;
                case 11:
                    i10 = m13222L(bArr, i10, bVar);
                    objValueOf = Boolean.valueOf(bVar.f11802b != 0);
                    break;
                case 12:
                    i10 = m13219I(bArr, i10, bVar);
                    objValueOf = Integer.valueOf(CodedInputStream.m13346b(bVar.f11801a));
                    break;
                case 13:
                    i10 = m13222L(bArr, i10, bVar);
                    objValueOf = Long.valueOf(CodedInputStream.m13347c(bVar.f11802b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i10 = m13228b(bArr, i10, bVar);
                    objValueOf = bVar.f11803c;
                    break;
                case 16:
                    i10 = m13213C(bArr, i10, bVar);
                    objValueOf = bVar.f11803c;
                    break;
                case 17:
                    int i13 = (i12 << 3) | 4;
                    Schema schemaM13209c = Protobuf.m13207a().m13209c(eVar.m13950b().getClass());
                    if (eVar.m13952d()) {
                        int iM13240n = m13240n(schemaM13209c, bArr, i10, i11, i13, bVar);
                        fieldSet.m13865a(eVar.f11972b, bVar.f11803c);
                        return iM13240n;
                    }
                    Object objM13868i = fieldSet.m13868i(eVar.f11972b);
                    if (objM13868i == null) {
                        objM13868i = schemaM13209c.mo13149i();
                        fieldSet.m13879x(eVar.f11972b, objM13868i);
                    }
                    return m13224N(objM13868i, schemaM13209c, bArr, i10, i11, i13, bVar);
                case 18:
                    Schema schemaM13209c2 = Protobuf.m13207a().m13209c(eVar.m13950b().getClass());
                    if (eVar.m13952d()) {
                        int iM13242p = m13242p(schemaM13209c2, bArr, i10, i11, bVar);
                        fieldSet.m13865a(eVar.f11972b, bVar.f11803c);
                        return iM13242p;
                    }
                    Object objM13868i2 = fieldSet.m13868i(eVar.f11972b);
                    if (objM13868i2 == null) {
                        objM13868i2 = schemaM13209c2.mo13149i();
                        fieldSet.m13879x(eVar.f11972b, objM13868i2);
                    }
                    return m13225O(objM13868i2, schemaM13209c2, bArr, i10, i11, bVar);
            }
        }
        if (eVar.m13952d()) {
            fieldSet.m13865a(eVar.f11972b, objValueOf);
        } else {
            fieldSet.m13879x(eVar.f11972b, objValueOf);
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public static int m13233g(int i9, byte[] bArr, int i10, int i11, Object obj, MessageLite messageLite, UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> unknownFieldSchema, b bVar) {
        GeneratedMessageLite.e eVarM13693a = bVar.f11804d.m13693a(messageLite, i9 >>> 3);
        if (eVarM13693a == null) {
            return m13217G(i9, bArr, i10, i11, MessageSchema.m13117w(obj), bVar);
        }
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) obj;
        cVar.m13946V();
        return m13232f(i9, bArr, i10, i11, cVar, eVarM13693a, unknownFieldSchema, bVar);
    }

    /* JADX INFO: renamed from: h */
    public static int m13234h(byte[] bArr, int i9) {
        return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: i */
    public static int m13235i(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        IntArrayList intArrayList = (IntArrayList) iVar;
        intArrayList.m13957d(m13234h(bArr, i10));
        int i12 = i10 + 4;
        while (i12 < i11) {
            int iM13219I = m13219I(bArr, i12, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            intArrayList.m13957d(m13234h(bArr, iM13219I));
            i12 = iM13219I + 4;
        }
        return i12;
    }

    /* JADX INFO: renamed from: j */
    public static long m13236j(byte[] bArr, int i9) {
        return ((((long) bArr[i9 + 7]) & 255) << 56) | (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 1]) & 255) << 8) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: k */
    public static int m13237k(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        LongArrayList longArrayList = (LongArrayList) iVar;
        longArrayList.m13034e(m13236j(bArr, i10));
        int i12 = i10 + 8;
        while (i12 < i11) {
            int iM13219I = m13219I(bArr, i12, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            longArrayList.m13034e(m13236j(bArr, iM13219I));
            i12 = iM13219I + 8;
        }
        return i12;
    }

    /* JADX INFO: renamed from: l */
    public static float m13238l(byte[] bArr, int i9) {
        return Float.intBitsToFloat(m13234h(bArr, i9));
    }

    /* JADX INFO: renamed from: m */
    public static int m13239m(int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        FloatArrayList floatArrayList = (FloatArrayList) iVar;
        floatArrayList.m13892d(m13238l(bArr, i10));
        int i12 = i10 + 4;
        while (i12 < i11) {
            int iM13219I = m13219I(bArr, i12, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            floatArrayList.m13892d(m13238l(bArr, iM13219I));
            i12 = iM13219I + 4;
        }
        return i12;
    }

    /* JADX INFO: renamed from: n */
    public static int m13240n(Schema schema, byte[] bArr, int i9, int i10, int i11, b bVar) {
        Object objMo13149i = schema.mo13149i();
        int iM13224N = m13224N(objMo13149i, schema, bArr, i9, i10, i11, bVar);
        schema.mo13138b(objMo13149i);
        bVar.f11803c = objMo13149i;
        return iM13224N;
    }

    /* JADX INFO: renamed from: o */
    public static int m13241o(Schema schema, int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) {
        int i12 = (i9 & (-8)) | 4;
        int iM13240n = m13240n(schema, bArr, i10, i11, i12, bVar);
        iVar.add(bVar.f11803c);
        while (iM13240n < i11) {
            int iM13219I = m13219I(bArr, iM13240n, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13240n = m13240n(schema, bArr, iM13219I, i11, i12, bVar);
            iVar.add(bVar.f11803c);
        }
        return iM13240n;
    }

    /* JADX INFO: renamed from: p */
    public static int m13242p(Schema schema, byte[] bArr, int i9, int i10, b bVar) throws InvalidProtocolBufferException {
        Object objMo13149i = schema.mo13149i();
        int iM13225O = m13225O(objMo13149i, schema, bArr, i9, i10, bVar);
        schema.mo13138b(objMo13149i);
        bVar.f11803c = objMo13149i;
        return iM13225O;
    }

    /* JADX INFO: renamed from: q */
    public static int m13243q(Schema<?> schema, int i9, byte[] bArr, int i10, int i11, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM13242p = m13242p(schema, bArr, i10, i11, bVar);
        iVar.add(bVar.f11803c);
        while (iM13242p < i11) {
            int iM13219I = m13219I(bArr, iM13242p, bVar);
            if (i9 != bVar.f11801a) {
                break;
            }
            iM13242p = m13242p(schema, bArr, iM13219I, i11, bVar);
            iVar.add(bVar.f11803c);
        }
        return iM13242p;
    }

    /* JADX INFO: renamed from: r */
    public static int m13244r(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        BooleanArrayList booleanArrayList = (BooleanArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            iM13219I = m13222L(bArr, iM13219I, bVar);
            booleanArrayList.m13261e(bVar.f11802b != 0);
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }

    /* JADX INFO: renamed from: s */
    public static int m13245s(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        DoubleArrayList doubleArrayList = (DoubleArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            doubleArrayList.m13656d(m13230d(bArr, iM13219I));
            iM13219I += 8;
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }

    /* JADX INFO: renamed from: t */
    public static int m13246t(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            intArrayList.m13957d(m13234h(bArr, iM13219I));
            iM13219I += 4;
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }

    /* JADX INFO: renamed from: u */
    public static int m13247u(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            longArrayList.m13034e(m13236j(bArr, iM13219I));
            iM13219I += 8;
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }

    /* JADX INFO: renamed from: v */
    public static int m13248v(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        FloatArrayList floatArrayList = (FloatArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            floatArrayList.m13892d(m13238l(bArr, iM13219I));
            iM13219I += 4;
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }

    /* JADX INFO: renamed from: w */
    public static int m13249w(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            iM13219I = m13219I(bArr, iM13219I, bVar);
            intArrayList.m13957d(CodedInputStream.m13346b(bVar.f11801a));
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }

    /* JADX INFO: renamed from: x */
    public static int m13250x(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            iM13219I = m13222L(bArr, iM13219I, bVar);
            longArrayList.m13034e(CodedInputStream.m13347c(bVar.f11802b));
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }

    /* JADX INFO: renamed from: y */
    public static int m13251y(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            iM13219I = m13219I(bArr, iM13219I, bVar);
            intArrayList.m13957d(bVar.f11801a);
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }

    /* JADX INFO: renamed from: z */
    public static int m13252z(byte[] bArr, int i9, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM13219I = m13219I(bArr, i9, bVar);
        int i10 = bVar.f11801a + iM13219I;
        while (iM13219I < i10) {
            iM13219I = m13222L(bArr, iM13219I, bVar);
            longArrayList.m13034e(bVar.f11802b);
        }
        if (iM13219I == i10) {
            return iM13219I;
        }
        throw InvalidProtocolBufferException.m12999m();
    }
}
