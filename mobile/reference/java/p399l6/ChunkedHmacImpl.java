package p399l6;

import java.security.GeneralSecurityException;
import p344g6.TinkFipsUtil;
import p388k6.ChunkedMac;
import p388k6.HmacKey;

/* JADX INFO: renamed from: l6.c, reason: use source file name */
/* JADX INFO: compiled from: ChunkedHmacImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ChunkedHmacImpl implements ChunkedMac {

    /* JADX INFO: renamed from: b */
    public static final TinkFipsUtil.b f37008b = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a */
    public final HmacKey f37009a;

    public ChunkedHmacImpl(HmacKey hmacKey) throws GeneralSecurityException {
        if (!f37008b.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f37009a = hmacKey;
    }
}
