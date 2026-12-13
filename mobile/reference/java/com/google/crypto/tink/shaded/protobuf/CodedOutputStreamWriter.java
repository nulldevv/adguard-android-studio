package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: use source file name */
/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CodedOutputStreamWriter implements Writer {

    /* JADX INFO: renamed from: a */
    public final CodedOutputStream f26274a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l$a */
    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26275a;

        static {
            int[] iArr = new int[WireFormat.b.values().length];
            f26275a = iArr;
            try {
                iArr[WireFormat.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26275a[WireFormat.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26275a[WireFormat.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26275a[WireFormat.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26275a[WireFormat.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26275a[WireFormat.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26275a[WireFormat.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26275a[WireFormat.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26275a[WireFormat.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26275a[WireFormat.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26275a[WireFormat.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26275a[WireFormat.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal2.m24955b(codedOutputStream, "output");
        this.f26274a = codedOutputStream2;
        codedOutputStream2.f26247a = this;
    }

    /* JADX INFO: renamed from: P */
    public static CodedOutputStreamWriter m25585P(CodedOutputStream codedOutputStream) {
        CodedOutputStreamWriter codedOutputStreamWriter = codedOutputStream.f26247a;
        return codedOutputStreamWriter != null ? codedOutputStreamWriter : new CodedOutputStreamWriter(codedOutputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: A */
    public void mo25586A(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.mo25538n0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25497n = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25497n += CodedOutputStream.m25497n(list.get(i12).intValue());
        }
        this.f26274a.mo25523N0(iM25497n);
        while (i11 < list.size()) {
            this.f26274a.mo25539o0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: B */
    public void mo25587B(int i10, List<Boolean> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.mo25531g0(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25488e = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25488e += CodedOutputStream.m25488e(list.get(i12).booleanValue());
        }
        this.f26274a.mo25523N0(iM25488e);
        while (i11 < list.size()) {
            this.f26274a.m25532h0(list.get(i11).booleanValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: C */
    public void mo25588C(int i10, ByteString3 byteString3) {
        this.f26274a.mo25533i0(i10, byteString3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: D */
    public void mo25589D(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.mo25522M0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25479V = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25479V += CodedOutputStream.m25479V(list.get(i12).intValue());
        }
        this.f26274a.mo25523N0(iM25479V);
        while (i11 < list.size()) {
            this.f26274a.mo25523N0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: E */
    public void mo25590E(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.m25518I0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25474Q = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25474Q += CodedOutputStream.m25474Q(list.get(i12).longValue());
        }
        this.f26274a.mo25523N0(iM25474Q);
        while (i11 < list.size()) {
            this.f26274a.m25519J0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: F */
    public void mo25591F(int i10, long j10) {
        this.f26274a.m25518I0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: G */
    public void mo25592G(int i10, float f10) {
        this.f26274a.m25542r0(i10, f10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    @Deprecated
    /* JADX INFO: renamed from: H */
    public void mo25593H(int i10) {
        this.f26274a.mo25521L0(i10, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: I */
    public void mo25594I(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.m25516G0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25472O = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25472O += CodedOutputStream.m25472O(list.get(i12).intValue());
        }
        this.f26274a.mo25523N0(iM25472O);
        while (i11 < list.size()) {
            this.f26274a.m25517H0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: J */
    public void mo25595J(int i10, int i11) {
        this.f26274a.m25536l0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: K */
    public void mo25596K(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.m25548x0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25508y = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25508y += CodedOutputStream.m25508y(list.get(i12).longValue());
        }
        this.f26274a.mo25523N0(iM25508y);
        while (i11 < list.size()) {
            this.f26274a.m25549y0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: L */
    public void mo25597L(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.m25536l0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25495l = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25495l += CodedOutputStream.m25495l(list.get(i12).intValue());
        }
        this.f26274a.mo25523N0(iM25495l);
        while (i11 < list.size()) {
            this.f26274a.m25537m0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: M */
    public void mo25598M(int i10, List<Double> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.m25534j0(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25493j = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25493j += CodedOutputStream.m25493j(list.get(i12).doubleValue());
        }
        this.f26274a.mo25523N0(iM25493j);
        while (i11 < list.size()) {
            this.f26274a.m25535k0(list.get(i11).doubleValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: N */
    public void mo25599N(int i10, int i11) {
        this.f26274a.m25516G0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: O */
    public void mo25600O(int i10, List<ByteString3> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f26274a.mo25533i0(i10, list.get(i11));
        }
    }

    /* JADX INFO: renamed from: Q */
    public final <K, V> void m25601Q(int i10, MapEntryLite.a<K, V> aVar, Map<K, V> map) {
        int[] iArr = a.f26275a;
        throw null;
    }

    /* JADX INFO: renamed from: R */
    public final void m25602R(int i10, Object obj) {
        if (obj instanceof String) {
            this.f26274a.mo25520K0(i10, (String) obj);
        } else {
            this.f26274a.mo25533i0(i10, (ByteString3) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: a */
    public void mo25603a(int i10, List<Float> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.m25542r0(i10, list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25501r = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25501r += CodedOutputStream.m25501r(list.get(i12).floatValue());
        }
        this.f26274a.mo25523N0(iM25501r);
        while (i11 < list.size()) {
            this.f26274a.m25543s0(list.get(i11).floatValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: b */
    public void mo25604b(int i10, int i11) {
        this.f26274a.mo25522M0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: c */
    public final void mo25605c(int i10, Object obj) {
        if (obj instanceof ByteString3) {
            this.f26274a.mo25511B0(i10, (ByteString3) obj);
        } else {
            this.f26274a.mo25510A0(i10, (MessageLite) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: d */
    public void mo25606d(int i10, int i11) {
        this.f26274a.mo25538n0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: e */
    public void mo25607e(int i10, double d10) {
        this.f26274a.m25534j0(i10, d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: f */
    public void mo25608f(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.m25514E0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25470M = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25470M += CodedOutputStream.m25470M(list.get(i12).longValue());
        }
        this.f26274a.mo25523N0(iM25470M);
        while (i11 < list.size()) {
            this.f26274a.m25515F0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: g */
    public void mo25609g(int i10, Object obj, Schema schema) {
        this.f26274a.mo25550z0(i10, (MessageLite) obj, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: h */
    public void mo25610h(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.mo25524O0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25481X = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25481X += CodedOutputStream.m25481X(list.get(i12).longValue());
        }
        this.f26274a.mo25523N0(iM25481X);
        while (i11 < list.size()) {
            this.f26274a.mo25525P0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: i */
    public <K, V> void mo25611i(int i10, MapEntryLite.a<K, V> aVar, Map<K, V> map) {
        if (this.f26274a.m25527b0()) {
            m25601Q(i10, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f26274a.mo25521L0(i10, 2);
            this.f26274a.mo25523N0(MapEntryLite.m25027b(aVar, entry.getKey(), entry.getValue()));
            MapEntryLite.m25028d(this.f26274a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: j */
    public void mo25612j(int i10, long j10) {
        this.f26274a.mo25540p0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: k */
    public Writer.a mo25613k() {
        return Writer.a.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: l */
    public void mo25614l(int i10, List<String> list) {
        int i11 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i11 < list.size()) {
                this.f26274a.mo25520K0(i10, list.get(i11));
                i11++;
            }
        } else {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i11 < list.size()) {
                m25602R(i10, lazyStringList.mo24991I0(i11));
                i11++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: m */
    public void mo25615m(int i10, String str) {
        this.f26274a.mo25520K0(i10, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: n */
    public void mo25616n(int i10, long j10) {
        this.f26274a.mo25524O0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: o */
    public void mo25617o(int i10, Object obj, Schema schema) {
        this.f26274a.m25544t0(i10, (MessageLite) obj, schema);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: p */
    public void mo25618p(int i10, List<?> list, Schema schema) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mo25617o(i10, list.get(i11), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: q */
    public void mo25619q(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.mo25546v0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25506w = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25506w += CodedOutputStream.m25506w(list.get(i12).intValue());
        }
        this.f26274a.mo25523N0(iM25506w);
        while (i11 < list.size()) {
            this.f26274a.mo25547w0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: r */
    public void mo25620r(int i10, long j10) {
        this.f26274a.m25548x0(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: s */
    public void mo25621s(int i10, boolean z9) {
        this.f26274a.mo25531g0(i10, z9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: t */
    public void mo25622t(int i10, List<?> list, Schema schema) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mo25609g(i10, list.get(i11), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: u */
    public void mo25623u(int i10, int i11) {
        this.f26274a.m25512C0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    @Deprecated
    /* JADX INFO: renamed from: v */
    public void mo25624v(int i10) {
        this.f26274a.mo25521L0(i10, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: w */
    public void mo25625w(int i10, int i11) {
        this.f26274a.mo25546v0(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: x */
    public void mo25626x(int i10, List<Long> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.mo25540p0(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25499p = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25499p += CodedOutputStream.m25499p(list.get(i12).longValue());
        }
        this.f26274a.mo25523N0(iM25499p);
        while (i11 < list.size()) {
            this.f26274a.mo25541q0(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: y */
    public void mo25627y(int i10, List<Integer> list, boolean z9) {
        int i11 = 0;
        if (!z9) {
            while (i11 < list.size()) {
                this.f26274a.m25512C0(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f26274a.mo25521L0(i10, 2);
        int iM25468K = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM25468K += CodedOutputStream.m25468K(list.get(i12).intValue());
        }
        this.f26274a.mo25523N0(iM25468K);
        while (i11 < list.size()) {
            this.f26274a.m25513D0(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    /* JADX INFO: renamed from: z */
    public void mo25628z(int i10, long j10) {
        this.f26274a.m25514E0(i10, j10);
    }
}
