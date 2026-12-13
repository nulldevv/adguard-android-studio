package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: use source file name */
/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CodedOutputStreamWriter implements Writer {

    /* JADX INFO: renamed from: a */
    public final CodedOutputStream f11887a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l$a */
    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11888a;

        static {
            int[] iArr = new int[WireFormat.b.values().length];
            f11888a = iArr;
            try {
                iArr[WireFormat.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11888a[WireFormat.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11888a[WireFormat.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11888a[WireFormat.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11888a[WireFormat.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11888a[WireFormat.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11888a[WireFormat.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11888a[WireFormat.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11888a[WireFormat.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11888a[WireFormat.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11888a[WireFormat.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11888a[WireFormat.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal2.m12976b(codedOutputStream, "output");
        this.f11887a = codedOutputStream2;
        codedOutputStream2.f11860a = this;
    }

    /* JADX INFO: renamed from: P */
    public static CodedOutputStreamWriter m13606P(CodedOutputStream codedOutputStream) {
        CodedOutputStreamWriter codedOutputStreamWriter = codedOutputStream.f11860a;
        return codedOutputStreamWriter != null ? codedOutputStreamWriter : new CodedOutputStreamWriter(codedOutputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: A */
    public void mo13607A(int i9, List<Integer> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.mo13559n0(i9, list.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13518n = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13518n += CodedOutputStream.m13518n(list.get(i11).intValue());
        }
        this.f11887a.mo13544N0(iM13518n);
        while (i10 < list.size()) {
            this.f11887a.mo13560o0(list.get(i10).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: B */
    public void mo13608B(int i9, List<Boolean> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.mo13552g0(i9, list.get(i10).booleanValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13509e = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13509e += CodedOutputStream.m13509e(list.get(i11).booleanValue());
        }
        this.f11887a.mo13544N0(iM13509e);
        while (i10 < list.size()) {
            this.f11887a.m13553h0(list.get(i10).booleanValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: C */
    public void mo13609C(int i9, ByteString byteString) {
        this.f11887a.mo13554i0(i9, byteString);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: D */
    public void mo13610D(int i9, List<Integer> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.mo13543M0(i9, list.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13500V = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13500V += CodedOutputStream.m13500V(list.get(i11).intValue());
        }
        this.f11887a.mo13544N0(iM13500V);
        while (i10 < list.size()) {
            this.f11887a.mo13544N0(list.get(i10).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: E */
    public void mo13611E(int i9, List<Long> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.m13539I0(i9, list.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13495Q = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13495Q += CodedOutputStream.m13495Q(list.get(i11).longValue());
        }
        this.f11887a.mo13544N0(iM13495Q);
        while (i10 < list.size()) {
            this.f11887a.m13540J0(list.get(i10).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: F */
    public void mo13612F(int i9, long j9) {
        this.f11887a.m13539I0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: G */
    public void mo13613G(int i9, float f9) {
        this.f11887a.m13563r0(i9, f9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    @Deprecated
    /* JADX INFO: renamed from: H */
    public void mo13614H(int i9) {
        this.f11887a.mo13542L0(i9, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: I */
    public void mo13615I(int i9, List<Integer> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.m13537G0(i9, list.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13493O = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13493O += CodedOutputStream.m13493O(list.get(i11).intValue());
        }
        this.f11887a.mo13544N0(iM13493O);
        while (i10 < list.size()) {
            this.f11887a.m13538H0(list.get(i10).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: J */
    public void mo13616J(int i9, int i10) {
        this.f11887a.m13557l0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: K */
    public void mo13617K(int i9, List<Long> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.m13569x0(i9, list.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13529y = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13529y += CodedOutputStream.m13529y(list.get(i11).longValue());
        }
        this.f11887a.mo13544N0(iM13529y);
        while (i10 < list.size()) {
            this.f11887a.m13570y0(list.get(i10).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: L */
    public void mo13618L(int i9, List<Integer> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.m13557l0(i9, list.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13516l = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13516l += CodedOutputStream.m13516l(list.get(i11).intValue());
        }
        this.f11887a.mo13544N0(iM13516l);
        while (i10 < list.size()) {
            this.f11887a.m13558m0(list.get(i10).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: M */
    public void mo13619M(int i9, List<Double> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.m13555j0(i9, list.get(i10).doubleValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13514j = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13514j += CodedOutputStream.m13514j(list.get(i11).doubleValue());
        }
        this.f11887a.mo13544N0(iM13514j);
        while (i10 < list.size()) {
            this.f11887a.m13556k0(list.get(i10).doubleValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: N */
    public void mo13620N(int i9, int i10) {
        this.f11887a.m13537G0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: O */
    public void mo13621O(int i9, List<ByteString> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f11887a.mo13554i0(i9, list.get(i10));
        }
    }

    /* JADX INFO: renamed from: Q */
    public final <K, V> void m13622Q(int i9, MapEntryLite.a<K, V> aVar, Map<K, V> map) {
        int[] iArr = a.f11888a;
        throw null;
    }

    /* JADX INFO: renamed from: R */
    public final void m13623R(int i9, Object obj) {
        if (obj instanceof String) {
            this.f11887a.mo13541K0(i9, (String) obj);
        } else {
            this.f11887a.mo13554i0(i9, (ByteString) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: a */
    public void mo13624a(int i9, List<Float> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.m13563r0(i9, list.get(i10).floatValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13522r = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13522r += CodedOutputStream.m13522r(list.get(i11).floatValue());
        }
        this.f11887a.mo13544N0(iM13522r);
        while (i10 < list.size()) {
            this.f11887a.m13564s0(list.get(i10).floatValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: b */
    public void mo13625b(int i9, int i10) {
        this.f11887a.mo13543M0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: c */
    public final void mo13626c(int i9, Object obj) {
        if (obj instanceof ByteString) {
            this.f11887a.mo13532B0(i9, (ByteString) obj);
        } else {
            this.f11887a.mo13531A0(i9, (MessageLite) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: d */
    public void mo13627d(int i9, int i10) {
        this.f11887a.mo13559n0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: e */
    public void mo13628e(int i9, double d9) {
        this.f11887a.m13555j0(i9, d9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: f */
    public void mo13629f(int i9, List<Long> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.m13535E0(i9, list.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13491M = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13491M += CodedOutputStream.m13491M(list.get(i11).longValue());
        }
        this.f11887a.mo13544N0(iM13491M);
        while (i10 < list.size()) {
            this.f11887a.m13536F0(list.get(i10).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: g */
    public void mo13630g(int i9, Object obj, Schema schema) {
        this.f11887a.mo13571z0(i9, (MessageLite) obj, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: h */
    public void mo13631h(int i9, List<Long> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.mo13545O0(i9, list.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13502X = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13502X += CodedOutputStream.m13502X(list.get(i11).longValue());
        }
        this.f11887a.mo13544N0(iM13502X);
        while (i10 < list.size()) {
            this.f11887a.mo13546P0(list.get(i10).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: i */
    public <K, V> void mo13632i(int i9, MapEntryLite.a<K, V> aVar, Map<K, V> map) {
        if (this.f11887a.m13548b0()) {
            m13622Q(i9, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f11887a.mo13542L0(i9, 2);
            this.f11887a.mo13544N0(MapEntryLite.m13048b(aVar, entry.getKey(), entry.getValue()));
            MapEntryLite.m13049d(this.f11887a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: j */
    public void mo13633j(int i9, long j9) {
        this.f11887a.mo13561p0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: k */
    public Writer.a mo13634k() {
        return Writer.a.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: l */
    public void mo13635l(int i9, List<String> list) {
        int i10 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i10 < list.size()) {
                this.f11887a.mo13541K0(i9, list.get(i10));
                i10++;
            }
        } else {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i10 < list.size()) {
                m13623R(i9, lazyStringList.mo13012D0(i10));
                i10++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: m */
    public void mo13636m(int i9, String str) {
        this.f11887a.mo13541K0(i9, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: n */
    public void mo13637n(int i9, long j9) {
        this.f11887a.mo13545O0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: o */
    public void mo13638o(int i9, Object obj, Schema schema) {
        this.f11887a.m13565t0(i9, (MessageLite) obj, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: p */
    public void mo13639p(int i9, List<?> list, Schema schema) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mo13638o(i9, list.get(i10), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: q */
    public void mo13640q(int i9, List<Integer> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.mo13567v0(i9, list.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13527w = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13527w += CodedOutputStream.m13527w(list.get(i11).intValue());
        }
        this.f11887a.mo13544N0(iM13527w);
        while (i10 < list.size()) {
            this.f11887a.mo13568w0(list.get(i10).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: r */
    public void mo13641r(int i9, long j9) {
        this.f11887a.m13569x0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: s */
    public void mo13642s(int i9, boolean z9) {
        this.f11887a.mo13552g0(i9, z9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: t */
    public void mo13643t(int i9, List<?> list, Schema schema) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mo13630g(i9, list.get(i10), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: u */
    public void mo13644u(int i9, int i10) {
        this.f11887a.m13533C0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    @Deprecated
    /* JADX INFO: renamed from: v */
    public void mo13645v(int i9) {
        this.f11887a.mo13542L0(i9, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: w */
    public void mo13646w(int i9, int i10) {
        this.f11887a.mo13567v0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: x */
    public void mo13647x(int i9, List<Long> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.mo13561p0(i9, list.get(i10).longValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13520p = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13520p += CodedOutputStream.m13520p(list.get(i11).longValue());
        }
        this.f11887a.mo13544N0(iM13520p);
        while (i10 < list.size()) {
            this.f11887a.mo13562q0(list.get(i10).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: y */
    public void mo13648y(int i9, List<Integer> list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f11887a.m13533C0(i9, list.get(i10).intValue());
                i10++;
            }
            return;
        }
        this.f11887a.mo13542L0(i9, 2);
        int iM13489K = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM13489K += CodedOutputStream.m13489K(list.get(i11).intValue());
        }
        this.f11887a.mo13544N0(iM13489K);
        while (i10 < list.size()) {
            this.f11887a.m13534D0(list.get(i10).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: z */
    public void mo13649z(int i9, long j9) {
        this.f11887a.m13535E0(i9, j9);
    }
}
