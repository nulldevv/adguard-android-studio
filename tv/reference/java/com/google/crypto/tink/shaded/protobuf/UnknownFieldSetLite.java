package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0, reason: use source file name */
/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes2.dex */
public final class UnknownFieldSetLite {

    /* JADX INFO: renamed from: f */
    public static final UnknownFieldSetLite f11906f = new UnknownFieldSetLite(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f11907a;

    /* JADX INFO: renamed from: b */
    public int[] f11908b;

    /* JADX INFO: renamed from: c */
    public Object[] f11909c;

    /* JADX INFO: renamed from: d */
    public int f11910d;

    /* JADX INFO: renamed from: e */
    public boolean f11911e;

    public UnknownFieldSetLite() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: c */
    public static UnknownFieldSetLite m13694c() {
        return f11906f;
    }

    /* JADX INFO: renamed from: f */
    public static int m13695f(int[] iArr, int i9) {
        int i10 = 17;
        for (int i11 = 0; i11 < i9; i11++) {
            i10 = (i10 * 31) + iArr[i11];
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public static int m13696g(Object[] objArr, int i9) {
        int iHashCode = 17;
        for (int i10 = 0; i10 < i9; i10++) {
            iHashCode = (iHashCode * 31) + objArr[i10].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public static UnknownFieldSetLite m13697j(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        int i9 = unknownFieldSetLite.f11907a + unknownFieldSetLite2.f11907a;
        int[] iArrCopyOf = Arrays.copyOf(unknownFieldSetLite.f11908b, i9);
        System.arraycopy(unknownFieldSetLite2.f11908b, 0, iArrCopyOf, unknownFieldSetLite.f11907a, unknownFieldSetLite2.f11907a);
        Object[] objArrCopyOf = Arrays.copyOf(unknownFieldSetLite.f11909c, i9);
        System.arraycopy(unknownFieldSetLite2.f11909c, 0, objArrCopyOf, unknownFieldSetLite.f11907a, unknownFieldSetLite2.f11907a);
        return new UnknownFieldSetLite(i9, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: k */
    public static UnknownFieldSetLite m13698k() {
        return new UnknownFieldSetLite();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m13699l(Object[] objArr, Object[] objArr2, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (!objArr[i10].equals(objArr2[i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m13700o(int[] iArr, int[] iArr2, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static void m13701q(int i9, Object obj, Writer writer) {
        int iM13884a = WireFormat.m13884a(i9);
        int iM13885b = WireFormat.m13885b(i9);
        if (iM13885b == 0) {
            writer.mo13641r(iM13884a, ((Long) obj).longValue());
            return;
        }
        if (iM13885b == 1) {
            writer.mo13633j(iM13884a, ((Long) obj).longValue());
            return;
        }
        if (iM13885b == 2) {
            writer.mo13609C(iM13884a, (ByteString) obj);
            return;
        }
        if (iM13885b != 3) {
            if (iM13885b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.m12993e());
            }
            writer.mo13627d(iM13884a, ((Integer) obj).intValue());
        } else if (writer.mo13634k() == Writer.a.ASCENDING) {
            writer.mo13645v(iM13884a);
            ((UnknownFieldSetLite) obj).m13711r(writer);
            writer.mo13614H(iM13884a);
        } else {
            writer.mo13614H(iM13884a);
            ((UnknownFieldSetLite) obj).m13711r(writer);
            writer.mo13645v(iM13884a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13702a() {
        if (!this.f11911e) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13703b(int i9) {
        int[] iArr = this.f11908b;
        if (i9 > iArr.length) {
            int i10 = this.f11907a;
            int i11 = i10 + (i10 / 2);
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f11908b = Arrays.copyOf(iArr, i9);
            this.f11909c = Arrays.copyOf(this.f11909c, i9);
        }
    }

    /* JADX INFO: renamed from: d */
    public int m13704d() {
        int iM13501W;
        int i9 = this.f11910d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f11907a; i11++) {
            int i12 = this.f11908b[i11];
            int iM13884a = WireFormat.m13884a(i12);
            int iM13885b = WireFormat.m13885b(i12);
            if (iM13885b == 0) {
                iM13501W = CodedOutputStream.m13501W(iM13884a, ((Long) this.f11909c[i11]).longValue());
            } else if (iM13885b == 1) {
                iM13501W = CodedOutputStream.m13519o(iM13884a, ((Long) this.f11909c[i11]).longValue());
            } else if (iM13885b == 2) {
                iM13501W = CodedOutputStream.m13511g(iM13884a, (ByteString) this.f11909c[i11]);
            } else if (iM13885b == 3) {
                iM13501W = (CodedOutputStream.m13498T(iM13884a) * 2) + ((UnknownFieldSetLite) this.f11909c[i11]).m13704d();
            } else {
                if (iM13885b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.m12993e());
                }
                iM13501W = CodedOutputStream.m13517m(iM13884a, ((Integer) this.f11909c[i11]).intValue());
            }
            i10 += iM13501W;
        }
        this.f11910d = i10;
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public int m13705e() {
        int i9 = this.f11910d;
        if (i9 != -1) {
            return i9;
        }
        int iM13487I = 0;
        for (int i10 = 0; i10 < this.f11907a; i10++) {
            iM13487I += CodedOutputStream.m13487I(WireFormat.m13884a(this.f11908b[i10]), (ByteString) this.f11909c[i10]);
        }
        this.f11910d = iM13487I;
        return iM13487I;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnknownFieldSetLite)) {
            return false;
        }
        UnknownFieldSetLite unknownFieldSetLite = (UnknownFieldSetLite) obj;
        int i9 = this.f11907a;
        return i9 == unknownFieldSetLite.f11907a && m13700o(this.f11908b, unknownFieldSetLite.f11908b, i9) && m13699l(this.f11909c, unknownFieldSetLite.f11909c, this.f11907a);
    }

    /* JADX INFO: renamed from: h */
    public void m13706h() {
        this.f11911e = false;
    }

    public int hashCode() {
        int i9 = this.f11907a;
        return ((((527 + i9) * 31) + m13695f(this.f11908b, i9)) * 31) + m13696g(this.f11909c, this.f11907a);
    }

    /* JADX INFO: renamed from: i */
    public UnknownFieldSetLite m13707i(UnknownFieldSetLite unknownFieldSetLite) {
        if (unknownFieldSetLite.equals(m13694c())) {
            return this;
        }
        m13702a();
        int i9 = this.f11907a + unknownFieldSetLite.f11907a;
        m13703b(i9);
        System.arraycopy(unknownFieldSetLite.f11908b, 0, this.f11908b, this.f11907a, unknownFieldSetLite.f11907a);
        System.arraycopy(unknownFieldSetLite.f11909c, 0, this.f11909c, this.f11907a, unknownFieldSetLite.f11907a);
        this.f11907a = i9;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m13708m(StringBuilder sb, int i9) {
        for (int i10 = 0; i10 < this.f11907a; i10++) {
            MessageLiteToString.m13093d(sb, i9, String.valueOf(WireFormat.m13884a(this.f11908b[i10])), this.f11909c[i10]);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m13709n(int i9, Object obj) {
        m13702a();
        m13703b(this.f11907a + 1);
        int[] iArr = this.f11908b;
        int i10 = this.f11907a;
        iArr[i10] = i9;
        this.f11909c[i10] = obj;
        this.f11907a = i10 + 1;
    }

    /* JADX INFO: renamed from: p */
    public void m13710p(Writer writer) {
        if (writer.mo13634k() == Writer.a.DESCENDING) {
            for (int i9 = this.f11907a - 1; i9 >= 0; i9--) {
                writer.mo13626c(WireFormat.m13884a(this.f11908b[i9]), this.f11909c[i9]);
            }
            return;
        }
        for (int i10 = 0; i10 < this.f11907a; i10++) {
            writer.mo13626c(WireFormat.m13884a(this.f11908b[i10]), this.f11909c[i10]);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m13711r(Writer writer) {
        if (this.f11907a == 0) {
            return;
        }
        if (writer.mo13634k() == Writer.a.ASCENDING) {
            for (int i9 = 0; i9 < this.f11907a; i9++) {
                m13701q(this.f11908b[i9], this.f11909c[i9], writer);
            }
            return;
        }
        for (int i10 = this.f11907a - 1; i10 >= 0; i10--) {
            m13701q(this.f11908b[i10], this.f11909c[i10], writer);
        }
    }

    public UnknownFieldSetLite(int i9, int[] iArr, Object[] objArr, boolean z9) {
        this.f11910d = -1;
        this.f11907a = i9;
        this.f11908b = iArr;
        this.f11909c = objArr;
        this.f11911e = z9;
    }
}
