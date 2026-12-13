package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0, reason: use source file name */
/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes3.dex */
public final class UnknownFieldSetLite {

    /* JADX INFO: renamed from: f */
    public static final UnknownFieldSetLite f26293f = new UnknownFieldSetLite(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f26294a;

    /* JADX INFO: renamed from: b */
    public int[] f26295b;

    /* JADX INFO: renamed from: c */
    public Object[] f26296c;

    /* JADX INFO: renamed from: d */
    public int f26297d;

    /* JADX INFO: renamed from: e */
    public boolean f26298e;

    public UnknownFieldSetLite() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: c */
    public static UnknownFieldSetLite m25673c() {
        return f26293f;
    }

    /* JADX INFO: renamed from: f */
    public static int m25674f(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public static int m25675g(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public static UnknownFieldSetLite m25676j(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        int i10 = unknownFieldSetLite.f26294a + unknownFieldSetLite2.f26294a;
        int[] iArrCopyOf = Arrays.copyOf(unknownFieldSetLite.f26295b, i10);
        System.arraycopy(unknownFieldSetLite2.f26295b, 0, iArrCopyOf, unknownFieldSetLite.f26294a, unknownFieldSetLite2.f26294a);
        Object[] objArrCopyOf = Arrays.copyOf(unknownFieldSetLite.f26296c, i10);
        System.arraycopy(unknownFieldSetLite2.f26296c, 0, objArrCopyOf, unknownFieldSetLite.f26294a, unknownFieldSetLite2.f26294a);
        return new UnknownFieldSetLite(i10, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: k */
    public static UnknownFieldSetLite m25677k() {
        return new UnknownFieldSetLite();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m25678l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m25679o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static void m25680q(int i10, Object obj, Writer writer) {
        int iM25863a = WireFormat.m25863a(i10);
        int iM25864b = WireFormat.m25864b(i10);
        if (iM25864b == 0) {
            writer.mo25620r(iM25863a, ((Long) obj).longValue());
            return;
        }
        if (iM25864b == 1) {
            writer.mo25612j(iM25863a, ((Long) obj).longValue());
            return;
        }
        if (iM25864b == 2) {
            writer.mo25588C(iM25863a, (ByteString3) obj);
            return;
        }
        if (iM25864b != 3) {
            if (iM25864b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.m24972e());
            }
            writer.mo25606d(iM25863a, ((Integer) obj).intValue());
        } else if (writer.mo25613k() == Writer.a.ASCENDING) {
            writer.mo25624v(iM25863a);
            ((UnknownFieldSetLite) obj).m25690r(writer);
            writer.mo25593H(iM25863a);
        } else {
            writer.mo25593H(iM25863a);
            ((UnknownFieldSetLite) obj).m25690r(writer);
            writer.mo25624v(iM25863a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25681a() {
        if (!this.f26298e) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m25682b(int i10) {
        int[] iArr = this.f26295b;
        if (i10 > iArr.length) {
            int i11 = this.f26294a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f26295b = Arrays.copyOf(iArr, i10);
            this.f26296c = Arrays.copyOf(this.f26296c, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public int m25683d() {
        int iM25480W;
        int i10 = this.f26297d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f26294a; i12++) {
            int i13 = this.f26295b[i12];
            int iM25863a = WireFormat.m25863a(i13);
            int iM25864b = WireFormat.m25864b(i13);
            if (iM25864b == 0) {
                iM25480W = CodedOutputStream.m25480W(iM25863a, ((Long) this.f26296c[i12]).longValue());
            } else if (iM25864b == 1) {
                iM25480W = CodedOutputStream.m25498o(iM25863a, ((Long) this.f26296c[i12]).longValue());
            } else if (iM25864b == 2) {
                iM25480W = CodedOutputStream.m25490g(iM25863a, (ByteString3) this.f26296c[i12]);
            } else if (iM25864b == 3) {
                iM25480W = (CodedOutputStream.m25477T(iM25863a) * 2) + ((UnknownFieldSetLite) this.f26296c[i12]).m25683d();
            } else {
                if (iM25864b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.m24972e());
                }
                iM25480W = CodedOutputStream.m25496m(iM25863a, ((Integer) this.f26296c[i12]).intValue());
            }
            i11 += iM25480W;
        }
        this.f26297d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public int m25684e() {
        int i10 = this.f26297d;
        if (i10 != -1) {
            return i10;
        }
        int iM25466I = 0;
        for (int i11 = 0; i11 < this.f26294a; i11++) {
            iM25466I += CodedOutputStream.m25466I(WireFormat.m25863a(this.f26295b[i11]), (ByteString3) this.f26296c[i11]);
        }
        this.f26297d = iM25466I;
        return iM25466I;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnknownFieldSetLite)) {
            return false;
        }
        UnknownFieldSetLite unknownFieldSetLite = (UnknownFieldSetLite) obj;
        int i10 = this.f26294a;
        return i10 == unknownFieldSetLite.f26294a && m25679o(this.f26295b, unknownFieldSetLite.f26295b, i10) && m25678l(this.f26296c, unknownFieldSetLite.f26296c, this.f26294a);
    }

    /* JADX INFO: renamed from: h */
    public void m25685h() {
        this.f26298e = false;
    }

    public int hashCode() {
        int i10 = this.f26294a;
        return ((((527 + i10) * 31) + m25674f(this.f26295b, i10)) * 31) + m25675g(this.f26296c, this.f26294a);
    }

    /* JADX INFO: renamed from: i */
    public UnknownFieldSetLite m25686i(UnknownFieldSetLite unknownFieldSetLite) {
        if (unknownFieldSetLite.equals(m25673c())) {
            return this;
        }
        m25681a();
        int i10 = this.f26294a + unknownFieldSetLite.f26294a;
        m25682b(i10);
        System.arraycopy(unknownFieldSetLite.f26295b, 0, this.f26295b, this.f26294a, unknownFieldSetLite.f26294a);
        System.arraycopy(unknownFieldSetLite.f26296c, 0, this.f26296c, this.f26294a, unknownFieldSetLite.f26294a);
        this.f26294a = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m25687m(StringBuilder sb, int i10) {
        for (int i11 = 0; i11 < this.f26294a; i11++) {
            MessageLiteToString.m25072d(sb, i10, String.valueOf(WireFormat.m25863a(this.f26295b[i11])), this.f26296c[i11]);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m25688n(int i10, Object obj) {
        m25681a();
        m25682b(this.f26294a + 1);
        int[] iArr = this.f26295b;
        int i11 = this.f26294a;
        iArr[i11] = i10;
        this.f26296c[i11] = obj;
        this.f26294a = i11 + 1;
    }

    /* JADX INFO: renamed from: p */
    public void m25689p(Writer writer) {
        if (writer.mo25613k() == Writer.a.DESCENDING) {
            for (int i10 = this.f26294a - 1; i10 >= 0; i10--) {
                writer.mo25605c(WireFormat.m25863a(this.f26295b[i10]), this.f26296c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f26294a; i11++) {
            writer.mo25605c(WireFormat.m25863a(this.f26295b[i11]), this.f26296c[i11]);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m25690r(Writer writer) {
        if (this.f26294a == 0) {
            return;
        }
        if (writer.mo25613k() == Writer.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f26294a; i10++) {
                m25680q(this.f26295b[i10], this.f26296c[i10], writer);
            }
            return;
        }
        for (int i11 = this.f26294a - 1; i11 >= 0; i11--) {
            m25680q(this.f26295b[i11], this.f26296c[i11], writer);
        }
    }

    public UnknownFieldSetLite(int i10, int[] iArr, Object[] objArr, boolean z9) {
        this.f26297d = -1;
        this.f26294a = i10;
        this.f26295b = iArr;
        this.f26296c = objArr;
        this.f26298e = z9;
    }
}
