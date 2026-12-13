package p325h5;

import java.security.GeneralSecurityException;
import p264c5.TinkFipsUtil;
import p315g5.ChunkedMac;
import p315g5.HmacKey;

/* JADX INFO: renamed from: h5.c, reason: use source file name */
/* JADX INFO: compiled from: ChunkedHmacImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ChunkedHmacImpl implements ChunkedMac {

    /* JADX INFO: renamed from: b */
    public static final TinkFipsUtil.b f13746b = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a */
    public final HmacKey f13747a;

    public ChunkedHmacImpl(HmacKey hmacKey) throws GeneralSecurityException {
        if (!f13746b.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f13747a = hmacKey;
    }
}
