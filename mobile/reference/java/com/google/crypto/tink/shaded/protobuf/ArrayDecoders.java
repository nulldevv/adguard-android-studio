package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e, reason: use source file name */
/* JADX INFO: compiled from: ArrayDecoders.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayDecoders {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    /* JADX INFO: compiled from: ArrayDecoders.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26187a;

        static {
            int[] iArr = new int[WireFormat.b.values().length];
            f26187a = iArr;
            try {
                iArr[WireFormat.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26187a[WireFormat.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26187a[WireFormat.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26187a[WireFormat.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26187a[WireFormat.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26187a[WireFormat.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26187a[WireFormat.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26187a[WireFormat.b.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26187a[WireFormat.b.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26187a[WireFormat.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26187a[WireFormat.b.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26187a[WireFormat.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26187a[WireFormat.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26187a[WireFormat.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26187a[WireFormat.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26187a[WireFormat.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26187a[WireFormat.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26187a[WireFormat.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e$b */
    /* JADX INFO: compiled from: ArrayDecoders.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f26188a;

        /* JADX INFO: renamed from: b */
        public long f26189b;

        /* JADX INFO: renamed from: c */
        public Object f26190c;

        /* JADX INFO: renamed from: d */
        public final ExtensionRegistryLite f26191d;

        public b(ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            this.f26191d = extensionRegistryLite;
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m25190A(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM25198I = m25198I(bArr, i11, bVar);
        intArrayList.m25936d(CodedInputStream.m25325b(bVar.f26188a));
        while (iM25198I < i12) {
            int iM25198I2 = m25198I(bArr, iM25198I, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25198I = m25198I(bArr, iM25198I2, bVar);
            intArrayList.m25936d(CodedInputStream.m25325b(bVar.f26188a));
        }
        return iM25198I;
    }

    /* JADX INFO: renamed from: B */
    public static int m25191B(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM25201L = m25201L(bArr, i11, bVar);
        longArrayList.m25013e(CodedInputStream.m25326c(bVar.f26189b));
        while (iM25201L < i12) {
            int iM25198I = m25198I(bArr, iM25201L, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25201L = m25201L(bArr, iM25198I, bVar);
            longArrayList.m25013e(CodedInputStream.m25326c(bVar.f26189b));
        }
        return iM25201L;
    }

    /* JADX INFO: renamed from: C */
    public static int m25192C(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.m24974g();
        }
        if (i11 == 0) {
            bVar.f26190c = "";
            return iM25198I;
        }
        bVar.f26190c = new String(bArr, iM25198I, i11, Internal2.f26122b);
        return iM25198I + i11;
    }

    /* JADX INFO: renamed from: D */
    public static int m25193D(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM25198I = m25198I(bArr, i11, bVar);
        int i13 = bVar.f26188a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.m24974g();
        }
        if (i13 == 0) {
            iVar.add("");
        } else {
            iVar.add(new String(bArr, iM25198I, i13, Internal2.f26122b));
            iM25198I += i13;
        }
        while (iM25198I < i12) {
            int iM25198I2 = m25198I(bArr, iM25198I, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25198I = m25198I(bArr, iM25198I2, bVar);
            int i14 = bVar.f26188a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            if (i14 == 0) {
                iVar.add("");
            } else {
                iVar.add(new String(bArr, iM25198I, i14, Internal2.f26122b));
                iM25198I += i14;
            }
        }
        return iM25198I;
    }

    /* JADX INFO: renamed from: E */
    public static int m25194E(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM25198I = m25198I(bArr, i11, bVar);
        int i13 = bVar.f26188a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.m24974g();
        }
        if (i13 == 0) {
            iVar.add("");
        } else {
            int i14 = iM25198I + i13;
            if (!Utf83.m25806n(bArr, iM25198I, i14)) {
                throw InvalidProtocolBufferException.m24971d();
            }
            iVar.add(new String(bArr, iM25198I, i13, Internal2.f26122b));
            iM25198I = i14;
        }
        while (iM25198I < i12) {
            int iM25198I2 = m25198I(bArr, iM25198I, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25198I = m25198I(bArr, iM25198I2, bVar);
            int i15 = bVar.f26188a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            if (i15 == 0) {
                iVar.add("");
            } else {
                int i16 = iM25198I + i15;
                if (!Utf83.m25806n(bArr, iM25198I, i16)) {
                    throw InvalidProtocolBufferException.m24971d();
                }
                iVar.add(new String(bArr, iM25198I, i15, Internal2.f26122b));
                iM25198I = i16;
            }
        }
        return iM25198I;
    }

    /* JADX INFO: renamed from: F */
    public static int m25195F(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.m24974g();
        }
        if (i11 == 0) {
            bVar.f26190c = "";
            return iM25198I;
        }
        bVar.f26190c = Utf83.m25797e(bArr, iM25198I, i11);
        return iM25198I + i11;
    }

    /* JADX INFO: renamed from: G */
    public static int m25196G(int i10, byte[] bArr, int i11, int i12, UnknownFieldSetLite unknownFieldSetLite, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.m25863a(i10) == 0) {
            throw InvalidProtocolBufferException.m24970c();
        }
        int iM25864b = WireFormat.m25864b(i10);
        if (iM25864b == 0) {
            int iM25201L = m25201L(bArr, i11, bVar);
            unknownFieldSetLite.m25688n(i10, Long.valueOf(bVar.f26189b));
            return iM25201L;
        }
        if (iM25864b == 1) {
            unknownFieldSetLite.m25688n(i10, Long.valueOf(m25215j(bArr, i11)));
            return i11 + 8;
        }
        if (iM25864b == 2) {
            int iM25198I = m25198I(bArr, i11, bVar);
            int i13 = bVar.f26188a;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            if (i13 > bArr.length - iM25198I) {
                throw InvalidProtocolBufferException.m24978m();
            }
            if (i13 == 0) {
                unknownFieldSetLite.m25688n(i10, ByteString3.f26202i);
            } else {
                unknownFieldSetLite.m25688n(i10, ByteString3.m25299g(bArr, iM25198I, i13));
            }
            return iM25198I + i13;
        }
        if (iM25864b != 3) {
            if (iM25864b != 5) {
                throw InvalidProtocolBufferException.m24970c();
            }
            unknownFieldSetLite.m25688n(i10, Integer.valueOf(m25213h(bArr, i11)));
            return i11 + 4;
        }
        UnknownFieldSetLite unknownFieldSetLiteM25677k = UnknownFieldSetLite.m25677k();
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            int iM25198I2 = m25198I(bArr, i11, bVar);
            int i16 = bVar.f26188a;
            if (i16 == i14) {
                i15 = i16;
                i11 = iM25198I2;
                break;
            }
            i15 = i16;
            i11 = m25196G(i16, bArr, iM25198I2, i12, unknownFieldSetLiteM25677k, bVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw InvalidProtocolBufferException.m24975h();
        }
        unknownFieldSetLite.m25688n(i10, unknownFieldSetLiteM25677k);
        return i11;
    }

    /* JADX INFO: renamed from: H */
    public static int m25197H(int i10, byte[] bArr, int i11, b bVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            bVar.f26188a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            bVar.f26188a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            bVar.f26188a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            bVar.f26188a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                bVar.f26188a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: I */
    public static int m25198I(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return m25197H(b10, bArr, i11, bVar);
        }
        bVar.f26188a = b10;
        return i11;
    }

    /* JADX INFO: renamed from: J */
    public static int m25199J(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM25198I = m25198I(bArr, i11, bVar);
        intArrayList.m25936d(bVar.f26188a);
        while (iM25198I < i12) {
            int iM25198I2 = m25198I(bArr, iM25198I, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25198I = m25198I(bArr, iM25198I2, bVar);
            intArrayList.m25936d(bVar.f26188a);
        }
        return iM25198I;
    }

    /* JADX INFO: renamed from: K */
    public static int m25200K(long j10, byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j11 |= ((long) (b11 & 127)) << i12;
            i11 = i13;
            b10 = b11;
        }
        bVar.f26189b = j11;
        return i11;
    }

    /* JADX INFO: renamed from: L */
    public static int m25201L(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 < 0) {
            return m25200K(j10, bArr, i11, bVar);
        }
        bVar.f26189b = j10;
        return i11;
    }

    /* JADX INFO: renamed from: M */
    public static int m25202M(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM25201L = m25201L(bArr, i11, bVar);
        longArrayList.m25013e(bVar.f26189b);
        while (iM25201L < i12) {
            int iM25198I = m25198I(bArr, iM25201L, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25201L = m25201L(bArr, iM25198I, bVar);
            longArrayList.m25013e(bVar.f26189b);
        }
        return iM25201L;
    }

    /* JADX INFO: renamed from: N */
    public static int m25203N(Object obj, Schema schema, byte[] bArr, int i10, int i11, int i12, b bVar) {
        int iM25125g0 = ((MessageSchema) schema).m25125g0(obj, bArr, i10, i11, i12, bVar);
        bVar.f26190c = obj;
        return iM25125g0;
    }

    /* JADX INFO: renamed from: O */
    public static int m25204O(Object obj, Schema schema, byte[] bArr, int i10, int i11, b bVar) throws InvalidProtocolBufferException {
        int iM25197H = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iM25197H = m25197H(i12, bArr, iM25197H, bVar);
            i12 = bVar.f26188a;
        }
        int i13 = iM25197H;
        if (i12 < 0 || i12 > i11 - i13) {
            throw InvalidProtocolBufferException.m24978m();
        }
        int i14 = i12 + i13;
        schema.mo25119d(obj, bArr, i13, i14, bVar);
        bVar.f26190c = obj;
        return i14;
    }

    /* JADX INFO: renamed from: P */
    public static int m25205P(int i10, byte[] bArr, int i11, int i12, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.m25863a(i10) == 0) {
            throw InvalidProtocolBufferException.m24970c();
        }
        int iM25864b = WireFormat.m25864b(i10);
        if (iM25864b == 0) {
            return m25201L(bArr, i11, bVar);
        }
        if (iM25864b == 1) {
            return i11 + 8;
        }
        if (iM25864b == 2) {
            return m25198I(bArr, i11, bVar) + bVar.f26188a;
        }
        if (iM25864b != 3) {
            if (iM25864b == 5) {
                return i11 + 4;
            }
            throw InvalidProtocolBufferException.m24970c();
        }
        int i13 = (i10 & (-8)) | 4;
        int i14 = 0;
        while (i11 < i12) {
            i11 = m25198I(bArr, i11, bVar);
            i14 = bVar.f26188a;
            if (i14 == i13) {
                break;
            }
            i11 = m25205P(i14, bArr, i11, i12, bVar);
        }
        if (i11 > i12 || i14 != i13) {
            throw InvalidProtocolBufferException.m24975h();
        }
        return i11;
    }

    /* JADX INFO: renamed from: a */
    public static int m25206a(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        BooleanArrayList booleanArrayList = (BooleanArrayList) iVar;
        int iM25201L = m25201L(bArr, i11, bVar);
        booleanArrayList.m25240e(bVar.f26189b != 0);
        while (iM25201L < i12) {
            int iM25198I = m25198I(bArr, iM25201L, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25201L = m25201L(bArr, iM25198I, bVar);
            booleanArrayList.m25240e(bVar.f26189b != 0);
        }
        return iM25201L;
    }

    /* JADX INFO: renamed from: b */
    public static int m25207b(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.m24974g();
        }
        if (i11 > bArr.length - iM25198I) {
            throw InvalidProtocolBufferException.m24978m();
        }
        if (i11 == 0) {
            bVar.f26190c = ByteString3.f26202i;
            return iM25198I;
        }
        bVar.f26190c = ByteString3.m25299g(bArr, iM25198I, i11);
        return iM25198I + i11;
    }

    /* JADX INFO: renamed from: c */
    public static int m25208c(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM25198I = m25198I(bArr, i11, bVar);
        int i13 = bVar.f26188a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.m24974g();
        }
        if (i13 > bArr.length - iM25198I) {
            throw InvalidProtocolBufferException.m24978m();
        }
        if (i13 == 0) {
            iVar.add(ByteString3.f26202i);
        } else {
            iVar.add(ByteString3.m25299g(bArr, iM25198I, i13));
            iM25198I += i13;
        }
        while (iM25198I < i12) {
            int iM25198I2 = m25198I(bArr, iM25198I, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25198I = m25198I(bArr, iM25198I2, bVar);
            int i14 = bVar.f26188a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            if (i14 > bArr.length - iM25198I) {
                throw InvalidProtocolBufferException.m24978m();
            }
            if (i14 == 0) {
                iVar.add(ByteString3.f26202i);
            } else {
                iVar.add(ByteString3.m25299g(bArr, iM25198I, i14));
                iM25198I += i14;
            }
        }
        return iM25198I;
    }

    /* JADX INFO: renamed from: d */
    public static double m25209d(byte[] bArr, int i10) {
        return Double.longBitsToDouble(m25215j(bArr, i10));
    }

    /* JADX INFO: renamed from: e */
    public static int m25210e(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        DoubleArrayList doubleArrayList = (DoubleArrayList) iVar;
        doubleArrayList.m25635d(m25209d(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iM25198I = m25198I(bArr, i13, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            doubleArrayList.m25635d(m25209d(bArr, iM25198I));
            i13 = iM25198I + 8;
        }
        return i13;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: f */
    public static int m25211f(int i10, byte[] bArr, int i11, int i12, GeneratedMessageLite.c<?, ?> cVar, GeneratedMessageLite.e<?, ?> eVar, UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> unknownFieldSchema, b bVar) throws InvalidProtocolBufferException {
        FieldSet<GeneratedMessageLite.d> fieldSet = cVar.extensions;
        int i13 = i10 >>> 3;
        if (eVar.f26359b.isRepeated() && eVar.f26359b.isPacked()) {
            switch (a.f26187a[eVar.m25928a().ordinal()]) {
                case 1:
                    DoubleArrayList doubleArrayList = new DoubleArrayList();
                    int iM25224s = m25224s(bArr, i11, doubleArrayList, bVar);
                    fieldSet.m25858x(eVar.f26359b, doubleArrayList);
                    return iM25224s;
                case 2:
                    FloatArrayList floatArrayList = new FloatArrayList();
                    int iM25227v = m25227v(bArr, i11, floatArrayList, bVar);
                    fieldSet.m25858x(eVar.f26359b, floatArrayList);
                    return iM25227v;
                case 3:
                case 4:
                    LongArrayList longArrayList = new LongArrayList();
                    int iM25231z = m25231z(bArr, i11, longArrayList, bVar);
                    fieldSet.m25858x(eVar.f26359b, longArrayList);
                    return iM25231z;
                case 5:
                case 6:
                    IntArrayList intArrayList = new IntArrayList();
                    int iM25230y = m25230y(bArr, i11, intArrayList, bVar);
                    fieldSet.m25858x(eVar.f26359b, intArrayList);
                    return iM25230y;
                case 7:
                case 8:
                    LongArrayList longArrayList2 = new LongArrayList();
                    int iM25226u = m25226u(bArr, i11, longArrayList2, bVar);
                    fieldSet.m25858x(eVar.f26359b, longArrayList2);
                    return iM25226u;
                case 9:
                case 10:
                    IntArrayList intArrayList2 = new IntArrayList();
                    int iM25225t = m25225t(bArr, i11, intArrayList2, bVar);
                    fieldSet.m25858x(eVar.f26359b, intArrayList2);
                    return iM25225t;
                case 11:
                    BooleanArrayList booleanArrayList = new BooleanArrayList();
                    int iM25223r = m25223r(bArr, i11, booleanArrayList, bVar);
                    fieldSet.m25858x(eVar.f26359b, booleanArrayList);
                    return iM25223r;
                case 12:
                    IntArrayList intArrayList3 = new IntArrayList();
                    int iM25228w = m25228w(bArr, i11, intArrayList3, bVar);
                    fieldSet.m25858x(eVar.f26359b, intArrayList3);
                    return iM25228w;
                case 13:
                    LongArrayList longArrayList3 = new LongArrayList();
                    int iM25229x = m25229x(bArr, i11, longArrayList3, bVar);
                    fieldSet.m25858x(eVar.f26359b, longArrayList3);
                    return iM25229x;
                case 14:
                    IntArrayList intArrayList4 = new IntArrayList();
                    int iM25230y2 = m25230y(bArr, i11, intArrayList4, bVar);
                    SchemaUtil.m25457z(cVar, i13, intArrayList4, eVar.f26359b.m25927d(), null, unknownFieldSchema);
                    fieldSet.m25858x(eVar.f26359b, intArrayList4);
                    return iM25230y2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f26359b.mo25860a());
            }
        }
        Object objValueOf = null;
        if (eVar.m25928a() == WireFormat.b.ENUM) {
            i11 = m25198I(bArr, i11, bVar);
            if (eVar.f26359b.m25927d().mo24964a(bVar.f26188a) == null) {
                SchemaUtil.m25412L(cVar, i13, bVar.f26188a, null, unknownFieldSchema);
                return i11;
            }
            objValueOf = Integer.valueOf(bVar.f26188a);
        } else {
            switch (a.f26187a[eVar.m25928a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(m25209d(bArr, i11));
                    i11 += 8;
                    break;
                case 2:
                    objValueOf = Float.valueOf(m25217l(bArr, i11));
                    i11 += 4;
                    break;
                case 3:
                case 4:
                    i11 = m25201L(bArr, i11, bVar);
                    objValueOf = Long.valueOf(bVar.f26189b);
                    break;
                case 5:
                case 6:
                    i11 = m25198I(bArr, i11, bVar);
                    objValueOf = Integer.valueOf(bVar.f26188a);
                    break;
                case 7:
                case 8:
                    objValueOf = Long.valueOf(m25215j(bArr, i11));
                    i11 += 8;
                    break;
                case 9:
                case 10:
                    objValueOf = Integer.valueOf(m25213h(bArr, i11));
                    i11 += 4;
                    break;
                case 11:
                    i11 = m25201L(bArr, i11, bVar);
                    objValueOf = Boolean.valueOf(bVar.f26189b != 0);
                    break;
                case 12:
                    i11 = m25198I(bArr, i11, bVar);
                    objValueOf = Integer.valueOf(CodedInputStream.m25325b(bVar.f26188a));
                    break;
                case 13:
                    i11 = m25201L(bArr, i11, bVar);
                    objValueOf = Long.valueOf(CodedInputStream.m25326c(bVar.f26189b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i11 = m25207b(bArr, i11, bVar);
                    objValueOf = bVar.f26190c;
                    break;
                case 16:
                    i11 = m25192C(bArr, i11, bVar);
                    objValueOf = bVar.f26190c;
                    break;
                case 17:
                    int i14 = (i13 << 3) | 4;
                    Schema schemaM25188c = Protobuf.m25186a().m25188c(eVar.m25929b().getClass());
                    if (eVar.m25931d()) {
                        int iM25219n = m25219n(schemaM25188c, bArr, i11, i12, i14, bVar);
                        fieldSet.m25844a(eVar.f26359b, bVar.f26190c);
                        return iM25219n;
                    }
                    Object objM25847i = fieldSet.m25847i(eVar.f26359b);
                    if (objM25847i == null) {
                        objM25847i = schemaM25188c.mo25128i();
                        fieldSet.m25858x(eVar.f26359b, objM25847i);
                    }
                    return m25203N(objM25847i, schemaM25188c, bArr, i11, i12, i14, bVar);
                case 18:
                    Schema schemaM25188c2 = Protobuf.m25186a().m25188c(eVar.m25929b().getClass());
                    if (eVar.m25931d()) {
                        int iM25221p = m25221p(schemaM25188c2, bArr, i11, i12, bVar);
                        fieldSet.m25844a(eVar.f26359b, bVar.f26190c);
                        return iM25221p;
                    }
                    Object objM25847i2 = fieldSet.m25847i(eVar.f26359b);
                    if (objM25847i2 == null) {
                        objM25847i2 = schemaM25188c2.mo25128i();
                        fieldSet.m25858x(eVar.f26359b, objM25847i2);
                    }
                    return m25204O(objM25847i2, schemaM25188c2, bArr, i11, i12, bVar);
            }
        }
        if (eVar.m25931d()) {
            fieldSet.m25844a(eVar.f26359b, objValueOf);
        } else {
            fieldSet.m25858x(eVar.f26359b, objValueOf);
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public static int m25212g(int i10, byte[] bArr, int i11, int i12, Object obj, MessageLite messageLite, UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> unknownFieldSchema, b bVar) {
        GeneratedMessageLite.e eVarM25672a = bVar.f26191d.m25672a(messageLite, i10 >>> 3);
        if (eVarM25672a == null) {
            return m25196G(i10, bArr, i11, i12, MessageSchema.m25096w(obj), bVar);
        }
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) obj;
        cVar.m25925V();
        return m25211f(i10, bArr, i11, i12, cVar, eVarM25672a, unknownFieldSchema, bVar);
    }

    /* JADX INFO: renamed from: h */
    public static int m25213h(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: i */
    public static int m25214i(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        IntArrayList intArrayList = (IntArrayList) iVar;
        intArrayList.m25936d(m25213h(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iM25198I = m25198I(bArr, i13, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            intArrayList.m25936d(m25213h(bArr, iM25198I));
            i13 = iM25198I + 4;
        }
        return i13;
    }

    /* JADX INFO: renamed from: j */
    public static long m25215j(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: k */
    public static int m25216k(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        LongArrayList longArrayList = (LongArrayList) iVar;
        longArrayList.m25013e(m25215j(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iM25198I = m25198I(bArr, i13, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            longArrayList.m25013e(m25215j(bArr, iM25198I));
            i13 = iM25198I + 8;
        }
        return i13;
    }

    /* JADX INFO: renamed from: l */
    public static float m25217l(byte[] bArr, int i10) {
        return Float.intBitsToFloat(m25213h(bArr, i10));
    }

    /* JADX INFO: renamed from: m */
    public static int m25218m(int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        FloatArrayList floatArrayList = (FloatArrayList) iVar;
        floatArrayList.m25871d(m25217l(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iM25198I = m25198I(bArr, i13, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            floatArrayList.m25871d(m25217l(bArr, iM25198I));
            i13 = iM25198I + 4;
        }
        return i13;
    }

    /* JADX INFO: renamed from: n */
    public static int m25219n(Schema schema, byte[] bArr, int i10, int i11, int i12, b bVar) {
        Object objMo25128i = schema.mo25128i();
        int iM25203N = m25203N(objMo25128i, schema, bArr, i10, i11, i12, bVar);
        schema.mo25117b(objMo25128i);
        bVar.f26190c = objMo25128i;
        return iM25203N;
    }

    /* JADX INFO: renamed from: o */
    public static int m25220o(Schema schema, int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) {
        int i13 = (i10 & (-8)) | 4;
        int iM25219n = m25219n(schema, bArr, i11, i12, i13, bVar);
        iVar.add(bVar.f26190c);
        while (iM25219n < i12) {
            int iM25198I = m25198I(bArr, iM25219n, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25219n = m25219n(schema, bArr, iM25198I, i12, i13, bVar);
            iVar.add(bVar.f26190c);
        }
        return iM25219n;
    }

    /* JADX INFO: renamed from: p */
    public static int m25221p(Schema schema, byte[] bArr, int i10, int i11, b bVar) throws InvalidProtocolBufferException {
        Object objMo25128i = schema.mo25128i();
        int iM25204O = m25204O(objMo25128i, schema, bArr, i10, i11, bVar);
        schema.mo25117b(objMo25128i);
        bVar.f26190c = objMo25128i;
        return iM25204O;
    }

    /* JADX INFO: renamed from: q */
    public static int m25222q(Schema<?> schema, int i10, byte[] bArr, int i11, int i12, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM25221p = m25221p(schema, bArr, i11, i12, bVar);
        iVar.add(bVar.f26190c);
        while (iM25221p < i12) {
            int iM25198I = m25198I(bArr, iM25221p, bVar);
            if (i10 != bVar.f26188a) {
                break;
            }
            iM25221p = m25221p(schema, bArr, iM25198I, i12, bVar);
            iVar.add(bVar.f26190c);
        }
        return iM25221p;
    }

    /* JADX INFO: renamed from: r */
    public static int m25223r(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        BooleanArrayList booleanArrayList = (BooleanArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            iM25198I = m25201L(bArr, iM25198I, bVar);
            booleanArrayList.m25240e(bVar.f26189b != 0);
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }

    /* JADX INFO: renamed from: s */
    public static int m25224s(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        DoubleArrayList doubleArrayList = (DoubleArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            doubleArrayList.m25635d(m25209d(bArr, iM25198I));
            iM25198I += 8;
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }

    /* JADX INFO: renamed from: t */
    public static int m25225t(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            intArrayList.m25936d(m25213h(bArr, iM25198I));
            iM25198I += 4;
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }

    /* JADX INFO: renamed from: u */
    public static int m25226u(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            longArrayList.m25013e(m25215j(bArr, iM25198I));
            iM25198I += 8;
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }

    /* JADX INFO: renamed from: v */
    public static int m25227v(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        FloatArrayList floatArrayList = (FloatArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            floatArrayList.m25871d(m25217l(bArr, iM25198I));
            iM25198I += 4;
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }

    /* JADX INFO: renamed from: w */
    public static int m25228w(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            iM25198I = m25198I(bArr, iM25198I, bVar);
            intArrayList.m25936d(CodedInputStream.m25325b(bVar.f26188a));
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }

    /* JADX INFO: renamed from: x */
    public static int m25229x(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            iM25198I = m25201L(bArr, iM25198I, bVar);
            longArrayList.m25013e(CodedInputStream.m25326c(bVar.f26189b));
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }

    /* JADX INFO: renamed from: y */
    public static int m25230y(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        IntArrayList intArrayList = (IntArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            iM25198I = m25198I(bArr, iM25198I, bVar);
            intArrayList.m25936d(bVar.f26188a);
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }

    /* JADX INFO: renamed from: z */
    public static int m25231z(byte[] bArr, int i10, Internal2.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        LongArrayList longArrayList = (LongArrayList) iVar;
        int iM25198I = m25198I(bArr, i10, bVar);
        int i11 = bVar.f26188a + iM25198I;
        while (iM25198I < i11) {
            iM25198I = m25201L(bArr, iM25198I, bVar);
            longArrayList.m25013e(bVar.f26189b);
        }
        if (iM25198I == i11) {
            return iM25198I;
        }
        throw InvalidProtocolBufferException.m24978m();
    }
}
