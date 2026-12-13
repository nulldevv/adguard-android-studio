package p454q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import p282b6.Mac;
import p421n6.Prf;

/* JADX INFO: renamed from: q6.s, reason: use source file name */
/* JADX INFO: compiled from: PrfMac.java */
/* JADX INFO: loaded from: classes3.dex */
public class PrfMac implements Mac {

    /* JADX INFO: renamed from: a */
    public final Prf f39419a;

    /* JADX INFO: renamed from: b */
    public final int f39420b;

    public PrfMac(Prf prf, int i10) throws InvalidAlgorithmParameterException {
        this.f39419a = prf;
        this.f39420b = i10;
        if (i10 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        prf.mo35434a(new byte[0], i10);
    }

    @Override // p282b6.Mac
    /* JADX INFO: renamed from: a */
    public void mo15628a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!Bytes.m37541b(mo15629b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // p282b6.Mac
    /* JADX INFO: renamed from: b */
    public byte[] mo15629b(byte[] bArr) {
        return this.f39419a.mo35434a(bArr, this.f39420b);
    }
}
