package p375m5;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import p212X4.Mac;
import p345j5.Prf;

/* JADX INFO: renamed from: m5.s, reason: use source file name */
/* JADX INFO: compiled from: PrfMac.java */
/* JADX INFO: loaded from: classes2.dex */
public class PrfMac implements Mac {

    /* JADX INFO: renamed from: a */
    public final Prf f18523a;

    /* JADX INFO: renamed from: b */
    public final int f18524b;

    public PrfMac(Prf prf, int i9) throws InvalidAlgorithmParameterException {
        this.f18523a = prf;
        this.f18524b = i9;
        if (i9 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        prf.mo18846a(new byte[0], i9);
    }

    @Override // p212X4.Mac
    /* JADX INFO: renamed from: a */
    public void mo7620a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!Bytes.m21536b(mo7621b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // p212X4.Mac
    /* JADX INFO: renamed from: b */
    public byte[] mo7621b(byte[] bArr) {
        return this.f18523a.mo18846a(bArr, this.f18524b);
    }
}
