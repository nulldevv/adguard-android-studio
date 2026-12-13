package p325h5;

import java.security.GeneralSecurityException;
import p264c5.TinkFipsUtil;
import p315g5.AesCmacKey;
import p315g5.ChunkedMac;

/* JADX INFO: renamed from: h5.b, reason: use source file name */
/* JADX INFO: compiled from: ChunkedAesCmacImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ChunkedAesCmacImpl implements ChunkedMac {

    /* JADX INFO: renamed from: b */
    public static final TinkFipsUtil.b f13744b = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a */
    public final AesCmacKey f13745a;

    public ChunkedAesCmacImpl(AesCmacKey aesCmacKey) throws GeneralSecurityException {
        if (!f13744b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        this.f13745a = aesCmacKey;
    }
}
