package p385n5;

import java.util.Arrays;
import p375m5.Hex;

/* JADX INFO: renamed from: n5.a, reason: use source file name */
/* JADX INFO: compiled from: Bytes.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Bytes2 {

    /* JADX INFO: renamed from: a */
    public final byte[] f18771a;

    public Bytes2(byte[] bArr, int i9, int i10) {
        byte[] bArr2 = new byte[i10];
        this.f18771a = bArr2;
        System.arraycopy(bArr, i9, bArr2, 0, i10);
    }

    /* JADX INFO: renamed from: a */
    public static Bytes2 m21870a(byte[] bArr) {
        if (bArr != null) {
            return m21871b(bArr, 0, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    /* JADX INFO: renamed from: b */
    public static Bytes2 m21871b(byte[] bArr, int i9, int i10) {
        if (bArr != null) {
            return new Bytes2(bArr, i9, i10);
        }
        throw new NullPointerException("data must be non-null");
    }

    /* JADX INFO: renamed from: c */
    public int m21872c() {
        return this.f18771a.length;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Bytes2) {
            return Arrays.equals(((Bytes2) obj).f18771a, this.f18771a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f18771a);
    }

    public String toString() {
        return "Bytes(" + Hex.m21553b(this.f18771a) + ")";
    }
}
