package p415q5;

import p425r5.BitArray;

/* JADX INFO: renamed from: q5.b, reason: use source file name */
/* JADX INFO: compiled from: BinaryShiftToken.java */
/* JADX INFO: loaded from: classes2.dex */
public final class BinaryShiftToken extends Token2 {

    /* JADX INFO: renamed from: c */
    public final int f19863c;

    /* JADX INFO: renamed from: d */
    public final int f19864d;

    public BinaryShiftToken(Token2 token2, int i9, int i10) {
        super(token2);
        this.f19863c = i9;
        this.f19864d = i10;
    }

    @Override // p415q5.Token2
    /* JADX INFO: renamed from: c */
    public void mo23504c(BitArray bitArray, byte[] bArr) {
        int i9 = this.f19864d;
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 == 0 || (i10 == 31 && i9 <= 62)) {
                bitArray.m23736c(31, 5);
                if (i9 > 62) {
                    bitArray.m23736c(i9 - 31, 16);
                } else if (i10 == 0) {
                    bitArray.m23736c(Math.min(i9, 31), 5);
                } else {
                    bitArray.m23736c(i9 - 31, 5);
                }
            }
            bitArray.m23736c(bArr[this.f19863c + i10], 8);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f19863c);
        sb.append("::");
        sb.append((this.f19863c + this.f19864d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
