package p415q5;

import p425r5.BitArray;

/* JADX INFO: renamed from: q5.g, reason: use source file name */
/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Token2 {

    /* JADX INFO: renamed from: b */
    public static final Token2 f19881b = new SimpleToken(null, 0, 0);

    /* JADX INFO: renamed from: a */
    public final Token2 f19882a;

    public Token2(Token2 token2) {
        this.f19882a = token2;
    }

    /* JADX INFO: renamed from: a */
    public final Token2 m23533a(int i9, int i10) {
        return new SimpleToken(this, i9, i10);
    }

    /* JADX INFO: renamed from: b */
    public final Token2 m23534b(int i9, int i10) {
        return new BinaryShiftToken(this, i9, i10);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo23504c(BitArray bitArray, byte[] bArr);

    /* JADX INFO: renamed from: d */
    public final Token2 m23535d() {
        return this.f19882a;
    }
}
