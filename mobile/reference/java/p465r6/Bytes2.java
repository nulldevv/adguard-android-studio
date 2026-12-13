package p465r6;

import java.util.Arrays;
import p454q6.Hex;

/* JADX INFO: renamed from: r6.a, reason: use source file name */
/* JADX INFO: compiled from: Bytes.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Bytes2 {

    /* JADX INFO: renamed from: a */
    public final byte[] f39581a;

    public Bytes2(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f39581a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    /* JADX INFO: renamed from: a */
    public static Bytes2 m37773a(byte[] bArr) {
        if (bArr != null) {
            return m37774b(bArr, 0, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    /* JADX INFO: renamed from: b */
    public static Bytes2 m37774b(byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            return new Bytes2(bArr, i10, i11);
        }
        throw new NullPointerException("data must be non-null");
    }

    /* JADX INFO: renamed from: c */
    public int m37775c() {
        return this.f39581a.length;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Bytes2) {
            return Arrays.equals(((Bytes2) obj).f39581a, this.f39581a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f39581a);
    }

    public String toString() {
        return "Bytes(" + Hex.m37558b(this.f39581a) + ")";
    }
}
