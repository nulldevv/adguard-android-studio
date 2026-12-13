package p485x5;

/* JADX INFO: renamed from: x5.b, reason: use source file name */
/* JADX INFO: compiled from: BarcodeRow.java */
/* JADX INFO: loaded from: classes2.dex */
public final class BarcodeRow {

    /* JADX INFO: renamed from: a */
    public final byte[] f21377a;

    /* JADX INFO: renamed from: b */
    public int f21378b = 0;

    public BarcodeRow(int i9) {
        this.f21377a = new byte[i9];
    }

    /* JADX INFO: renamed from: a */
    public void m25748a(boolean z9, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = this.f21378b;
            this.f21378b = i11 + 1;
            m25750c(i11, z9);
        }
    }

    /* JADX INFO: renamed from: b */
    public byte[] m25749b(int i9) {
        int length = this.f21377a.length * i9;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = this.f21377a[i10 / i9];
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public final void m25750c(int i9, boolean z9) {
        this.f21377a[i9] = z9 ? (byte) 1 : (byte) 0;
    }
}
