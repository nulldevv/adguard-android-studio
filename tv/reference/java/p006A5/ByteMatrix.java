package p006A5;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: A5.b, reason: use source file name */
/* JADX INFO: compiled from: ByteMatrix.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ByteMatrix {

    /* JADX INFO: renamed from: a */
    public final byte[][] f101a;

    /* JADX INFO: renamed from: b */
    public final int f102b;

    /* JADX INFO: renamed from: c */
    public final int f103c;

    public ByteMatrix(int i9, int i10) {
        this.f101a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i10, i9);
        this.f102b = i9;
        this.f103c = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m121a(byte b9) {
        for (byte[] bArr : this.f101a) {
            Arrays.fill(bArr, b9);
        }
    }

    /* JADX INFO: renamed from: b */
    public byte m122b(int i9, int i10) {
        return this.f101a[i10][i9];
    }

    /* JADX INFO: renamed from: c */
    public byte[][] m123c() {
        return this.f101a;
    }

    /* JADX INFO: renamed from: d */
    public int m124d() {
        return this.f103c;
    }

    /* JADX INFO: renamed from: e */
    public int m125e() {
        return this.f102b;
    }

    /* JADX INFO: renamed from: f */
    public void m126f(int i9, int i10, int i11) {
        this.f101a[i10][i9] = (byte) i11;
    }

    /* JADX INFO: renamed from: g */
    public void m127g(int i9, int i10, boolean z9) {
        this.f101a[i10][i9] = z9 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f102b * 2 * this.f103c) + 2);
        for (int i9 = 0; i9 < this.f103c; i9++) {
            byte[] bArr = this.f101a[i9];
            for (int i10 = 0; i10 < this.f102b; i10++) {
                byte b9 = bArr[i10];
                if (b9 == 0) {
                    sb.append(" 0");
                } else if (b9 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
