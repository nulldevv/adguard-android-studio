package p415q5;

import p425r5.BitArray;

/* JADX INFO: renamed from: q5.e, reason: use source file name */
/* JADX INFO: compiled from: SimpleToken.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SimpleToken extends Token2 {

    /* JADX INFO: renamed from: c */
    public final short f19873c;

    /* JADX INFO: renamed from: d */
    public final short f19874d;

    public SimpleToken(Token2 token2, int i9, int i10) {
        super(token2);
        this.f19873c = (short) i9;
        this.f19874d = (short) i10;
    }

    @Override // p415q5.Token2
    /* JADX INFO: renamed from: c */
    public void mo23504c(BitArray bitArray, byte[] bArr) {
        bitArray.m23736c(this.f19873c, this.f19874d);
    }

    public String toString() {
        short s9 = this.f19873c;
        short s10 = this.f19874d;
        return '<' + Integer.toBinaryString((s9 & ((1 << s10) - 1)) | (1 << s10) | (1 << this.f19874d)).substring(1) + '>';
    }
}
