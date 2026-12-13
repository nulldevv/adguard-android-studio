package p485x5;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: x5.a, reason: use source file name */
/* JADX INFO: compiled from: BarcodeMatrix.java */
/* JADX INFO: loaded from: classes2.dex */
public final class BarcodeMatrix {

    /* JADX INFO: renamed from: a */
    public final BarcodeRow[] f21373a;

    /* JADX INFO: renamed from: b */
    public int f21374b;

    /* JADX INFO: renamed from: c */
    public final int f21375c;

    /* JADX INFO: renamed from: d */
    public final int f21376d;

    public BarcodeMatrix(int i9, int i10) {
        BarcodeRow[] barcodeRowArr = new BarcodeRow[i9];
        this.f21373a = barcodeRowArr;
        int length = barcodeRowArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f21373a[i11] = new BarcodeRow(((i10 + 4) * 17) + 1);
        }
        this.f21376d = i10 * 17;
        this.f21375c = i9;
        this.f21374b = -1;
    }

    /* JADX INFO: renamed from: a */
    public BarcodeRow m25745a() {
        return this.f21373a[this.f21374b];
    }

    /* JADX INFO: renamed from: b */
    public byte[][] m25746b(int i9, int i10) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f21375c * i10, this.f21376d * i9);
        int i11 = this.f21375c * i10;
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[(i11 - i12) - 1] = this.f21373a[i12 / i10].m25749b(i9);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public void m25747c() {
        this.f21374b++;
    }
}
