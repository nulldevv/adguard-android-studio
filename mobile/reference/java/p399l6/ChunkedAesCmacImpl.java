package p399l6;

import java.security.GeneralSecurityException;
import p344g6.TinkFipsUtil;
import p388k6.AesCmacKey;
import p388k6.ChunkedMac;

/* JADX INFO: renamed from: l6.b, reason: use source file name */
/* JADX INFO: compiled from: ChunkedAesCmacImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ChunkedAesCmacImpl implements ChunkedMac {

    /* JADX INFO: renamed from: b */
    public static final TinkFipsUtil.b f37006b = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a */
    public final AesCmacKey f37007a;

    public ChunkedAesCmacImpl(AesCmacKey aesCmacKey) throws GeneralSecurityException {
        if (!f37006b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        this.f37007a = aesCmacKey;
    }
}
